package com.dovaogedot.kmdb.utils;

import java.util.function.Consumer;
import java.util.function.Function;

public class Pipe {
    public static <T, U> U pipe(T t, Function<T, U> f) {
        return f.apply(t);
    }

    public static <T> T peak(T t, Consumer<T> f) {
        f.accept(t);
        return t;
    }
}
