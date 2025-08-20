package F;

import W0.z;
import android.os.Bundle;
import androidx.lifecycle.EnumC0335k;
import androidx.lifecycle.I;
import androidx.lifecycle.InterfaceC0331g;
import androidx.lifecycle.J;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.i;
import y.AbstractComponentCallbacksC0856t;
import y.V;
/* loaded from: classes.dex */
public final class a implements p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f550a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f551b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f550a = i3;
        this.f551b = obj;
    }

    @Override // androidx.lifecycle.p
    public final void l(r rVar, EnumC0335k enumC0335k) {
        switch (this.f550a) {
            case 0:
                if (enumC0335k == EnumC0335k.ON_CREATE) {
                    rVar.i().b(this);
                    Bundle d = ((g) this.f551b).c().d("androidx.savedstate.Restarter");
                    if (d != null) {
                        ArrayList<String> stringArrayList = d.getStringArrayList("classes_to_restore");
                        if (stringArrayList != null) {
                            Iterator<String> it = stringArrayList.iterator();
                            if (!it.hasNext()) {
                                return;
                            }
                            String next = it.next();
                            try {
                                Class<? extends U> asSubclass = Class.forName(next, false, a.class.getClassLoader()).asSubclass(c.class);
                                i.d(asSubclass, "{\n                Class.…class.java)\n            }");
                                try {
                                    Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                    declaredConstructor.setAccessible(true);
                                    try {
                                        i.d(declaredConstructor.newInstance(null), "{\n                constr…wInstance()\n            }");
                                        throw new ClassCastException();
                                    } catch (Exception e3) {
                                        throw new RuntimeException(V.e("Failed to instantiate ", next), e3);
                                    }
                                } catch (NoSuchMethodException e4) {
                                    throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e4);
                                }
                            } catch (ClassNotFoundException e5) {
                                throw new RuntimeException(z.l("Class ", next, " wasn't found"), e5);
                            }
                        }
                        throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    }
                    return;
                }
                throw new AssertionError("Next event must be ON_CREATE");
            case 1:
                new HashMap();
                InterfaceC0331g[] interfaceC0331gArr = (InterfaceC0331g[]) this.f551b;
                if (interfaceC0331gArr.length <= 0) {
                    if (interfaceC0331gArr.length <= 0) {
                        return;
                    }
                    InterfaceC0331g interfaceC0331g = interfaceC0331gArr[0];
                    throw null;
                }
                InterfaceC0331g interfaceC0331g2 = interfaceC0331gArr[0];
                throw null;
            case 2:
                if (enumC0335k == EnumC0335k.ON_CREATE) {
                    rVar.i().b(this);
                    I i3 = (I) this.f551b;
                    if (!i3.f3378b) {
                        Bundle d3 = i3.f3377a.d("androidx.lifecycle.internal.SavedStateHandlesProvider");
                        Bundle bundle = new Bundle();
                        Bundle bundle2 = i3.f3379c;
                        if (bundle2 != null) {
                            bundle.putAll(bundle2);
                        }
                        if (d3 != null) {
                            bundle.putAll(d3);
                        }
                        i3.f3379c = bundle;
                        i3.f3378b = true;
                        J j3 = (J) i3.d.a();
                        return;
                    }
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0335k).toString());
            default:
                if (enumC0335k == EnumC0335k.ON_STOP) {
                    ((AbstractComponentCallbacksC0856t) this.f551b).getClass();
                    return;
                }
                return;
        }
    }
}
