<%@ page pageEncoding="UTF-8" contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/WEB-INF/views/include.jsp" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Editar Empleado</title>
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
        .error {
            color: red;
            font-size: 0.9em;
        }
        a {
            color: #007bff;
            text-decoration: none;
        }
        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <h1>Editar Empleado</h1>
    <c:if test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:if>

    <form:form action="${pageContext.request.contextPath}/empleados/actualizar" method="POST" modelAttribute="empleado">
        <label>DNI (Clave principal):</label><br>
        <form:input path="dni" readonly="true"/><br><br>

        <label>Nombre:</label><br>
        <form:input path="nombre" required="required"/><br>
        <form:errors path="nombre" cssClass="error"/><br>

        <label>Sexo (H/M/O):</label><br>
        <form:input path="sexo" maxlength="1" required="required"/><br>
        <form:errors path="sexo" cssClass="error"/><br>

        <label>Categoría (1-10):</label><br>
        <form:input path="categoria" type="number" min="1" max="10" required="required"/><br>
        <form:errors path="categoria" cssClass="error"/><br>

        <label>Años Trabajados:</label><br>
        <form:input path="anyosTrabajados" type="number" min="0" required="required"/><br>
        <form:errors path="anyosTrabajados" cssClass="error"/><br>

        <button type="submit">Actualizar Cambios</button>
    </form:form>
    <br>
    <a href="<c:url value='/empleados/listar'/>">Volver al listado</a>
</body>
</html>