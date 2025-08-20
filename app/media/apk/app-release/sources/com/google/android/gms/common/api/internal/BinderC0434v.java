package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
/* renamed from: com.google.android.gms.common.api.internal.v  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0434v extends AbstractBinderC0423j {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0419f f4048a;

    public BinderC0434v(InterfaceC0419f interfaceC0419f) {
        this.f4048a = interfaceC0419f;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0424k
    public final void onResult(Status status) {
        this.f4048a.setResult(status);
    }
}
