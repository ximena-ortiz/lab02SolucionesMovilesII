package A;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.i;
/* loaded from: classes.dex */
public final class c extends b {
    public c() {
        this(a.f0b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b initialExtras) {
        super(0);
        i.e(initialExtras, "initialExtras");
        ((LinkedHashMap) this.f1a).putAll((LinkedHashMap) initialExtras.f1a);
    }
}
