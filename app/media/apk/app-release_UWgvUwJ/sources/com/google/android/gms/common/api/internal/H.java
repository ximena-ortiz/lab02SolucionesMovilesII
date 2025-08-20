package com.google.android.gms.common.api.internal;

import W1.C0173z;
import e0.C0539c;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class H {

    /* renamed from: a  reason: collision with root package name */
    public final C0415b f3965a;

    /* renamed from: b  reason: collision with root package name */
    public final C0539c f3966b;

    public /* synthetic */ H(C0415b c0415b, C0539c c0539c) {
        this.f3965a = c0415b;
        this.f3966b = c0539c;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof H)) {
            H h3 = (H) obj;
            if (com.google.android.gms.common.internal.F.k(this.f3965a, h3.f3965a) && com.google.android.gms.common.internal.F.k(this.f3966b, h3.f3966b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3965a, this.f3966b});
    }

    public final String toString() {
        C0173z c0173z = new C0173z(this);
        c0173z.g(this.f3965a, "key");
        c0173z.g(this.f3966b, "feature");
        return c0173z.toString();
    }
}
