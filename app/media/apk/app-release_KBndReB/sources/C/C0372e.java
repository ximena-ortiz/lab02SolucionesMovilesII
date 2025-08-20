package c;

import android.os.Bundle;
import androidx.lifecycle.EnumC0335k;
import java.util.ArrayList;
import java.util.HashMap;
import y.AbstractActivityC0859w;
import y.J;
/* renamed from: c.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0372e implements F.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3605a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3606b;

    public /* synthetic */ C0372e(Object obj, int i3) {
        this.f3605a = i3;
        this.f3606b = obj;
    }

    @Override // F.d
    public final Bundle a() {
        switch (this.f3605a) {
            case 0:
                Bundle bundle = new Bundle();
                h hVar = ((AbstractActivityC0859w) this.f3606b).f3637j;
                hVar.getClass();
                HashMap hashMap = hVar.f3613b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(hashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(hashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(hVar.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) hVar.f3617g.clone());
                return bundle;
            case 1:
                AbstractActivityC0859w abstractActivityC0859w = (AbstractActivityC0859w) this.f3606b;
                do {
                } while (AbstractActivityC0859w.k(abstractActivityC0859w.j()));
                abstractActivityC0859w.f6183s.e(EnumC0335k.ON_STOP);
                return new Bundle();
            default:
                return ((J) this.f3606b).V();
        }
    }
}
