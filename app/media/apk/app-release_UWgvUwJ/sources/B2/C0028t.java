package B2;

import java.util.concurrent.CancellationException;
/* renamed from: B2.t  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0028t {

    /* renamed from: a  reason: collision with root package name */
    public final Object f167a;

    /* renamed from: b  reason: collision with root package name */
    public final AbstractC0019j f168b;

    /* renamed from: c  reason: collision with root package name */
    public final u2.l f169c;
    public final Object d;

    /* renamed from: e  reason: collision with root package name */
    public final Throwable f170e;

    public C0028t(Object obj, AbstractC0019j abstractC0019j, u2.l lVar, Object obj2, Throwable th) {
        this.f167a = obj;
        this.f168b = abstractC0019j;
        this.f169c = lVar;
        this.d = obj2;
        this.f170e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static C0028t a(C0028t c0028t, AbstractC0019j abstractC0019j, CancellationException cancellationException, int i3) {
        Object obj = c0028t.f167a;
        if ((i3 & 2) != 0) {
            abstractC0019j = c0028t.f168b;
        }
        AbstractC0019j abstractC0019j2 = abstractC0019j;
        u2.l lVar = c0028t.f169c;
        Object obj2 = c0028t.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i3 & 16) != 0) {
            cancellationException2 = c0028t.f170e;
        }
        c0028t.getClass();
        return new C0028t(obj, abstractC0019j2, lVar, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0028t)) {
            return false;
        }
        C0028t c0028t = (C0028t) obj;
        if (kotlin.jvm.internal.i.a(this.f167a, c0028t.f167a) && kotlin.jvm.internal.i.a(this.f168b, c0028t.f168b) && kotlin.jvm.internal.i.a(this.f169c, c0028t.f169c) && kotlin.jvm.internal.i.a(this.d, c0028t.d) && kotlin.jvm.internal.i.a(this.f170e, c0028t.f170e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i3 = 0;
        Object obj = this.f167a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i4 = hashCode * 31;
        AbstractC0019j abstractC0019j = this.f168b;
        if (abstractC0019j == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = abstractC0019j.hashCode();
        }
        int i5 = (i4 + hashCode2) * 31;
        u2.l lVar = this.f169c;
        if (lVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = lVar.hashCode();
        }
        int i6 = (i5 + hashCode3) * 31;
        Object obj2 = this.d;
        if (obj2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = obj2.hashCode();
        }
        int i7 = (i6 + hashCode4) * 31;
        Throwable th = this.f170e;
        if (th != null) {
            i3 = th.hashCode();
        }
        return i7 + i3;
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f167a + ", cancelHandler=" + this.f168b + ", onCancellation=" + this.f169c + ", idempotentResume=" + this.d + ", cancelCause=" + this.f170e + ')';
    }

    public /* synthetic */ C0028t(Object obj, AbstractC0019j abstractC0019j, u2.l lVar, CancellationException cancellationException, int i3) {
        this(obj, (i3 & 2) != 0 ? null : abstractC0019j, (i3 & 4) != 0 ? null : lVar, (Object) null, (i3 & 16) != 0 ? null : cancellationException);
    }
}
