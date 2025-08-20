package Q;

import A1.b;
import N.k;
import Q.f;
import Q.h;
import Q.j;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.Log;
import androidx.window.layout.adapter.sidecar.DistinctElementSidecarCallback;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import e0.C0545i;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import k2.o;
import kotlin.jvm.internal.i;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final SidecarInterface f1295a;

    /* renamed from: b  reason: collision with root package name */
    public final f f1296b;

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashMap f1297c;
    public final LinkedHashMap d;

    /* renamed from: e  reason: collision with root package name */
    public A1.b f1298e;

    public j(Context context) {
        kotlin.jvm.internal.i.e(context, "context");
        SidecarInterface b3 = h.b(context);
        f fVar = new f();
        this.f1295a = b3;
        this.f1296b = fVar;
        this.f1297c = new LinkedHashMap();
        this.d = new LinkedHashMap();
    }

    public final SidecarInterface d() {
        return this.f1295a;
    }

    public final N.k e(Activity activity) {
        SidecarWindowLayoutInfo sidecarWindowLayoutInfo;
        SidecarDeviceState sidecarDeviceState;
        IBinder a3 = h.a(activity);
        if (a3 == null) {
            return new N.k(o.f5324a);
        }
        SidecarInterface sidecarInterface = this.f1295a;
        if (sidecarInterface != null) {
            sidecarWindowLayoutInfo = sidecarInterface.getWindowLayoutInfo(a3);
        } else {
            sidecarWindowLayoutInfo = null;
        }
        SidecarInterface sidecarInterface2 = this.f1295a;
        if (sidecarInterface2 == null || (sidecarDeviceState = sidecarInterface2.getDeviceState()) == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return this.f1296b.e(sidecarWindowLayoutInfo, sidecarDeviceState);
    }

    public final void f(Activity activity) {
        boolean z3;
        SidecarInterface sidecarInterface;
        IBinder a3 = h.a(activity);
        if (a3 == null) {
            return;
        }
        SidecarInterface sidecarInterface2 = this.f1295a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerRemoved(a3);
        }
        LinkedHashMap linkedHashMap = this.d;
        s.a aVar = (s.a) linkedHashMap.get(activity);
        if (aVar != null) {
            if (activity instanceof m.i) {
                ((m.i) activity).e(aVar);
            }
            linkedHashMap.remove(activity);
        }
        A1.b bVar = this.f1298e;
        if (bVar != null) {
            bVar.H(activity);
        }
        LinkedHashMap linkedHashMap2 = this.f1297c;
        if (linkedHashMap2.size() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        linkedHashMap2.remove(a3);
        if (z3 && (sidecarInterface = this.f1295a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(true);
        }
    }

    public final void g(IBinder iBinder, final Activity activity) {
        SidecarInterface sidecarInterface;
        LinkedHashMap linkedHashMap = this.f1297c;
        linkedHashMap.put(iBinder, activity);
        SidecarInterface sidecarInterface2 = this.f1295a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(iBinder);
        }
        if (linkedHashMap.size() == 1 && (sidecarInterface = this.f1295a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        A1.b bVar = this.f1298e;
        if (bVar != null) {
            bVar.d0(activity, e(activity));
        }
        LinkedHashMap linkedHashMap2 = this.d;
        if (linkedHashMap2.get(activity) == null && (activity instanceof m.i)) {
            s.a aVar = new s.a() { // from class: Q.g
                @Override // s.a
                public final void accept(Object obj) {
                    Configuration configuration = (Configuration) obj;
                    j this$0 = j.this;
                    kotlin.jvm.internal.i.e(this$0, "this$0");
                    Activity activity2 = activity;
                    kotlin.jvm.internal.i.e(activity2, "$activity");
                    A1.b bVar2 = this$0.f1298e;
                    if (bVar2 != null) {
                        bVar2.d0(activity2, this$0.e(activity2));
                    }
                }
            };
            linkedHashMap2.put(activity, aVar);
            ((m.i) activity).d(aVar);
        }
    }

    public final void h(C0545i c0545i) {
        this.f1298e = new A1.b(c0545i);
        SidecarInterface sidecarInterface = this.f1295a;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctElementSidecarCallback(this.f1296b, new SidecarInterface.SidecarCallback() { // from class: androidx.window.layout.adapter.sidecar.SidecarCompat$TranslatingCallback
                public void onDeviceStateChanged(SidecarDeviceState newDeviceState) {
                    LinkedHashMap linkedHashMap;
                    b bVar;
                    f fVar;
                    SidecarInterface d;
                    i.e(newDeviceState, "newDeviceState");
                    linkedHashMap = j.this.f1297c;
                    j jVar = j.this;
                    for (Activity activity : linkedHashMap.values()) {
                        IBinder a3 = h.a(activity);
                        SidecarWindowLayoutInfo sidecarWindowLayoutInfo = null;
                        if (a3 != null && (d = jVar.d()) != null) {
                            sidecarWindowLayoutInfo = d.getWindowLayoutInfo(a3);
                        }
                        bVar = jVar.f1298e;
                        if (bVar != null) {
                            fVar = jVar.f1296b;
                            bVar.d0(activity, fVar.e(sidecarWindowLayoutInfo, newDeviceState));
                        }
                    }
                }

                public void onWindowLayoutChanged(IBinder windowToken, SidecarWindowLayoutInfo newLayout) {
                    LinkedHashMap linkedHashMap;
                    f fVar;
                    SidecarDeviceState sidecarDeviceState;
                    b bVar;
                    i.e(windowToken, "windowToken");
                    i.e(newLayout, "newLayout");
                    linkedHashMap = j.this.f1297c;
                    Activity activity = (Activity) linkedHashMap.get(windowToken);
                    if (activity != null) {
                        fVar = j.this.f1296b;
                        SidecarInterface d = j.this.d();
                        if (d == null || (sidecarDeviceState = d.getDeviceState()) == null) {
                            sidecarDeviceState = new SidecarDeviceState();
                        }
                        k e3 = fVar.e(newLayout, sidecarDeviceState);
                        bVar = j.this.f1298e;
                        if (bVar != null) {
                            bVar.d0(activity, e3);
                            return;
                        }
                        return;
                    }
                    Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
                }
            }));
        }
    }

    public final boolean i() {
        Method method;
        Class<?> cls;
        Method method2;
        Class<?> cls2;
        Method method3;
        Class<?> cls3;
        Method method4;
        Class<?> cls4;
        Class<?> cls5;
        Class<?> cls6;
        Class<?> cls7;
        Class<?> cls8;
        try {
            SidecarInterface sidecarInterface = this.f1295a;
            if (sidecarInterface != null && (cls8 = sidecarInterface.getClass()) != null) {
                method = cls8.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class);
            } else {
                method = null;
            }
            if (method != null) {
                cls = method.getReturnType();
            } else {
                cls = null;
            }
            Class cls9 = Void.TYPE;
            if (kotlin.jvm.internal.i.a(cls, cls9)) {
                SidecarInterface sidecarInterface2 = this.f1295a;
                if (sidecarInterface2 != null) {
                    sidecarInterface2.getDeviceState();
                }
                SidecarInterface sidecarInterface3 = this.f1295a;
                if (sidecarInterface3 != null) {
                    sidecarInterface3.onDeviceStateListenersChanged(true);
                }
                SidecarInterface sidecarInterface4 = this.f1295a;
                if (sidecarInterface4 != null && (cls7 = sidecarInterface4.getClass()) != null) {
                    method2 = cls7.getMethod("getWindowLayoutInfo", IBinder.class);
                } else {
                    method2 = null;
                }
                if (method2 != null) {
                    cls2 = method2.getReturnType();
                } else {
                    cls2 = null;
                }
                if (kotlin.jvm.internal.i.a(cls2, SidecarWindowLayoutInfo.class)) {
                    SidecarInterface sidecarInterface5 = this.f1295a;
                    if (sidecarInterface5 != null && (cls6 = sidecarInterface5.getClass()) != null) {
                        method3 = cls6.getMethod("onWindowLayoutChangeListenerAdded", IBinder.class);
                    } else {
                        method3 = null;
                    }
                    if (method3 != null) {
                        cls3 = method3.getReturnType();
                    } else {
                        cls3 = null;
                    }
                    if (kotlin.jvm.internal.i.a(cls3, cls9)) {
                        SidecarInterface sidecarInterface6 = this.f1295a;
                        if (sidecarInterface6 != null && (cls5 = sidecarInterface6.getClass()) != null) {
                            method4 = cls5.getMethod("onWindowLayoutChangeListenerRemoved", IBinder.class);
                        } else {
                            method4 = null;
                        }
                        if (method4 != null) {
                            cls4 = method4.getReturnType();
                        } else {
                            cls4 = null;
                        }
                        if (kotlin.jvm.internal.i.a(cls4, cls9)) {
                            SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
                            try {
                                sidecarDeviceState.posture = 3;
                            } catch (NoSuchFieldError unused) {
                                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, 3);
                                Object invoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                                kotlin.jvm.internal.i.c(invoke, "null cannot be cast to non-null type kotlin.Int");
                                if (((Integer) invoke).intValue() != 3) {
                                    throw new Exception("Invalid device posture getter/setter");
                                }
                            }
                            SidecarDisplayFeature sidecarDisplayFeature = new SidecarDisplayFeature();
                            Rect rect = sidecarDisplayFeature.getRect();
                            kotlin.jvm.internal.i.d(rect, "displayFeature.rect");
                            sidecarDisplayFeature.setRect(rect);
                            sidecarDisplayFeature.getType();
                            sidecarDisplayFeature.setType(1);
                            SidecarWindowLayoutInfo sidecarWindowLayoutInfo = new SidecarWindowLayoutInfo();
                            try {
                                List list = sidecarWindowLayoutInfo.displayFeatures;
                            } catch (NoSuchFieldError unused2) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(sidecarDisplayFeature);
                                SidecarWindowLayoutInfo.class.getMethod("setDisplayFeatures", List.class).invoke(sidecarWindowLayoutInfo, arrayList);
                                Object invoke2 = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
                                kotlin.jvm.internal.i.c(invoke2, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                                if (!kotlin.jvm.internal.i.a(arrayList, (List) invoke2)) {
                                    throw new Exception("Invalid display feature getter/setter");
                                }
                            }
                            return true;
                        }
                        throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerRemoved': " + cls4);
                    }
                    throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerAdded': " + cls3);
                }
                throw new NoSuchMethodException("Illegal return type for 'getWindowLayoutInfo': " + cls2);
            }
            throw new NoSuchMethodException("Illegal return type for 'setSidecarCallback': " + cls);
        } catch (Throwable unused3) {
            return false;
        }
    }
}
