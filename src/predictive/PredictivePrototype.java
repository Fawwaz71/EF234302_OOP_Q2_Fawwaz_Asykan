package predictive;

import java.io.File;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class PredictivePrototype {

    public static String wordToSignature(String word) {
        StringBuffer sb = new StringBuffer();
        String w = word.toLowerCase();

        for (int i = 0; i < w.length(); i++) {
            char c = w.charAt(i);
            if (c >= 'a' && c <= 'z') {
                sb.append(letterToDigit(c));
            } else {
                sb.append(" ");
            }
        }

        return sb.toString();
    }

    private static char letterToDigit(char c) {
        if ("abc".indexOf(c) != -1) return '2';
        if ("def".indexOf(c) != -1) return '3';
        if ("ghi".indexOf(c) != -1) return '4';
        if ("jkl".indexOf(c) != -1) return '5';
        if ("mno".indexOf(c) != -1) return '6';
        if ("pqrs".indexOf(c) != -1) return '7';
        if ("tuv".indexOf(c) != -1) return '8';
        if ("wxyz".indexOf(c) != -1) return '9';
        return ' ';
    }

    public static Set<String> signatureToWords(String sig, String dictPath) {
        Set<String> result = new TreeSet<>();

        try {
            Scanner sc = new Scanner(new File(dictPath));
            while (sc.hasNextLine()) {
                String word = sc.nextLine().trim().toLowerCase();
                if (word.matches("[a-z]+")) {
                    String wsig = wordToSignature(word);
                    if (wsig.equals(sig)) result.add(word);
                }
            }
            sc.close();
        } catch (Exception e) {
        }

        return result;
    }
}
