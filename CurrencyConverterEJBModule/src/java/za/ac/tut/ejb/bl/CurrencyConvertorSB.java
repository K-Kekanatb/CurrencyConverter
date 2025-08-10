/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.ejb.bl;

import javax.ejb.Stateless;

/**
 *
 * @author khuts
 */
@Stateless
public class CurrencyConvertorSB implements CurrencyConvertorSBLocal {

    @Override
    public Double dollarToRand(double dollar) {
        return null;
    }

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")

    @Override
    public Double randToDollar(double rand) {
        return null;
    }
}
