package com.google.android.gms.common.api;

import e0.C0539c;
/* loaded from: classes.dex */
public final class w extends UnsupportedOperationException {

    /* renamed from: a  reason: collision with root package name */
    public final C0539c f4057a;

    public w(C0539c c0539c) {
        this.f4057a = c0539c;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f4057a));
    }
}
