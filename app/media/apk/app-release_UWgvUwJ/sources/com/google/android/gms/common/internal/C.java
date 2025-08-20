package com.google.android.gms.common.internal;

import android.os.Bundle;
import e0.C0537a;
import java.util.ArrayList;
/* loaded from: classes.dex */
public abstract class C {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f4068a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4069b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AbstractC0444f f4070c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final Bundle f4071e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ AbstractC0444f f4072f;

    public C(AbstractC0444f abstractC0444f, int i3, Bundle bundle) {
        this.f4072f = abstractC0444f;
        Boolean bool = Boolean.TRUE;
        this.f4070c = abstractC0444f;
        this.f4068a = bool;
        this.f4069b = false;
        this.d = i3;
        this.f4071e = bundle;
    }

    public abstract void a(C0537a c0537a);

    public abstract boolean b();

    public final void c() {
        synchronized (this) {
            this.f4068a = null;
        }
    }

    public final void d() {
        ArrayList arrayList;
        ArrayList arrayList2;
        c();
        arrayList = this.f4070c.zzt;
        synchronized (arrayList) {
            arrayList2 = this.f4070c.zzt;
            arrayList2.remove(this);
        }
    }
}
