package K;

import W0.z;
import u2.l;
/* loaded from: classes.dex */
public final class h extends g {

    /* renamed from: a  reason: collision with root package name */
    public final Object f794a;

    /* renamed from: b  reason: collision with root package name */
    public final int f795b;

    /* renamed from: c  reason: collision with root package name */
    public final a f796c;

    public h(Object value, int i3, a aVar) {
        kotlin.jvm.internal.i.e(value, "value");
        z.m(i3, "verificationMode");
        this.f794a = value;
        this.f795b = i3;
        this.f796c = aVar;
    }

    @Override // K.g
    public final Object a() {
        return this.f794a;
    }

    @Override // K.g
    public final g d(String str, l lVar) {
        Object obj = this.f794a;
        if (((Boolean) lVar.invoke(obj)).booleanValue()) {
            return this;
        }
        return new f(obj, str, this.f796c, this.f795b);
    }
}
