/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorators;

import abstr.Beverage;
import abstr.CondimentDecorator;

/**
 *
 * @author jonyco
 */
public class Chocolate extends CondimentDecorator {

    public Chocolate(Beverage beverage) {
        this.beverage = beverage;
    }

    public String getDescription() {
        return beverage.getDescription() + ", Chocolate";
    }

    public double cost() {
        return beverage.cost() + 7.00;
    }
}

