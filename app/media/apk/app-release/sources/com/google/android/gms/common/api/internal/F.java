package com.google.android.gms.common.api.internal;

import com.google.android.gms.internal.base.zau;
/* loaded from: classes.dex */
public final class F implements InterfaceC0416c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0422i f3952a;

    public F(C0422i c0422i) {
        this.f3952a = c0422i;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0416c
    public final void a(boolean z3) {
        zau zauVar = this.f3952a.f4036n;
        zauVar.sendMessage(zauVar.obtainMessage(1, Boolean.valueOf(z3)));
    }
}
