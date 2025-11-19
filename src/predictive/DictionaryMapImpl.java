package predictive;

import java.io.File;
import java.util.*;

public class DictionaryMapImpl implements Dictionary {

    private Map<String, Set<String>> map = new HashMap<>();

    public DictionaryMapImpl(String filePath) {
        try {
            Scanner sc = new Scanner(new File(filePath));
            while (sc.hasNextLine()) {
                String word = sc.nextLine().trim().toLowerCase();
                if (isValidWord(word)) {
                    String sig = PredictivePrototype.wordToSignature(word);
                    if (!map.containsKey(sig)) {
                        map.put(sig, new TreeSet<String>());
                    }
                    map.get(sig).add(word);
                }
            }
            sc.close();
        } catch (Exception e) {
        }
    }

    @Override
    public boolean isValidWord(String word) {
        if (word == null) return false;
        return word.matches("[a-z]+");
    }

    @Override
    public Set<String> signatureToWords(String signature) {
        if (map.containsKey(signature)) {
            return map.get(signature);
        }
        return new TreeSet<String>();
    }
}
