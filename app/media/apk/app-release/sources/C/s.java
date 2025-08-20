package c;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
/* loaded from: classes.dex */
public final class s implements OnBackAnimationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u2.l f3653a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u2.l f3654b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ u2.a f3655c;
    public final /* synthetic */ u2.a d;

    public s(u2.l lVar, u2.l lVar2, u2.a aVar, u2.a aVar2) {
        this.f3653a = lVar;
        this.f3654b = lVar2;
        this.f3655c = aVar;
        this.d = aVar2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.f3655c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        kotlin.jvm.internal.i.e(backEvent, "backEvent");
        this.f3654b.invoke(new C0369b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        kotlin.jvm.internal.i.e(backEvent, "backEvent");
        this.f3653a.invoke(new C0369b(backEvent));
    }
}
