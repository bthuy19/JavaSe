import java.time.LocalDate;

public class NormalStudent extends Student{
    private int englishScore;
    private double entryTestScore;

    public NormalStudent(String fullName, LocalDate doB, String sex, String phoneNumber, String universityName, String gradeLevel, int englishScore, double entryTestScore) {
        super(fullName, doB, sex, phoneNumber, universityName, gradeLevel);
        this.englishScore = englishScore;
        this.entryTestScore = entryTestScore;
    }
    public void showMyInfor(){
        System.out.println("NormalStudent{" + getBasicInfor()
                + ", englishScore=" + englishScore
                + ", entryTestScore=" + entryTestScore + "}");

    }

    public int getEnglishScore() {
        return englishScore;
    }

    public double getEntryTestScore() {
        return entryTestScore;
    }
}
