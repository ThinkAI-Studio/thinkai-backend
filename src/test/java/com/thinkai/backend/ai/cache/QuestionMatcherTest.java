package com.thinkai.backend.ai.cache;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class QuestionMatcherTest {

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
        "When do I use the present perfect? | when do i use the present perfect",
        "câu tường thuật là gì | Giải thích câu tường thuật giúp mình",
        "Explain reported speech | Please explain reported speech.",
    })
    void acceptsTheSameQuestion(String first, String second) {
        assertTrue(QuestionMatcher.sameQuestion(first, second));
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', value = {
        "How do I finish TOEIC Part 7? | How do I finish TOEIC Part 5?",
        "từ đồng nghĩa với happy | từ trái nghĩa với happy",
        "How do I use in for time? | How do I use at for time?",
        "When do I use will? | When do I use would?",
        "Is 'you are' right? | Is 'are you' right?",
        "What? | Please explain",
    })
    void rejectsADifferentQuestion(String first, String second) {
        assertFalse(QuestionMatcher.sameQuestion(first, second));
    }
}
