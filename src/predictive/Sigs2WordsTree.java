package predictive;

import java.util.Set;

public class Sigs2WordsTree {

    public static void main(String[] args) {

        if (args.length < 2) {
            return;
        }

        String dictPath = args[0];
        DictionaryTreeImpl dict = null;

        try {
            dict = new DictionaryTreeImpl(dictPath);
        } catch (Exception e) {
            return;
        }

        for (int i = 1; i < args.length; i++) {
            String sig = args[i];
            Set<String> words = dict.signatureToWords(sig);
            System.out.println(sig + ": " + words);
        }
    }
}
