import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        try{
            DatabaseUtil.createTable();
            StudentService service = new StudentService();
            service.readGoodStudents("goodStudent.csv");
            service.readNormalStudents("normalStudent.csv");
            Scanner scanner = new Scanner(System.in);
            int number;
            do{
                System.out.println("Nhap so luong sinh vien can tuyen : ");
                number = Integer.parseInt(scanner.nextLine());
            }while (number < 11 || number > 15);

            System.out.println("Danh sach sinh vien trung tuyen:");
            List<Student> selectedStudents = service.chooseCandidate(number);
            for (Student student : selectedStudents){
                student.showMyInfor();
            }
            System.out.println("Danh sach sinh vien va so dien thoai: ");

            service.showAllNameAndPhone();
        }catch (Exception e){
            System.out.println("Input files have unknow errors !!!");
        }
    }
}
