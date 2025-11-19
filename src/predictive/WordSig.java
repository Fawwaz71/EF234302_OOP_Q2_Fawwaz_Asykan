package predictive;

public class WordSig implements Comparable<WordSig> {
    private String word;
    private String signature;

    public WordSig(String word) {
        this.word = word;
        this.signature = PredictivePrototype.wordToSignature(word);
    }

    public String getWord() {
        return word;
    }

    public String getSignature() {
        return signature;
    }

    @Override
    public int compareTo(WordSig ws) {
        return this.signature.compareTo(ws.signature);
    }
}
