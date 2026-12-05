package Pertemuan2;

import java.util.Scanner;
     
public class ngojay {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double luas, alas, segitiga;
    
        System.out.print("MASUKKAN ALAS : ");
        alas = input.nextDouble();

        System.out.print("MASUKKAN TINGGI SEGITIGA : ");
        segitiga = input.nextDouble();

        luas = 0.5 * alas * segitiga;

        System.out.println("HASIL : " + luas);
        input.close();
    }
}

    

