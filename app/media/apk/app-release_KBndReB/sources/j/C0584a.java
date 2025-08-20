package j;

import java.util.concurrent.CancellationException;
/* renamed from: j.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0584a {

    /* renamed from: c  reason: collision with root package name */
    public static final C0584a f5250c;
    public static final C0584a d;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5251a;

    /* renamed from: b  reason: collision with root package name */
    public final CancellationException f5252b;

    static {
        if (h.d) {
            d = null;
            f5250c = null;
            return;
        }
        d = new C0584a(false, null);
        f5250c = new C0584a(true, null);
    }

    public C0584a(boolean z3, CancellationException cancellationException) {
        this.f5251a = z3;
        this.f5252b = cancellationException;
    }
}
