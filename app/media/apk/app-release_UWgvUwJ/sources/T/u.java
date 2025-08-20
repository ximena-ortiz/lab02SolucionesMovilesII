package t;

import android.view.View;
import android.view.Window;
/* loaded from: classes.dex */
public final class u extends t {
    @Override // a.AbstractC0221a
    public final void C(boolean z3) {
        Window window = this.f5690a;
        if (z3) {
            window.clearFlags(134217728);
            window.addFlags(Integer.MIN_VALUE);
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            return;
        }
        View decorView2 = window.getDecorView();
        decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
    }
}
