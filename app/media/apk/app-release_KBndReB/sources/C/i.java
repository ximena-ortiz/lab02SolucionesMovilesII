package c;

import android.view.View;
import android.view.Window;
import androidx.lifecycle.EnumC0335k;
import androidx.lifecycle.M;
import y.AbstractActivityC0859w;
/* loaded from: classes.dex */
public final class i implements androidx.lifecycle.p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3619a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0859w f3620b;

    public /* synthetic */ i(AbstractActivityC0859w abstractActivityC0859w, int i3) {
        this.f3619a = i3;
        this.f3620b = abstractActivityC0859w;
    }

    @Override // androidx.lifecycle.p
    public final void l(androidx.lifecycle.r rVar, EnumC0335k enumC0335k) {
        View view;
        switch (this.f3619a) {
            case 0:
                if (enumC0335k == EnumC0335k.ON_STOP) {
                    Window window = this.f3620b.getWindow();
                    if (window != null) {
                        view = window.peekDecorView();
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        view.cancelPendingInputEvents();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (enumC0335k == EnumC0335k.ON_DESTROY) {
                    this.f3620b.f3630b.f2746a = null;
                    if (!this.f3620b.isChangingConfigurations()) {
                        this.f3620b.g().a();
                    }
                    m mVar = this.f3620b.f3635h;
                    AbstractActivityC0859w abstractActivityC0859w = mVar.d;
                    abstractActivityC0859w.getWindow().getDecorView().removeCallbacks(mVar);
                    abstractActivityC0859w.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(mVar);
                    return;
                }
                return;
            default:
                AbstractActivityC0859w abstractActivityC0859w2 = this.f3620b;
                if (abstractActivityC0859w2.f3633f == null) {
                    l lVar = (l) abstractActivityC0859w2.getLastNonConfigurationInstance();
                    if (lVar != null) {
                        abstractActivityC0859w2.f3633f = lVar.f3626a;
                    }
                    if (abstractActivityC0859w2.f3633f == null) {
                        abstractActivityC0859w2.f3633f = new M();
                    }
                }
                abstractActivityC0859w2.d.b(this);
                return;
        }
    }
}
