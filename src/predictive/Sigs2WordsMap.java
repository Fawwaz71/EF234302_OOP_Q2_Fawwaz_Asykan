package predictive;

import java.util.Set;

public class Sigs2WordsMap {

    public static void main(String[] args) {

        if (args.length < 2) {
            return;
        }

        String filePath = args[0];
        DictionaryMapImpl dict = new DictionaryMapImpl(filePath);

        for (int i = 1; i < args.length; i++) {
            String sig = args[i];
            Set<String> words = dict.signatureToWords(sig);
            System.out.println(sig + ": " + words);
        }
    }
}
