package H1;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.plugin.platform.i;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
public final class a implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f683a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f684b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f685c;

    public a(View.OnFocusChangeListener onFocusChangeListener, b bVar) {
        this.f684b = onFocusChangeListener;
        this.f685c = bVar;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [X1.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X1.c, java.lang.Object] */
    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        switch (this.f683a) {
            case 0:
                b bVar = (b) this.f685c;
                this.f684b.onFocusChange(bVar, AbstractC0644a.N(bVar, new Object()));
                return;
            default:
                ?? obj = new Object();
                i iVar = (i) this.f685c;
                this.f684b.onFocusChange(iVar, AbstractC0644a.N(iVar, obj));
                return;
        }
    }

    public a(i iVar, View.OnFocusChangeListener onFocusChangeListener) {
        this.f685c = iVar;
        this.f684b = onFocusChangeListener;
    }
}
