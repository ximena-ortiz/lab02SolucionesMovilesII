package a2;

import Y1.C0211p;
import b2.C0347c;
import java.io.IOException;
/* renamed from: a2.F  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC0244F implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2750a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2751b;

    public /* synthetic */ AbstractRunnableC0244F(Object obj, int i3) {
        this.f2750a = i3;
        this.f2751b = obj;
    }

    public abstract void a();

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2750a) {
            case 0:
                C0211p c0211p = (C0211p) this.f2751b;
                C0211p a3 = c0211p.a();
                try {
                    b();
                    return;
                } finally {
                    c0211p.c(a3);
                }
            default:
                C0347c c0347c = (C0347c) this.f2751b;
                try {
                    if (c0347c.f3463k != null) {
                        a();
                        return;
                    }
                    throw new IOException("Unable to perform write due to unavailable sink.");
                } catch (Exception e3) {
                    c0347c.d.q(e3);
                    return;
                }
        }
    }
}
