package W0;

import T0.InterfaceC0119q;
import java.util.concurrent.Executor;
/* renamed from: W0.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0129b implements InterfaceC0119q {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f1839a;

    /* renamed from: b  reason: collision with root package name */
    public final InterfaceC0119q f1840b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f1841c = false;

    public C0129b(Executor executor, InterfaceC0119q interfaceC0119q) {
        this.f1839a = executor;
        this.f1840b = interfaceC0119q;
    }

    @Override // T0.InterfaceC0119q
    public final void a(Object obj, T0.H h3) {
        this.f1839a.execute(new C1.B(this, obj, h3, 9));
    }
}
