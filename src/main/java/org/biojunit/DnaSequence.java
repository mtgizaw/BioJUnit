package org.biojunit;

import java.util.Locale;

public final class DnaSequence {
    private final String bases;

    public DnaSequence(String bases) {
        if (bases == null || bases.isBlank()) {
            throw new IllegalArgumentException("DNA sequence must not be blank.");
        }

        String normalized = bases.toUpperCase(Locale.ROOT);
        if (!normalized.matches("[ACGT]+")) {
            throw new IllegalArgumentException("DNA sequence may only contain A, C, G, and T.");
        }

        this.bases = normalized;
    }

    public String bases() {
        return bases;
    }

    public int length() {
        return bases.length();
    }

    public double gcContent() {
        long gcBases = bases.chars()
                .filter(base -> base == 'G' || base == 'C')
                .count();

        return (double) gcBases / bases.length();
    }

    public DnaSequence reverseComplement() {
        StringBuilder complement = new StringBuilder(bases.length());

        for (int index = bases.length() - 1; index >= 0; index--) {
            complement.append(complementOf(bases.charAt(index)));
        }

        return new DnaSequence(complement.toString());
    }

    private static char complementOf(char base) {
        return switch (base) {
            case 'A' -> 'T';
            case 'C' -> 'G';
            case 'G' -> 'C';
            case 'T' -> 'A';
            default -> throw new IllegalArgumentException("Unsupported DNA base: " + base);
        };
    }
}

