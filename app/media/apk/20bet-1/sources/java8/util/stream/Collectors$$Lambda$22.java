package java8.util.stream;

import java8.util.StringJoiner;
import java8.util.function.Function;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$22 implements Function {
    private static final Collectors$$Lambda$22 instance = new Collectors$$Lambda$22();

    private Collectors$$Lambda$22() {
    }

    public static Function lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return ((StringJoiner) obj).toString();
    }
}
