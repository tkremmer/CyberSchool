import com.formdev.flatlaf.FlatDarkLaf;
import src.Controller.CSController;
import src.Model.*;

public class Main {
    public static void main(String[] args) {
        FlatDarkLaf.setup();
        new CSController();
    }
}