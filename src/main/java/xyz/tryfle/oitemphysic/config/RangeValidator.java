package xyz.tryfle.oitemphysic.config;

import java.util.function.Predicate;

public class RangeValidator<T extends Number & Comparable<T>> implements Predicate<T> {
    private final T min;
    private final T max;
    private final T step;

    public RangeValidator(T min, T max, T step) {
        this.min = min;
        this.max = max;
        this.step = step;
    }

    public T getMin() {
        return min;
    }

    public T getMax() {
        return max;
    }

    public T getStep() {
        return step;
    }

    @Override
    public boolean test(T value) {
        return value.compareTo(min) >= 0 && value.compareTo(max) <= 0;
    }
}
