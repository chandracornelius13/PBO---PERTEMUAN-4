package com.pertemuan4.NILAI;

import java.util.Scanner;

public class Nilai {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner (System.in);

        System.out.println("=== Program Nilai ===");

        System.out.print("Jumlah Mahasiswa : ");
        int jumlah = scanner.nextInt();

        double[] nilai = new double[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan nilai Mahasiswa ke- " + (i+1) + " : ");
            nilai[i] = scanner.nextInt();
        }

        // Total Nilia 
        double totalNilai = 0;
        for (int i = 0; i < jumlah; i++) {
            totalNilai+=nilai[i];
            
        }

        double average = totalNilai / jumlah;

        System.out.println("rata-rata " + average);
        }
}
