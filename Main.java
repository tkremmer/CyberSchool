import com.formdev.flatlaf.FlatDarkLaf;
import Controller.CSController;

public class Main {
    public static void main(String[] args) {
        FlatDarkLaf.setup();
        new CSController();
    }
}