package com.google.android.gms.common.api.internal;

import java.util.Arrays;
/* renamed from: com.google.android.gms.common.api.internal.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0415b {

    /* renamed from: a  reason: collision with root package name */
    public final int f4000a;

    /* renamed from: b  reason: collision with root package name */
    public final com.google.android.gms.common.api.i f4001b;

    /* renamed from: c  reason: collision with root package name */
    public final com.google.android.gms.common.api.e f4002c;
    public final String d;

    public C0415b(com.google.android.gms.common.api.i iVar, com.google.android.gms.common.api.e eVar, String str) {
        this.f4001b = iVar;
        this.f4002c = eVar;
        this.d = str;
        this.f4000a = Arrays.hashCode(new Object[]{iVar, eVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0415b)) {
            return false;
        }
        C0415b c0415b = (C0415b) obj;
        if (!com.google.android.gms.common.internal.F.k(this.f4001b, c0415b.f4001b) || !com.google.android.gms.common.internal.F.k(this.f4002c, c0415b.f4002c) || !com.google.android.gms.common.internal.F.k(this.d, c0415b.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f4000a;
    }
}
