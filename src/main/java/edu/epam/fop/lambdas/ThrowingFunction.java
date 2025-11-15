package edu.epam.fop.lambdas;

import java.util.function.Function;

@FunctionalInterface
public interface ThrowingFunction<A,R, E extends Throwable> {
    R apply(A a) throws E;

    
public static <A, R, E extends Throwable> Function<A, R> quiet(ThrowingFunction<A, R, E> throwingFunction) {
    if (throwingFunction == null) {
        return null;
    }
    return a -> {
        try {
            return throwingFunction.apply(a);
        } catch (Throwable e) {
            throw new RuntimeException(e); 
        }
    };
}

}
