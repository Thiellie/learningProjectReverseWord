package Thiellies.reverse.service;

import Thiellies.reverse.customerSide.Input;

public class Words {
    private String word;


    public Words(){
        this.word = new Input().getInput();
    }

    public String getWord(){
        return word;
    }

    public String getConvertedWord(){
        return convertWord(word);
    }


    public String convertWord(String word){
        String[] listOfWord = word.split("");
        String wordConverted = "";
        for(int i = listOfWord.length - 1; i > -1; i--){
            wordConverted = wordConverted + listOfWord[i];
        }
        return wordConverted;
    }

}
