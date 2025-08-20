package L1;

import M1.s;
import e0.C0545i;
import java.util.HashMap;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f870a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f871b;

    /* renamed from: c  reason: collision with root package name */
    public final A1.b f872c;
    public i d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f873e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f874f;

    public j(E1.b bVar, boolean z3) {
        A1.b bVar2 = new A1.b((Object) bVar, (Object) "flutter/restoration", (Object) s.f1059b);
        this.f873e = false;
        this.f874f = false;
        C0545i c0545i = new C0545i(this, 7);
        this.f872c = bVar2;
        this.f870a = z3;
        bVar2.j0(c0545i);
    }

    public static HashMap a(byte[] bArr) {
        HashMap hashMap = new HashMap();
        hashMap.put("enabled", Boolean.TRUE);
        hashMap.put("data", bArr);
        return hashMap;
    }
}
