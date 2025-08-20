package C1;

import android.window.OnBackInvokedCallback;
/* renamed from: C1.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0040c implements OnBackInvokedCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f264a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f265b;

    public /* synthetic */ C0040c(Object obj, int i3) {
        this.f264a = i3;
        this.f265b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f264a) {
            case 0:
                ((AbstractActivityC0042e) this.f265b).onBackPressed();
                return;
            default:
                u2.a onBackInvoked = (u2.a) this.f265b;
                kotlin.jvm.internal.i.e(onBackInvoked, "$onBackInvoked");
                onBackInvoked.invoke();
                return;
        }
    }
}
