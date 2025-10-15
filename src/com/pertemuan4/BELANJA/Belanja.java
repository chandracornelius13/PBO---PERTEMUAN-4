package com.pertemuan4.BELANJA;

import java.util.ArrayList;
import java.util.Scanner;

public class Belanja {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner (System.in);
        ArrayList<String> daftarBelanja = new ArrayList();

        while (true) {
            System.out.print("Masukkan Nama Barang : ");
            String Barang = scanner.nextLine();

            if (Barang.equalsIgnoreCase("Selesai")){
                break;
            }
            daftarBelanja.add(Barang);
        }
            for ( int i = 0; i < daftarBelanja.size(); i++) {
                System.out.println((i+1) + "." + daftarBelanja.get(i));
                
            }
            
        

        System.out.println("=== Program Belanja===");
        for (int i = 0; i < daftarBelanja.size(); i++) {
            System.out.println("Barang ke- " + (i+1) + " . " + daftarBelanja.get(i));
            
        }
    
    }
 
}

