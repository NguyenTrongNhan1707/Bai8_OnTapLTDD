package Test;

import java.util.Scanner;

import Class.QuanLy;

public class TestClass {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLy ql = new QuanLy();
        ql.nhap(sc);
        System.out.println("Danh sach can bo co luong tren 8 trieu:");
        ql.timKiem();
    }

}
