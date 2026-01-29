/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import abstr.Beverage;

/**
 *
 * @author jonyco
 */
public class Decaf extends Beverage {
    public Decaf() {
        description = "Decaf";
    }
    public double cost() {
        return 30.00;
    }
}
