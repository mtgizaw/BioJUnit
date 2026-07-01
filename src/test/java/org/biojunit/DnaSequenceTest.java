package org.biojunit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class DnaSequenceTest {
    @Test
    void normalizesBasesToUppercase() {
        DnaSequence sequence = new DnaSequence("atgc");

        assertEquals("ATGC", sequence.bases());
    }

    @Test
    void calculatesSequenceLength() {
        DnaSequence sequence = new DnaSequence("ATGCGT");

        assertEquals(6, sequence.length());
    }

    @Test
    void calculatesGcContentAsFraction() {
        DnaSequence sequence = new DnaSequence("AACCGGTT");

        assertEquals(0.5, sequence.gcContent());
    }

    @Test
    void buildsReverseComplement() {
        DnaSequence sequence = new DnaSequence("ATGCCG");

        assertEquals("CGGCAT", sequence.reverseComplement().bases());
    }

    @Test
    void rejectsInvalidBases() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new DnaSequence("ATXB")
        );

        assertEquals("DNA sequence may only contain A, C, G, and T.", exception.getMessage());
    }
}

