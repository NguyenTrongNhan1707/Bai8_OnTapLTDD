package Class;

import java.util.Date;
import java.util.Scanner;

public class CBGV extends Nguoi{

    private double luongCung125;
    private double thuong125;
    private double phat125;
    private double thucLinh125;

    public CBGV(){ super();}
    public CBGV(String hoTen125, Date ngaySinh125, String queQuan125, double luongCung125,double thuong125,double phat125,double thucLinh125){
        super(hoTen125, ngaySinh125, queQuan125);
        this.luongCung125 = luongCung125;
        this.thuong125 = thuong125;
        this.phat125 = phat125;
        this.thucLinh125 = thucLinh125;
    }
    public double getluongCung125(){
        return this.luongCung125;
    }
    public void setluongCung125(double luongCung125){
        this.luongCung125 = luongCung125;
    }
    public double getthuong125(){
        return this.thuong125;
    }
    public void setthuong125(double thuong125){
        this.thuong125 = thuong125;
    }
    public double getphat125(){
        return this.phat125;
    }
    public void setphat125(double phat125){
        this.phat125 = phat125;
    }
    public double getthucLinh125(){
        return this.thucLinh125;
    }
    public void setthucLinh125(double thucLinh125){
        this.thucLinh125 = thucLinh125;
    }

    public void nhap(Scanner sc){
        super.nhap(sc);
        System.out.print("Nhap luong cung: ");
        this.luongCung125 = sc.nextDouble();
        System.out.print("Nhap thuong: ");
        this.thuong125 = sc.nextDouble();
        System.out.print("Nhap phat: ");
        this.phat125 = sc.nextDouble();
        sc.nextLine();
        this.thucLinh125 = this.luongCung125+this.thuong125-this.phat125;
    }
    public void hienThi(){
        super.hienThi();
        System.out.printf("Luong cung: %.2f    ", luongCung125);
        System.out.printf("Thuong: %.2f    ", thuong125);
        System.out.printf("Phat: %.2f    ", phat125);
        System.out.printf("Thuc linh: %.2f\n", thucLinh125);
    }
}
