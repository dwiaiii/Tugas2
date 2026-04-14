/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas2;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class Tugas2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama;
        double n1, n2, n3, rata;
        String hadiah;

        System.out.println("PROGRAM HITUNG NILAI RATA-RATA");
        
        System.out.print("Nama Siswa : ");
        nama = input.nextLine();

        System.out.print("Nilai Pertandingan I : ");
        n1 = input.nextDouble();

        System.out.print("Nilai Pertandingan II : ");
        n2 = input.nextDouble();

        System.out.print("Nilai Pertandingan III : ");
        n3 = input.nextDouble();

        rata = (n1 + n2 + n3) / 3;

        if (rata >= 85) {
            hadiah = "Seperangkat Komputer P4";
        } else if (rata >= 70) {
            hadiah = "Uang sebesar Rp. 500,000";
        } else {
            hadiah = "Hiburan";
        }
        System.out.println("\nSiswa yang bernama " + nama);
        System.out.println("Memperoleh nilai rata-rata " + rata +
                " dari hasil perlombaan yang diikutinya dan berhak mendapatkan hadiah " + hadiah);
    }
}