package t;

import a.AbstractC0221a;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
/* loaded from: classes.dex */
public final class v extends AbstractC0221a {

    /* renamed from: a  reason: collision with root package name */
    public final WindowInsetsController f5691a;

    /* renamed from: b  reason: collision with root package name */
    public final Window f5692b;

    public v(Window window) {
        WindowInsetsController insetsController;
        insetsController = window.getInsetsController();
        this.f5691a = insetsController;
        this.f5692b = window;
    }

    @Override // a.AbstractC0221a
    public final void C(boolean z3) {
        Window window = this.f5692b;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f5691a.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f5691a.setSystemBarsAppearance(0, 16);
    }

    @Override // a.AbstractC0221a
    public final void D(boolean z3) {
        Window window = this.f5692b;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f5691a.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f5691a.setSystemBarsAppearance(0, 8);
    }
}
