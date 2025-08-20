package com.google.android.gms.common.api.internal;
/* renamed from: com.google.android.gms.common.api.internal.n  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0427n {

    /* renamed from: a  reason: collision with root package name */
    public final Object f4039a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4040b;

    public C0427n(Object obj, String str) {
        this.f4039a = obj;
        this.f4040b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0427n)) {
            return false;
        }
        C0427n c0427n = (C0427n) obj;
        if (this.f4039a == c0427n.f4039a && this.f4040b.equals(c0427n.f4040b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4040b.hashCode() + (System.identityHashCode(this.f4039a) * 31);
    }
}
