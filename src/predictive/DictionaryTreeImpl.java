package predictive;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class DictionaryTreeImpl implements Dictionary {

    private static class Node {
        Set<String> words = new TreeSet<>();
        Node[] children = new Node[8];
    }

    private final Node root = new Node();

    public DictionaryTreeImpl(String dictPath) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(dictPath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String w = line.trim().toLowerCase();
                if (!isValidWord(w)) continue;
                String sig = PredictivePrototype.wordToSignature(w);
                addWord(w, sig);
            }
        }
    }

    private int idxOfDigit(char d) {
        return d - '2';
    }

    private void addWord(String word, String signature) {
        Node node = root;
        for (int i = 0; i < signature.length(); i++) {
            int idx = idxOfDigit(signature.charAt(i));
            if (idx < 0 || idx >= 8) return;
            if (node.children[idx] == null) node.children[idx] = new Node();
            node = node.children[idx];
            node.words.add(word);
        }
    }

    @Override
    public boolean isValidWord(String word) {
        return word != null && word.matches("[a-z]+");
    }

    @Override
    public Set<String> signatureToWords(String signature) {
        if (signature == null || signature.isEmpty()) return Collections.emptySet();
        Node node = root;
        for (int i = 0; i < signature.length(); i++) {
            int idx = idxOfDigit(signature.charAt(i));
            if (idx < 0 || idx >= 8) return Collections.emptySet();
            if (node.children[idx] == null) return Collections.emptySet();
            node = node.children[idx];
        }
        Set<String> result = new TreeSet<>();
        int len = signature.length();
        for (String w : node.words) {
            if (w.length() >= len) result.add(w.substring(0, len));
        }
        return result;
    }
}
