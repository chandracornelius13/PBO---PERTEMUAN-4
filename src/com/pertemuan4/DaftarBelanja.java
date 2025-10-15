package com.pertemuan4;

import java.util.ArrayList;
import java.util.Scanner;

public class DaftarBelanja {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> daftarBelanja = new ArrayList<>();

        System.out.println("=== Program Daftar Belanja ===");
        String barang;

        while (true) {
            System.out.print("Masukkan nama barang : ");
            barang = input.nextLine();

            if (barang.equalsIgnoreCase("selesai")) {
                break;
            }

            daftarBelanja.add(barang);
        }

        System.out.println("\nDaftar belanja kamu:");
        for (String item : daftarBelanja) {
            System.out.println("- " + item);
        }

        System.out.println("\nTerima kasih telah menggunakan program ini!");
        input.close();
    }
}
