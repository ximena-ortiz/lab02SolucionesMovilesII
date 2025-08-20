package java8.util.stream;

import java8.util.StringJoiner;
import java8.util.function.BiConsumer;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$20 implements BiConsumer {
    private static final Collectors$$Lambda$20 instance = new Collectors$$Lambda$20();

    private Collectors$$Lambda$20() {
    }

    public static BiConsumer lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        ((StringJoiner) obj).add((CharSequence) obj2);
    }
}
