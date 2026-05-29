/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.recordpoo.pooRecord;

/**
 *
 * @author Ronny G
 */
public record Product ( String name, double price ) {
    public Product {
        if (price <0){
            System.out.println("no se puede ingresar valores negativos ");
        }
        
    }
    public String displayinfo(){
        return "name :"+ name +"price"+price; 
    }
}
