package q1;

import java.util.LinkedHashSet;
import w1.C0827b;
/* renamed from: q1.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0726d extends A.b {

    /* renamed from: b  reason: collision with root package name */
    public C0725c f5602b;

    public final void e() {
        C0725c c0725c = this.f5602b;
        C0724b c0724b = c0725c.f5599b;
        synchronized (c0724b.d) {
            c0724b.f5598c.clear();
            C0827b c0827b = c0724b.d;
            c0827b.d = null;
            LinkedHashSet linkedHashSet = c0827b.f5938c;
            if (linkedHashSet != null) {
                linkedHashSet.clear();
            }
        }
        c0725c.f5600c.evictAll();
    }
}
