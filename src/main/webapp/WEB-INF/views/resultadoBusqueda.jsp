<%@ page pageEncoding="UTF-8" contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/WEB-INF/views/include.jsp" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Resultados de la Búsqueda</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 30px;
            background-color: #fcfcfc;
            color: #222;
        }
        h1 {
            color: #333;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
            margin-bottom: 15px;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 8px 12px;
            text-align: left;
        }
        th {
            background-color: #f2f2f2;
        }
        a {
            color: #007bff;
            text-decoration: none;
        }
        a:hover {
            text-decoration: underline;
        }
        .volver {
            display: inline-block;
            margin-top: 15px;
            padding: 6px 12px;
            background-color: #6c757d;
            color: white;
            border-radius: 3px;
            text-decoration: none;
        }
        .volver:hover {
            background-color: #5a6268;
            text-decoration: none;
        }
    </style>
</head>
<body>
    <h1>Resultados de la Búsqueda</h1>

    <table>
        <tr>
            <th>DNI</th>
            <th>Nombre</th>
            <th>Sexo</th>
            <th>Categoría</th>
            <th>Años Trabajados</th>
            <th>Acciones</th>
        </tr>
        <c:choose>
            <c:when test="${not empty empleadosEncontrados}">
                <c:forEach var="emp" items="${empleadosEncontrados}">
                    <tr>
                        <td><c:out value="${emp.dni}"/></td>
                        <td><c:out value="${emp.nombre}"/></td>
                        <td><c:out value="${emp.sexo}"/></td>
                        <td><c:out value="${emp.categoria}"/></td>
                        <td><c:out value="${emp.anyosTrabajados}"/></td>
                        <td>
                            <a href="<c:url value='/empleados/editar'><c:param name='dni' value='${emp.dni}'/></c:url>">Modificar</a>
                        </td>
                    </tr>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <tr>
                    <td colspan="6" style="text-align:center; color:red;">No se encontraron empleados con ese criterio.</td>
                </tr>
            </c:otherwise>
        </c:choose>
    </table>

    <br>
    <a href="<c:url value='/empleados/busquedaAvanzada'/>">Realizar otra búsqueda</a><br><br>
    <a href="<c:url value='/index.jsp'/>" class="volver">Volver al Menú Principal</a>
</body>
</html>