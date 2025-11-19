package predictivegui;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import predictive.Dictionary;
import predictive.DictionaryTreeImpl;

public class Model {

    private Dictionary myDictionary;
    private List<String> savedWords = new ArrayList<>();
    private StringBuilder currentSignature = new StringBuilder();
    private List<String> currentMatches = new ArrayList<>();
    private int matchPosition = 0;

    public Model(String dictionaryPath) {
        try {
            myDictionary = new DictionaryTreeImpl(dictionaryPath);
        } catch (Exception e) {
            System.out.println("Error loading dictionary.");
        }
    }

    public void pressDigit(int number) {
        currentSignature.append(number);
        updateMatches();
    }

    public void pressStar() {
        if (!currentMatches.isEmpty()) {
            matchPosition = matchPosition + 1;
            if (matchPosition >= currentMatches.size()) {
                matchPosition = 0;
            }
        }
    }

    public void pressZero() {
        if (!currentMatches.isEmpty()) {
            String word = currentMatches.get(matchPosition);
            savedWords.add(word);
        }
        clearCurrentWord();
    }

    public void pressHash() {
        int length = currentSignature.length();
        if (length > 0) {
            currentSignature.deleteCharAt(length - 1);
            updateMatches();
        }
    }

    private void updateMatches() {
        Set<String> matchSet = myDictionary.signatureToWords(currentSignature.toString());

        currentMatches.clear();
        currentMatches.addAll(matchSet);

        Collections.sort(currentMatches);
        matchPosition = 0;
    }

    private void clearCurrentWord() {
        currentSignature.setLength(0);
        currentMatches.clear();
        matchPosition = 0;
    }

    public String getDisplayedText() {
        if (savedWords.isEmpty()) {
            return "";
        } else {
            return String.join(" ", savedWords) + " ";
        }
    }

    public String getCurrentWord() {
        if (currentMatches.isEmpty()) {
            return "";
        } else {
            return currentMatches.get(matchPosition);
        }
    }
}
