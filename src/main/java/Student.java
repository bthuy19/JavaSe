import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Student {
    private String fullName ;
    private LocalDate doB ;
    private String sex ;
    private String phoneNumber ;
    private String universityName;
    private String gradeLevel;

    protected static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Student(String fullName, LocalDate doB, String sex, String phoneNumber, String universityName, String gradeLevel) {
        this.fullName = fullName;
        this.doB = doB;
        this.sex = sex;
        this.phoneNumber = phoneNumber;
        this.universityName = universityName;
        this.gradeLevel = gradeLevel;
    }
    public abstract void showMyInfor();
    protected String getBasicInfor(){
        return "fullName=" + fullName
                + ", doB=" + doB.format(FORMATTER)
                + ", sex=" + sex
                + ", phoneNumber=" + phoneNumber
                + ", universityName=" + universityName
                + ", gradeLevel=" + gradeLevel;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public LocalDate getDoB() {
        return doB;
    }

    public void setDoB(LocalDate doB) {
        this.doB = doB;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    public String getGradeLevel() {
        return gradeLevel;
    }

    public void setGradeLevel(String gradeLevel) {
        this.gradeLevel = gradeLevel;
    }
}
