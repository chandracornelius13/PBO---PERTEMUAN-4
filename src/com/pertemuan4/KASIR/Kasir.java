package com.pertemuan4.KASIR;

import java.util.Scanner;

public class Kasir {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner (System.in);

        System.out.println("=== KASIR ===");

        System.out.print("Masukkan Nama Pembeli : ");
        String nama = scanner.nextLine();

        System.out.print("Masukkan Nama Produk : ");
        String produk = scanner.nextLine();

        System.out.print("Masukkan Harga : ");
        float harga = scanner.nextFloat();

        System.out.print("Masukkan Jumlah Produk : ");
        int jumlah = scanner.nextInt();

        float total = harga * jumlah;

        System.out.println("nama " + nama);
        System.out.println("produk " + produk);
        System.out.println("Harga " + harga);
        System.out.println("Jumlah " + jumlah);
        System.out.println("total " + total);
        }
}
