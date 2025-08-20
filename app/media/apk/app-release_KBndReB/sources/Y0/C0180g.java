package Y0;

import java.util.HashMap;
import java.util.Map;
/* renamed from: Y0.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0180g {

    /* renamed from: a  reason: collision with root package name */
    public final int f2336a;

    /* renamed from: b  reason: collision with root package name */
    public final Q0.c f2337b;

    public C0180g(int i3, Q0.c cVar) {
        this.f2336a = i3;
        this.f2337b = cVar;
    }

    public static C0180g a(int i3, HashMap hashMap) {
        Q0.c cVar = Z0.g.f2645a;
        for (Map.Entry entry : hashMap.entrySet()) {
            cVar = cVar.l((Z0.h) entry.getKey(), ((z) entry.getValue()).f2397a);
        }
        return new C0180g(i3, cVar);
    }
}
