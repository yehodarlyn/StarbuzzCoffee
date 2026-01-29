/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prueba;

import abstr.Beverage;
import decorators.Chocolate;
import decorators.WhippedCream;
import model.Decaf;

/**
 *
 * @author jonyco
 */
public class StarbuzzTest {

    public static void main(String[] args) {

//unn Decaf con doble Chocolate y Crema Batida
        Beverage bebida = new Decaf();
        bebida = new Chocolate(bebida);
        bebida = new Chocolate(bebida); 
        bebida = new WhippedCream(bebida);

        System.out.println("Orden: " + bebida.getDescription());
        System.out.println("Costo total: $" + bebida.cost());
    }
}

