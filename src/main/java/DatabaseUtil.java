import java.sql.*;

public class DatabaseUtil {
    public static final String URL = "jdbc:mysql://localhost:3307/student_recruitment";
    public static final String USER = "root";
    public static final String PASSWORD = "123456";
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL,USER, PASSWORD);
    }
    public static void createTable() throws SQLException{
        String sql = """
                CREATE TABLE IF NOT EXISTS students (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    type VARCHAR(20),
                    full_name VARCHAR(50),
                    dob DATE,
                    sex VARCHAR(20),
                    phone_number VARCHAR(10),
                    university_name VARCHAR(100),
                    grade_level VARCHAR(50),
                    gpa DOUBLE,
                    best_reward_name VARCHAR(100),
                    english_score INT,
                    entry_test_score DOUBLE
                )
                """;
        try(Connection connection = getConnection();
            Statement statement = connection.createStatement()){
            statement.execute(sql);
        }
    }
    public static void insertStudent(Student student) throws SQLException{
        String sql = """
                INSERT INTO students(type, full_name, dob, sex, phone_number, university_name,
                                                                          grade_level, gpa, best_reward_name, english_score, entry_test_score)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try(Connection connection = getConnection();
        PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setString(1, student instanceof GoodStudent ? "GoodStudent" : "Normal Student");
            ps.setString(2, student.getFullName());
            ps.setDate(3, java.sql.Date.valueOf(student.getDoB()));
            ps.setString(4, student.getSex());
            ps.setString(5, student.getPhoneNumber());
            ps.setString(6, student.getUniversityName());
            ps.setString(7, student.getGradeLevel());
            if(student instanceof GoodStudent goodStudent){
                ps.setDouble(8, goodStudent.getGpa());
                ps.setString(9, goodStudent.getBestRewardName());
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.DOUBLE);
            }else {
                NormalStudent normalStudent = (NormalStudent) student;
                ps.setNull(8,Types.DOUBLE);
                ps.setNull(9, Types.VARCHAR);
                ps.setInt(10, normalStudent.getEnglishScore());
                ps.setDouble(11, normalStudent.getEntryTestScore());

            }
            ps.executeUpdate();
        }
    }
}
