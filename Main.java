package PERTEMUAN.pertemuan2;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();
        list.add("alwan");
        list.add("ama");
        list.add("hafiza");
        System.out.print("masukkan nama : ");
        list.add(input.nextLine());

        System.out.println(list.toString());
        list.set(2, "de fikri");
        System.out.println(list.toString());
        System.out.println(list.get(0));
        list.remove(list.get(0));
        System.out.println(list.toString());
    }
}