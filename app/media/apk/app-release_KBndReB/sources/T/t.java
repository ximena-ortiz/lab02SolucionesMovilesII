package t;

import a.AbstractC0221a;
import android.view.View;
import android.view.Window;
/* loaded from: classes.dex */
public class t extends AbstractC0221a {

    /* renamed from: a  reason: collision with root package name */
    public final Window f5690a;

    public t(Window window) {
        this.f5690a = window;
    }

    @Override // a.AbstractC0221a
    public final void D(boolean z3) {
        Window window = this.f5690a;
        if (z3) {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            return;
        }
        View decorView2 = window.getDecorView();
        decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
    }
}
