<%@ page pageEncoding="UTF-8" contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/WEB-INF/views/include.jsp" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title><fmt:message key="app.title"/></title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
            background-color: #fcfcfc;
            color: #222;
        }
        h1 {
            color: #333;
            border-bottom: 2px solid #007bff;
            padding-bottom: 8px;
            display: inline-block;
        }
        p {
            color: #555;
            margin-bottom: 20px;
        }
        ul {
            list-style-type: none;
            padding: 0;
            margin-top: 15px;
            max-width: 550px;
        }
        li {
            margin-bottom: 10px;
        }
        a {
            display: block;
            background-color: #f8f9fa;
            color: #007bff;
            padding: 10px 15px;
            border: 1px solid #ddd;
            border-radius: 4px;
            text-decoration: none;
            font-weight: bold;
            transition: background-color 0.2s, color 0.2s;
        }
        a:hover {
            background-color: #007bff;
            color: white;
            text-decoration: none;
        }
    </style>
</head>
<body>
    <h1><fmt:message key="menu.heading"/></h1>
    <p><fmt:message key="menu.subtitle"/></p>

    <ul>
        <li><a href="<c:url value='/empleados/listar'/>"><fmt:message key="menu.listar"/></a></li>
        <li><a href="<c:url value='/empleados/buscarSalario'/>"><fmt:message key="menu.salario"/></a></li>
        <li><a href="<c:url value='/empleados/busquedaAvanzada'/>"><fmt:message key="menu.busqueda"/></a></li>
    </ul>
</body>
</html>