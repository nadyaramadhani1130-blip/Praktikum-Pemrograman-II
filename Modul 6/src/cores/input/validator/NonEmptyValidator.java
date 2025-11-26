package cores.input.validator;

public class NonEmptyValidator implements ValidatorStrategy {
    @Override
    public boolean validate(String input) {
        return input != null && !input.trim().isEmpty();
    }

    @Override
    public String message() {
        return "Anda belum memilih.";
    }
}