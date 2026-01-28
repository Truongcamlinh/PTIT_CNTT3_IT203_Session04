import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Ex04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma the thu vien: ");
        String code = sc.nextLine();

        String regexFull = "^([A-Z]{2})(\\d{4})(\\d{5})";
        Pattern pattern = Pattern.compile(regexFull);
        Matcher matcher = pattern.matcher(code);

        if (matcher.matches()) {
            System.out.println("Ma the hop le");
        } else {
            if (!code.matches("^[A-Z]{2}.*")) {
                System.out.println("Thieu hoac sai tien to (2 chu cai in hoa)");
            }
            else  if(!code.matches("^[A-Z]{2}\\d{4}.*")){
                System.out.println("Nam khong hop le (phai gom 4 chu so)");
            }
            else if(!code.matches("^[A-Z]{2}\\d{4}\\d{5}$")){
                System.out.println("Thieu hoac sai 5 chu so cuoi");
            }
            else {
                System.out.println("Ma the hop le");
            }
        }
    }
}
