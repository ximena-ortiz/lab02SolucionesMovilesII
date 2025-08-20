package com.google.android.recaptcha.internal;

import B2.C0013f0;
import B2.C0027s;
import B2.C0029u;
import B2.H;
import B2.InterfaceC0005b0;
import B2.InterfaceC0011e0;
import B2.InterfaceC0024o;
import B2.InterfaceC0026q;
import B2.O;
import B2.l0;
import B2.o0;
import B2.p0;
import B2.q0;
import B2.r;
import B2.r0;
import J2.a;
import j1.c;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.q;
import l2.InterfaceC0625d;
import l2.InterfaceC0628g;
import l2.InterfaceC0629h;
import l2.InterfaceC0630i;
import m2.EnumC0635a;
import p0.AbstractC0708h;
import u2.l;
import u2.p;
import z2.b;
/* loaded from: classes.dex */
public final class zzbw implements H {
    private final /* synthetic */ r zza;

    public zzbw(r rVar) {
        this.zza = rVar;
    }

    @Override // B2.InterfaceC0011e0
    public final InterfaceC0024o attachChild(InterfaceC0026q interfaceC0026q) {
        return this.zza.attachChild(interfaceC0026q);
    }

    @Override // B2.H
    public final Object await(InterfaceC0625d interfaceC0625d) {
        Object i3 = ((C0027s) this.zza).i(interfaceC0625d);
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        return i3;
    }

    @Override // B2.InterfaceC0011e0
    public final void cancel(CancellationException cancellationException) {
        this.zza.cancel(cancellationException);
    }

    @Override // l2.InterfaceC0630i
    public final Object fold(Object obj, p operation) {
        r0 r0Var = (r0) this.zza;
        r0Var.getClass();
        i.e(operation, "operation");
        return operation.invoke(obj, r0Var);
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0628g get(InterfaceC0629h interfaceC0629h) {
        r0 r0Var = (r0) this.zza;
        r0Var.getClass();
        return AbstractC0708h.s(r0Var, interfaceC0629h);
    }

    @Override // B2.InterfaceC0011e0
    public final CancellationException getCancellationException() {
        return this.zza.getCancellationException();
    }

    @Override // B2.InterfaceC0011e0
    public final b getChildren() {
        return this.zza.getChildren();
    }

    @Override // B2.H
    public final Object getCompleted() {
        return ((C0027s) this.zza).r();
    }

    @Override // B2.H
    public final Throwable getCompletionExceptionOrNull() {
        return ((r0) this.zza).getCompletionExceptionOrNull();
    }

    @Override // l2.InterfaceC0628g
    public final InterfaceC0629h getKey() {
        return this.zza.getKey();
    }

    public final J2.b getOnAwait() {
        C0027s c0027s = (C0027s) this.zza;
        c0027s.getClass();
        q.a(3, o0.f161a);
        q.a(3, p0.f163a);
        return new c(c0027s, 3);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [J2.a, java.lang.Object] */
    public final a getOnJoin() {
        ((r0) this.zza).getClass();
        q.a(3, q0.f164a);
        return new Object();
    }

    public final InterfaceC0011e0 getParent() {
        r0 r0Var = (r0) this.zza;
        r0Var.getClass();
        InterfaceC0024o interfaceC0024o = (InterfaceC0024o) r0.f166b.get(r0Var);
        if (interfaceC0024o != null) {
            return interfaceC0024o.getParent();
        }
        return null;
    }

    @Override // B2.InterfaceC0011e0
    public final O invokeOnCompletion(l lVar) {
        return this.zza.invokeOnCompletion(lVar);
    }

    @Override // B2.InterfaceC0011e0
    public final boolean isActive() {
        return this.zza.isActive();
    }

    public final boolean isCancelled() {
        Object w3 = ((r0) this.zza).w();
        if (!(w3 instanceof C0029u) && (!(w3 instanceof l0) || !((l0) w3).d())) {
            return false;
        }
        return true;
    }

    public final boolean isCompleted() {
        return !(((r0) this.zza).w() instanceof InterfaceC0005b0);
    }

    @Override // B2.InterfaceC0011e0
    public final Object join(InterfaceC0625d interfaceC0625d) {
        return this.zza.join(interfaceC0625d);
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0630i minusKey(InterfaceC0629h interfaceC0629h) {
        return this.zza.minusKey(interfaceC0629h);
    }

    public final InterfaceC0011e0 plus(InterfaceC0011e0 interfaceC0011e0) {
        this.zza.getClass();
        return interfaceC0011e0;
    }

    @Override // B2.InterfaceC0011e0
    public final boolean start() {
        return this.zza.start();
    }

    public final /* synthetic */ boolean cancel(Throwable th) {
        CancellationException c0013f0;
        r0 r0Var = (r0) this.zza;
        r0Var.getClass();
        if (th != null) {
            c0013f0 = r0.L(r0Var, th);
        } else {
            c0013f0 = new C0013f0(r0Var.m(), null, r0Var);
        }
        r0Var.k(c0013f0);
        return true;
    }

    @Override // B2.InterfaceC0011e0
    public final O invokeOnCompletion(boolean z3, boolean z4, l lVar) {
        return this.zza.invokeOnCompletion(z3, z4, lVar);
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0630i plus(InterfaceC0630i interfaceC0630i) {
        return this.zza.plus(interfaceC0630i);
    }

    public final /* synthetic */ void cancel() {
        ((r0) this.zza).cancel(null);
    }
}
