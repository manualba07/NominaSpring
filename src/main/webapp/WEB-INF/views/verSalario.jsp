<%@ page pageEncoding="UTF-8" contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/WEB-INF/views/include.jsp" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Resultado del Salario</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
            background-color: #fcfcfc;
            color: #222;
        }
        h1 {
            color: #333;
        }
        .salario-box {
            background-color: #e9ecef;
            border-left: 5px solid #007bff;
            padding: 15px 20px;
            margin: 20px 0;
            font-size: 18px;
            width: fit-content;
            border-radius: 4px;
        }
        a {
            color: #007bff;
            text-decoration: none;
            display: inline-block;
            margin-top: 10px;
        }
        a:hover {
            text-decoration: underline;
        }
        .volver {
            background-color: #6c757d;
            color: white;
            padding: 6px 12px;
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
    <h1>Consulta de Salario</h1>

    <c:choose>
        <c:when test="${not empty empleado}">
            <p>Empleado: <strong><c:out value="${empleado.nombre}"/></strong> (DNI: <c:out value="${empleado.dni}"/>)</p>

            <div class="salario-box">
                Salario calculado: <strong><c:out value="${sueldoTotal}"/> €</strong>
            </div>
        </c:when>
        <c:otherwise>
            <p style="color:red;">No se ha encontrado ningún empleado con el DNI proporcionado.</p>
        </c:otherwise>
    </c:choose>

    <br>
    <a href="<c:url value='/empleados/buscarSalario'/>">Consultar otro DNI</a><br><br>
    <a href="<c:url value='/index.jsp'/>" class="volver">Volver al Menú Principal</a>
</body>
</html>