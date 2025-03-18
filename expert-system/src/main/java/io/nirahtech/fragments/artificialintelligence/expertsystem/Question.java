package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.util.Objects;

public record Question(String text) {
    public static final Question of(final String value) {
        Objects.requireNonNull(value);
        return new Question(value);
    }
}
