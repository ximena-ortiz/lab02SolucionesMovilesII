package com.google.android.recaptcha.internal;

import B2.C;
import j2.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzbh extends h implements p {
    public zzbh(InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        return new zzbh(interfaceC0625d);
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbh) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        AbstractC0832d.B(obj);
        Thread.currentThread().setPriority(8);
        return i.f5311a;
    }
}
