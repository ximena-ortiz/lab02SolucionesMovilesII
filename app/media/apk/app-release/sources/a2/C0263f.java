package a2;

import c1.AbstractC0384b;
import x0.AbstractC0832d;
/* renamed from: a2.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0263f {

    /* renamed from: a  reason: collision with root package name */
    public final long f3127a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3128b;

    public /* synthetic */ C0263f(Object obj, long j3) {
        this.f3128b = obj;
        this.f3127a = j3;
    }

    public void a(Runnable runnable) {
        AbstractC0384b abstractC0384b = (AbstractC0384b) this.f3128b;
        abstractC0384b.f3707f.d();
        if (abstractC0384b.f3710i == this.f3127a) {
            runnable.run();
        } else {
            AbstractC0832d.s(1, abstractC0384b.getClass().getSimpleName(), "stream callback skipped by CloseGuardedRunner.", new Object[0]);
        }
    }
}
