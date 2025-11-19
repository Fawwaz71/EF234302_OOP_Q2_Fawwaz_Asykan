package predictive;

import java.util.Set;

public interface Dictionary {
    public boolean isValidWord(String word);
    public Set<String> signatureToWords(String signature);
}
