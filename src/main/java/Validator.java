import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class Validator {
    public static final DateTimeFormatter DOB_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    public static void validateFullName(String fullName) throws InvalidFullNameException{
        if(fullName == null || fullName.length() < 10 || fullName.length() > 50){
            throw new InvalidFullNameException("Invalid Full name :" + fullName);
        }

    }
    public static LocalDate validateDoB(String doB) throws InvalidDOBException{
        try {
            return LocalDate.parse(doB, DOB_FORMATTER);
        }catch (DateTimeParseException e){
            throw new InvalidDOBException("Invalid doB" + doB);
        }
    }
    public static void validatePhoneNumber(String phoneNumber) throws InvalidPhoneNumberException{
        if(phoneNumber == null || !phoneNumber.matches("^(090|098|091|031|035|038)\\d{7}$")){
            throw new InvalidPhoneNumberException("invalid phone number "+ phoneNumber);
        }

    }

}
