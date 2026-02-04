package Thiellies.reverse;
import Thiellies.reverse.service.Words;
import Thiellies.reverse.service.Sentences;



public class Main {
    public static void main(String[] args){

        System.out.println("Geef mij een woord dat ik kan omdraaien: ");
        Words customerInput = new Words();
        System.out.println("Het omgekeerde woord is: " + customerInput.getConvertedWord());

        System.out.println("Geef mij een zin die ik kan omdraaien: ");
        Sentences customInput = new Sentences();
        System.out.println("De omgekeerde zin is: " + customInput.getReverseSentence());
    }
}
