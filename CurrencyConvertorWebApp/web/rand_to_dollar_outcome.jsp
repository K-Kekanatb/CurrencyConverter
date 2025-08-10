<%-- 
    Document   : rand_to_dollar_outcome
    Created on : 10 Aug 2025, 6:42:06 PM
    Author     : khuts
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Rand To Dollar Outcome Page</title>
    </head>
    <body>
        <h1>Dollar Outcome</h1>
        <%
            Double dollar = (Double)request.getAttribute("dollar");
            Double rand = (Double)request.getAttribute("rand");
        %>
        <p>
            <b>R<%=rand%> = <b>$<%=dollar%></b>
        </p>
        <ul>
            <li><a href="menu.jsp">Menu</a></li>
            <li><a href="index.html">Home</a></li>
        </ul>
    </body>
</html>
