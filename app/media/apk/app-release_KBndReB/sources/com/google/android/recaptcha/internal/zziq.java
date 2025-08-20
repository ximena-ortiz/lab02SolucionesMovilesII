package com.google.android.recaptcha.internal;

import B2.C;
import android.webkit.WebView;
import j2.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import n2.h;
import u2.p;
import x0.AbstractC0832d;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zziq extends h implements p {
    int zza;
    final /* synthetic */ zzja zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziq(zzja zzjaVar, String str, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.zzb = zzjaVar;
        this.zzc = str;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        return new zziq(this.zzb, this.zzc, interfaceC0625d);
    }

    @Override // u2.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziq) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        int i3 = this.zza;
        AbstractC0832d.B(obj);
        if (i3 == 0) {
            zzja zzjaVar = this.zzb;
            this.zza = 1;
            obj = zzjaVar.zzw(this);
            if (obj == enumC0635a) {
                return enumC0635a;
            }
        }
        String str = this.zzc;
        ((WebView) obj).evaluateJavascript("recaptcha.m.Main.execute(\"" + str + "\")", null);
        return i.f5311a;
    }
}
