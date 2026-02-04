package Thiellies.reverse.service;
import Thiellies.reverse.customerSide.Input;

public class Sentences {
    private String sentence = "";

    public Sentences(){
        this.sentence = new Input().getInput();
    }

    public String getSentence(){
        return sentence;
    }

    public String getReverseSentence(){
        String[] sentenceParts = sentence.split("(?<=[ !])|(?=[ !])");
        String result = "";
        for(int i = sentenceParts.length - 1; i > -1; i--){
            result = result + sentenceParts[i];
        }
        return result;
    }
}
