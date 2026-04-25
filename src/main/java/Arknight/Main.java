/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arknight;

/**
 *
 * @author LENOVO
 */
    
public class Main {
    // Class Main untuk menjalankan program
    public static void main(String[] args) {
        System.out.println("=== DEPLOYMENT OPERATOR 1 (CONSTRUCTOR 1) ===");
        // 5. Membuat object 1 dari constructor 1
        OperatorEndfield operator1 = new OperatorEndfield("Endministrator", "Support"); 
        
        // Memanggil method tanpa nilai balik
        operator1.tampilkanStatus(); 
        
        // Memanggil method dengan nilai balik
        int damageOp1 = operator1.keluarkanUltimate(2); // Multiplier skill x2
        System.out.println(operator1.nama + " menggunakan skill! Total damage: " + damageOp1 + "\n");


        System.out.println("=== DEPLOYMENT OPERATOR 2 (CONSTRUCTOR 2) ===");
        // 6. Membuat object 2 dari constructor 2
        OperatorEndfield operator2 = new OperatorEndfield("Perlica", "Supervisor", 40, 850); 
        
        // Memanggil method tanpa nilai balik
        operator2.tampilkanStatus();
        
        // Memanggil method dengan nilai balik
        int damageOp2 = operator2.keluarkanUltimate(5); // Multiplier skill x5
        System.out.println(operator2.nama + " menggunakan skill! Total damage: " + damageOp2);
    }
}
    
    
