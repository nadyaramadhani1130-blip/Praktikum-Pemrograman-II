package cores.input.validator;

public class NumValidator implements ValidatorStrategy {
    @Override
    public boolean validate(String input) {
        if(input == null) return false;
        try {
            Integer.parseInt(input);
            return true;
        }  catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    public String message() {
        return "Masukkan angka.";
    }
}