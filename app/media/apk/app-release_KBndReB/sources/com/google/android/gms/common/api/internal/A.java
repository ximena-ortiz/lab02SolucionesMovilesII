package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import java.util.Map;
/* loaded from: classes.dex */
public final class A implements com.google.android.gms.common.api.p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f3939a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ B f3940b;

    public A(B b3, BasePendingResult basePendingResult) {
        this.f3940b = b3;
        this.f3939a = basePendingResult;
    }

    @Override // com.google.android.gms.common.api.p
    public final void a(Status status) {
        ((Map) this.f3940b.f3941a).remove(this.f3939a);
    }
}
