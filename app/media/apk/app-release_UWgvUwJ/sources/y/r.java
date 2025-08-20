package y;

import android.view.View;
/* loaded from: classes.dex */
public final class r extends n1.C {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ AbstractComponentCallbacksC0856t f6124g;

    public r(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        this.f6124g = abstractComponentCallbacksC0856t;
    }

    @Override // n1.C
    public final View v(int i3) {
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6124g;
        abstractComponentCallbacksC0856t.getClass();
        throw new IllegalStateException("Fragment " + abstractComponentCallbacksC0856t + " does not have a view");
    }

    @Override // n1.C
    public final boolean w() {
        this.f6124g.getClass();
        return false;
    }
}
