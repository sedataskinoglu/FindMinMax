import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
   int[] list = {56 , 78, 66 , -20 , 1};
        Integer closeMin = null;
        Integer closeMax = null;

   Scanner sc= new Scanner(System.in);
   System.out.print("sayi giriniz:");
   int sayi= sc.nextInt();

        System.out.println("girilen sayi:" +sayi);

   Arrays.sort(list);

   for (int i : list){
       if(i<sayi){
           if (closeMin == null || i > closeMin) {
               closeMin = i;
           }
       } else if (i > sayi) {
           if (closeMax == null || i < closeMax) {
               closeMax = i;
           }
       }
   }


        if (closeMin != null)
            System.out.println("Girilen sayıdan küçük en yakın sayı : " + closeMin);
        else
            System.out.println("Girilen sayıdan küçük bir sayı bulunamadı.");

        if (closeMax != null)
            System.out.println("Girilen sayıdan büyük en yakın sayı : " + closeMax);
        else
            System.out.println("Girilen sayıdan büyük bir sayı bulunamadı.");


    }
}