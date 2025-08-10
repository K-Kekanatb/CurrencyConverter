/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import za.ac.tut.ejb.bl.CurrencyConvertorSBLocal;

/**
 *
 * @author khuts
 */
public class RTDConversionServlet extends HttpServlet {

    @EJB CurrencyConvertorSBLocal sb;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Double rand = Double.parseDouble(request.getParameter("rand"));
        Double dollar = sb.randToDollar(rand);
        
        request.setAttribute("rand", rand);
        request.setAttribute("dollar", dollar);
        
        RequestDispatcher rd = request.getRequestDispatcher("rand_to_dollar_outcome.jsp");
        rd.forward(request, response);
    }

}
