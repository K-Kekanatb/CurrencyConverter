<%-- 
    Document   : rand_to_dollar
    Created on : 10 Aug 2025, 6:22:02 PM
    Author     : khuts
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Rand To Dollar Conversion Page</title>
    </head>
    <body>
        <h1>Rand Amount</h1>
        <p>
            Please enter the Rand amount below to convert
        </p>
        <form action="RTDConversionServlet" method="POST">
            <table>
                <tr>
                    <td>Rand amount: </td>
                    <td><input type="text" name="rand" /></td>
                </tr>
                <tr>
                    <td></td>
                    <td><input type="submit" value="CONVERT" /></td>
                </tr>
            </table>
        </form>
    </body>
</html>
