package Thiellies.reverse.customerSide;
import java.util.Scanner;

public class Input {
    private String input;

    public Input(){
        this.input = new Scanner(System.in).nextLine();
    }

    public String getInput(){
        return input;
    };

}
