package cores.input.validator;

public interface ValidatorStrategy {
    boolean validate(String input);
    String message();
}