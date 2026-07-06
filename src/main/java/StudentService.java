import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentService {
    private List<GoodStudent> goodStudents = new ArrayList<>();
    private List<NormalStudent> normalStudents = new ArrayList<>();

    public void readGoodStudents(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank() || line.startsWith("fullName")) {
                    continue;
                }
                String[] data = line.split(",");
                Validator.validateFullName(data[0].trim());
                LocalDate doB = Validator.validateDoB(data[1].trim());
                Validator.validatePhoneNumber(data[3].trim());

                GoodStudent student = new GoodStudent(
                        data[0].trim(),
                        doB,
                        data[2].trim(),
                        data[3].trim(),
                        data[4].trim(),
                        data[5].trim(),
                        Double.parseDouble(data[6].trim()),
                        data[7].trim()
                );

                goodStudents.add(student);
                student.showMyInfor();
            }
        } catch (InvalidPhoneNumberException | InvalidDOBException | InvalidFullNameException e) {
            System.out.println(e.getMessage());

        } catch (Exception e) {
            System.out.println("Input files have unknow errors !!!");
        }
    }
    public void readNormalStudents(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank() || line.startsWith("fullName")) {
                    continue;
                }

                String[] data = line.split(",");
                Validator.validateFullName(data[0].trim());
                LocalDate doB = Validator.validateDoB(data[1].trim());
                Validator.validatePhoneNumber(data[3].trim());

                NormalStudent student = new NormalStudent(
                        data[0].trim(),
                        doB,
                        data[2].trim(),
                        data[3].trim(),
                        data[4].trim(),
                        data[5].trim(),
                        Integer.parseInt(data[6].trim()),
                        Double.parseDouble(data[7].trim())
                );

                normalStudents.add(student);
                student.showMyInfor();
                DatabaseUtil.insertStudent(student);
            }
        } catch (InvalidFullNameException | InvalidDOBException | InvalidPhoneNumberException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Input files have unknow errors !!!");
        }
    }

    public List<Student> chooseCandidate(int number) {
        List<Student> result = new ArrayList<>();
        goodStudents.sort(
                Comparator.comparingDouble(GoodStudent::getGpa).reversed().thenComparing(GoodStudent::getFullName)
        );
        normalStudents.sort(
                Comparator.comparingDouble(NormalStudent::getEntryTestScore).reversed()
                        .thenComparing(Comparator.comparingInt(NormalStudent::getEnglishScore).reversed().thenComparing(NormalStudent::getFullName))
        );
        for(GoodStudent student : goodStudents){
            if(result.size() < number){
                result.add(student);
            }
        }
        return result;
    }
    public void showAllNameAndPhone(){
        List<Student> allStudents = new ArrayList<>();
        allStudents.addAll(goodStudents);
        allStudents.addAll(normalStudents);

        allStudents.sort(
                Comparator.comparing(Student::getFullName).reversed().thenComparing(Student::getPhoneNumber)
        );
        for(Student student : allStudents){
            System.out.println(student.getFullName() + "-" + student.getPhoneNumber());
        }
    }


}
