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
public class DTRConversionServlet extends HttpServlet {

    @EJB CurrencyConvertorSBLocal sb;
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Double dollar = Double.parseDouble(request.getParameter("dollar"));
        Double rand = sb.dollarToRand(dollar);
        
        request.setAttribute("rand", rand);
        request.setAttribute("dollar", dollar);
        
        RequestDispatcher rd = request.getRequestDispatcher("dollar_to_rand_outcome.jsp");
        rd.forward(request, response);
    }

}
