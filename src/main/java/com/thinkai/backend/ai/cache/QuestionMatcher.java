package com.thinkai.backend.ai.cache;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Decides if two questions ask for the same thing. Embeddings alone cannot: "Part 7" and "Part 5",
 * or "synonym" and "antonym", are almost the same vector but need different answers.
 * Two questions match when they have the same words in the same order, apart from case, punctuation and filler words.
 */
final class QuestionMatcher {

    // Keep this list short. In an English course small words such as "in", "at" or "would" are often the topic itself.
    private static final Set<String> FILLER = Set.of(
        "please", "what", "explain", "i", "do",
        "là", "gì", "cho", "mình", "tôi", "em", "ạ", "nhé", "hãy", "xin", "giúp", "muốn", "biết", "giải", "thích");

    private QuestionMatcher() {
    }

    static boolean sameQuestion(String first, String second) {
        List<String> words = contentWords(first);
        return !words.isEmpty() && words.equals(contentWords(second));
    }

    private static List<String> contentWords(String text) {
        String clean = Normalizer.normalize(text, Normalizer.Form.NFC).toLowerCase(Locale.ROOT);
        return Arrays.stream(clean.split("[^\\p{L}\\p{N}]+"))
            .filter(word -> !word.isEmpty() && !FILLER.contains(word))
            .toList();
    }
}
