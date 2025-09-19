package Class;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {

    private String hoTen125;
    private Date ngaySinh125;
    private String queQuan125;

    public Nguoi() {}
    public Nguoi(String hoTen125, Date ngaySinh125, String queQuan125){
        this.hoTen125 = hoTen125;
        this.ngaySinh125 = ngaySinh125;
        this.queQuan125 = queQuan125;
    }
    public String gethoTen125(){
        return hoTen125;
    }
    public void sethoTen125(String hoTen125){
        this.hoTen125 = hoTen125;
    }
    public Date getngaySinh125(){
        return ngaySinh125;
    }
    public void setngaySinh125(Date ngaySinh125){
        this.ngaySinh125 = ngaySinh125;
    }
    public String getqueQuan125(){
        return queQuan125;
    }
    public void setqueQuan125(String queQuan125){
        this.queQuan125 = queQuan125;
    }

    public void nhap(Scanner sc) {
        while (true)
        {
        System.out.print("Nhap ho ten: ");
        this.hoTen125 = sc.nextLine();
        if(!this.hoTen125.isEmpty() && this.hoTen125.matches("[\\p{L} ]+")) //Nếu để trống hoặc số thì nhập lại
        {
            break;
        }
        System.out.println("Ho ten khong hop le. Vui long nhap lai");
        }
        

        while (true) {
            try {
                System.out.print("Nhap ngay sinh (dd/MM/yyyy): ");
                String ngaySinhStr = sc.nextLine();

                // Định dạng ngày
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                sdf.setLenient(false); // bắt buộc đúng định dạng, không tự động sửa

                this.ngaySinh125 = sdf.parse(ngaySinhStr);
                break; // nếu parse thành công thì thoát vòng lặp
            } catch (Exception e) {
                System.out.println("Sai dinh dang ngay sinh. Vui long nhap lai (dd/MM/yyyy).");
            }
        }
        System.out.print("Nhap que quan: ");
        this.queQuan125 = sc.nextLine();
    }

    public void hienThi(){
        System.out.printf("Ho ten: %s     ", hoTen125);
        if (ngaySinh125 != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            System.out.printf("Ngay sinh: %s     ", sdf.format(ngaySinh125));
        } else {
            System.out.print("Ngay sinh: Chua nhap     ");
        }
        System.out.printf("Que quan: %s\n", queQuan125);
    }

}
