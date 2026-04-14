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
public class Tugasnodua {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama;
        double keaktifan, tugas, ujian;
        double nmKeaktifan, nmTugas, nmUjian, nilaiAkhir;
        String grade;

        
        System.out.println("PROGRAM HITUNG NILAI AKHIR\n");

        System.out.print("Nama Siswa       : ");
        nama = input.nextLine();

        System.out.print("Nilai Keaktifan  : ");
        keaktifan = input.nextDouble();

        System.out.print("Nilai Tugas      : ");
        tugas = input.nextDouble();

        System.out.print("Nilai Ujian      : ");
        ujian = input.nextDouble();

        
        nmKeaktifan = keaktifan * 0.20;
        nmTugas = tugas * 0.30;
        nmUjian = ujian * 0.50;

        
        nilaiAkhir = nmKeaktifan + nmTugas + nmUjian;

       
        if (nilaiAkhir >= 80) {
            grade = "A";
        } else if (nilaiAkhir >= 70) {
            grade = "B";
        } else if (nilaiAkhir >= 59) {
            grade = "C";
        } else if (nilaiAkhir >= 50) {
            grade = "D";
        } else {
            grade = "E";
        }

        
        System.out.println("\nSiswa yang bernama " + nama);
        System.out.println("Dengan Nilai Persentasi Yang dihasilkan:");

        System.out.println("Nilai Keaktifan * 20% : " + nmKeaktifan);
        System.out.println("Nilai Tugas * 30%     : " + nmTugas);
        System.out.println("Nilai Ujian * 50%     : " + nmUjian);

        System.out.println("\nJadi Siswa yang bernama " + nama +
                " memperoleh nilai akhir sebesar " + nilaiAkhir);

        System.out.println("Grade nilai yang didapat adalah " + grade);
    }
}

