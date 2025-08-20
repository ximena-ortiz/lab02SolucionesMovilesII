package com.google.android.gms.common.api.internal;

import java.util.Random;
/* loaded from: classes.dex */
public final class e0 extends ThreadLocal {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4013a;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f4013a) {
            case 0:
                return Boolean.FALSE;
            case 1:
                return 0L;
            default:
                return new Random();
        }
    }
}
