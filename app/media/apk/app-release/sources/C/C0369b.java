package c;

import android.window.BackEvent;
/* renamed from: c.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0369b {

    /* renamed from: a  reason: collision with root package name */
    public final float f3601a;

    /* renamed from: b  reason: collision with root package name */
    public final float f3602b;

    /* renamed from: c  reason: collision with root package name */
    public final float f3603c;
    public final int d;

    public C0369b(BackEvent backEvent) {
        kotlin.jvm.internal.i.e(backEvent, "backEvent");
        C0368a c0368a = C0368a.f3600a;
        float d = c0368a.d(backEvent);
        float e3 = c0368a.e(backEvent);
        float b3 = c0368a.b(backEvent);
        int c3 = c0368a.c(backEvent);
        this.f3601a = d;
        this.f3602b = e3;
        this.f3603c = b3;
        this.d = c3;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f3601a + ", touchY=" + this.f3602b + ", progress=" + this.f3603c + ", swipeEdge=" + this.d + '}';
    }
}
