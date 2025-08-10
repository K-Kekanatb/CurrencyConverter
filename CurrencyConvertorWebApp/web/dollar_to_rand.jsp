<%-- 
    Document   : dollar_to_rand
    Created on : 10 Aug 2025, 6:48:29 PM
    Author     : khuts
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Dollar To Rand Page</title>
    </head>
    <body>
        <h1>Dollar Amount</h1>
        <p>
            Please enter the Rand amount below to convert
        </p>
        <form action="DTRConversionServlet" method="POST">
            <table>
                <tr>
                    <td>Dollar amount: </td>
                    <td><input type="text" name="dollar" /></td>
                </tr>
                <tr>
                    <td></td>
                    <td><input type="submit" value="CONVERT" /></td>
                </tr>
            </table>
        </form>
    </body>
</html>
