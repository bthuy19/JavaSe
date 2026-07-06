import java.time.LocalDate;

public class GoodStudent extends Student{
    private double gpa;
    private String bestRewardName;

    public GoodStudent(String fullName, LocalDate doB, String sex, String phoneNumber, String universityName, String gradeLevel, double gpa, String bestRewardName) {
        super(fullName, doB, sex, phoneNumber, universityName, gradeLevel);
        this.gpa = gpa;
        this.bestRewardName = bestRewardName;
    }
    @Override
    public void showMyInfor(){
        System.out.println("GoodStudent{" + getBasicInfor()
                + ", gpa=" + gpa
                + ", bestRewardName=" + bestRewardName + "}");
    }

    public double getGpa() {
        return gpa;
    }

    public String getBestRewardName() {
        return bestRewardName;
    }
}
