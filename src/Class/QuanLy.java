package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {

    private ArrayList<CBGV> dscb125;

    public QuanLy(){
        dscb125 = new ArrayList<CBGV>();
    }
    public void themCBGV(CBGV cb){
        dscb125.add(cb);
    }
    public void nhap(Scanner sc){
        
        int n;
        System.out.print("Nhap so luong can bo: ");
        n = sc.nextInt();
        sc.nextLine();
        for(int i = 0;i<n;i++)
        {
            CBGV cb = new CBGV();
            System.out.printf("Nhap thong tin cua can bo thu %d :\n", i+1);
            cb.nhap(sc);
            themCBGV(cb);
        }
    }
    public void hienThi(){
        for(CBGV cb: dscb125){
            System.out.println("----------------------------");
            cb.hienThi();
            System.out.println("----------------------------");
        }
    }
    public void timKiem(){
        for(CBGV cb : dscb125){
            if(cb.getthucLinh125()>8000000)
            {
                System.out.println("----------------------------");
                cb.hienThi();
                System.out.println("----------------------------");
            }
            else
            {
                System.out.println("Khong co can bo nao tren 8tr");
            }
        }
    }
        

}
