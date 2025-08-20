package C1;

import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.api.internal.U;
import e0.C0539c;
/* loaded from: classes.dex */
public final class E {

    /* renamed from: a  reason: collision with root package name */
    public boolean f245a;

    /* renamed from: b  reason: collision with root package name */
    public int f246b;

    /* renamed from: c  reason: collision with root package name */
    public Object f247c;
    public Object d;

    public U a() {
        boolean z3;
        if (((InterfaceC0433u) this.f247c) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        com.google.android.gms.common.internal.F.a("execute parameter required", z3);
        return new U(this, (C0539c[]) this.d, this.f245a, this.f246b);
    }
}
