/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sepakbola;

/**
 *
 * @author acerr
 */
import java.util.ArrayList;

public class MainClass {
    public static void main(String[] args) {

        ArrayList<Pemain> daftarPemain = new ArrayList<>();

        daftarPemain.add(new Kiper("Adit", 1, 45));
        daftarPemain.add(new Penyerang("Rangga", 9, 20));
        daftarPemain.add(new Gelandang("Fajar", 8, 12));

        TimSepakBola tim = new TimSepakBola();

        System.out.println("=========== DATA PEMAIN ===========");

        for (Pemain p : daftarPemain) {
            tim.tampilPeran(p);  // Polymorphic Argument
        }
    }
}