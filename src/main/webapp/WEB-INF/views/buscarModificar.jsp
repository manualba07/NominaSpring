<%@ page pageEncoding="UTF-8" contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/WEB-INF/views/include.jsp" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Búsqueda y Modificación de Empleados</title>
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
        input, button {
            padding: 6px 10px;
            margin-top: 5px;
            margin-bottom: 10px;
        }
        button {
            background-color: #007bff;
            color: white;
            border: none;
            cursor: pointer;
            border-radius: 3px;
        }
        button:hover {
            background-color: #0056b3;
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
    <h1>Búsqueda y Modificación de Empleados</h1>
    <p>Introduce el DNI o el Nombre del empleado que deseas buscar:</p>

    <c:if test="${not empty error}">
        <p style="color:red;"><c:out value="${error}"/></p>
    </c:if>

    <form action="<c:url value='/empleados/resultadoBusqueda'/>" method="GET">
        <label>Criterio de búsqueda (DNI o Nombre):</label><br>
        <input type="text" name="criterio" required><br><br>

        <button type="submit">Buscar Empleado</button>
    </form>

    <br>
    <a href="<c:url value='/index.jsp'/>" class="volver">Volver al Menú Principal</a>
</body>
</html>