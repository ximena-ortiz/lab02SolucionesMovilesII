package y;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class H implements G {

    /* renamed from: a  reason: collision with root package name */
    public final int f5972a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ J f5973b;

    public H(J j3, int i3) {
        this.f5973b = j3;
        this.f5972a = i3;
    }

    @Override // y.G
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        J j3 = this.f5973b;
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = j3.f6011y;
        int i3 = this.f5972a;
        if (abstractComponentCallbacksC0856t != null && i3 < 0 && abstractComponentCallbacksC0856t.m().Q()) {
            return false;
        }
        return j3.R(arrayList, arrayList2, i3, 1);
    }
}
