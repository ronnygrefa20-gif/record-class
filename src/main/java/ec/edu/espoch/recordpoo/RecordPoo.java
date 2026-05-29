/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.recordpoo;

import ec.edu.espoch.recordpoo.pooRecord.Person;
import ec.edu.espoch.recordpoo.pooRecord.Product;

/**
 *
 * @author Ronny G
 */
public class RecordPoo {

    public static void main(String[] args) {
      /*Person person= new Person ("Ronny",19);
        System.out.println("date one: "+ person.name());
        System.out.println("date two: "+ person.age());*/
        
        Product product = new Product("maiz",-19);
        product.displayinfo();
    }
}
