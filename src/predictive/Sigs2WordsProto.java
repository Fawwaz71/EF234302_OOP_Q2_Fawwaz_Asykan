package predictive;

import java.util.Set;

public class Sigs2WordsProto {

    public static void main(String[] args) {

        if (args.length < 2) {
            return;
        }

        String dictPath = args[0];

        for (int i = 1; i < args.length; i++) {
            String sig = args[i];
            Set<String> words = PredictivePrototype.signatureToWords(sig, dictPath);
            System.out.println(sig + ": " + words);
        }
    }
}
