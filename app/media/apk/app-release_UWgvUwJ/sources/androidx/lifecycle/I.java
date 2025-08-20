package androidx.lifecycle;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class I implements F.d {

    /* renamed from: a  reason: collision with root package name */
    public final F.e f3377a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3378b;

    /* renamed from: c  reason: collision with root package name */
    public Bundle f3379c;
    public final j2.g d;

    public I(F.e savedStateRegistry, N n3) {
        kotlin.jvm.internal.i.e(savedStateRegistry, "savedStateRegistry");
        this.f3377a = savedStateRegistry;
        this.d = AbstractC0822g.o(new K.i(n3, 1));
    }

    @Override // F.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3379c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        Iterator it = ((J) this.d.a()).f3380c.entrySet().iterator();
        if (!it.hasNext()) {
            this.f3378b = false;
            return bundle;
        }
        Map.Entry entry = (Map.Entry) it.next();
        String str = (String) entry.getKey();
        entry.getValue().getClass();
        throw new ClassCastException();
    }
}
