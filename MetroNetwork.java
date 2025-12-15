/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package riyadhmetroproject;

public class MetroNetwork { // تم إزالة <t>
   
    CircularLine line1;
    CircularLine line2;
    CircularLine line3;

    public MetroNetwork() {
        // تهيئة كل خط باسمه لضمان تحميل محطاته الصحيحة
        line1 = new CircularLine("Line 1 (Orange Line)");
        line2 = new CircularLine("Line 2 (Yellow Line)");
        line3 = new CircularLine("Line 3 (Green Line)");
    }
} 
    

   
