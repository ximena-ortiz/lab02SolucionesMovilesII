package k2;

import java.util.Collection;
/* renamed from: k2.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0606i extends AbstractC0605h {
    public static int S(Iterable iterable) {
        kotlin.jvm.internal.i.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
