package predictive;

import java.io.File;
import java.util.*;

public class DictionaryListImpl implements Dictionary {

    private List<WordSig> list = new ArrayList<>();

    public DictionaryListImpl(String filePath) {
        try {
            Scanner sc = new Scanner(new File(filePath));
            while (sc.hasNextLine()) {
                String word = sc.nextLine().trim().toLowerCase();
                if (isValidWord(word)) {
                    list.add(new WordSig(word));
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
        Set<String> results = new TreeSet<>();
        for (WordSig ws : list) {
            if (ws.getSignature().equals(signature)) {
                results.add(ws.getWord());
            }
        }
        return results;
    }
}
