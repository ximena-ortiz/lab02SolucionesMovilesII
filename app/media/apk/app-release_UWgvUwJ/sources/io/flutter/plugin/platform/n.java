package io.flutter.plugin.platform;

import C1.AbstractC0046i;
import C1.C0038a;
import C1.C0047j;
import C1.M;
import W1.C0155g;
import W1.C0157i;
import W1.C0158j;
import W1.C0160l;
import W1.C0169v;
import W1.J;
import W1.j0;
import W1.l0;
import W1.m0;
import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import n0.AbstractC0644a;
import w0.C0821f;
import w0.C0825j;
/* loaded from: classes.dex */
public final class n {

    /* renamed from: w  reason: collision with root package name */
    public static final Class[] f5083w = {SurfaceView.class};

    /* renamed from: a  reason: collision with root package name */
    public final m f5084a;

    /* renamed from: b  reason: collision with root package name */
    public C0038a f5085b;

    /* renamed from: c  reason: collision with root package name */
    public Activity f5086c;
    public C1.u d;

    /* renamed from: e  reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.k f5087e;

    /* renamed from: f  reason: collision with root package name */
    public io.flutter.plugin.editing.j f5088f;

    /* renamed from: g  reason: collision with root package name */
    public B.d f5089g;

    /* renamed from: h  reason: collision with root package name */
    public final a f5090h;

    /* renamed from: i  reason: collision with root package name */
    public final HashMap f5091i;

    /* renamed from: j  reason: collision with root package name */
    public final HashMap f5092j;

    /* renamed from: k  reason: collision with root package name */
    public final SparseArray f5093k;

    /* renamed from: l  reason: collision with root package name */
    public final SparseArray f5094l;

    /* renamed from: m  reason: collision with root package name */
    public final SparseArray f5095m;

    /* renamed from: n  reason: collision with root package name */
    public final SparseArray f5096n;

    /* renamed from: r  reason: collision with root package name */
    public final HashSet f5100r;

    /* renamed from: s  reason: collision with root package name */
    public final HashSet f5101s;

    /* renamed from: t  reason: collision with root package name */
    public final B.d f5102t;

    /* renamed from: o  reason: collision with root package name */
    public int f5097o = 0;

    /* renamed from: p  reason: collision with root package name */
    public boolean f5098p = false;

    /* renamed from: q  reason: collision with root package name */
    public boolean f5099q = true;
    public boolean u = false;

    /* renamed from: v  reason: collision with root package name */
    public final m f5103v = new m(this);

    /* JADX WARN: Type inference failed for: r0v2, types: [io.flutter.plugin.platform.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [io.flutter.plugin.platform.a, java.lang.Object] */
    public n() {
        ?? obj = new Object();
        obj.f5082a = new HashMap();
        this.f5084a = obj;
        this.f5091i = new HashMap();
        this.f5090h = new Object();
        this.f5092j = new HashMap();
        this.f5095m = new SparseArray();
        this.f5100r = new HashSet();
        this.f5101s = new HashSet();
        this.f5096n = new SparseArray();
        this.f5093k = new SparseArray();
        this.f5094l = new SparseArray();
        if (B.d.d == null) {
            B.d.d = new B.d(3);
        }
        this.f5102t = B.d.d;
    }

    public static void a(n nVar, L1.f fVar) {
        nVar.getClass();
        int i3 = fVar.f846g;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalStateException("Trying to create a view with unknown direction value: " + i3 + "(view id: " + fVar.f841a + ")");
        }
    }

    public static void d(int i3) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= i3) {
            return;
        }
        throw new IllegalStateException(AbstractC0046i.d("Trying to use platform views with API ", i4, i3, ", required API level is: "));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [io.flutter.plugin.platform.h, java.lang.Object, c1.q] */
    /* JADX WARN: Type inference failed for: r0v3, types: [io.flutter.plugin.platform.m, io.flutter.plugin.platform.h, java.lang.Object] */
    public static h i(io.flutter.embedding.engine.renderer.k kVar) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            TextureRegistry$SurfaceProducer c3 = kVar.c();
            ?? obj = new Object();
            obj.f5082a = c3;
            return obj;
        } else if (i3 >= 29) {
            return new c(kVar.b());
        } else {
            io.flutter.embedding.engine.renderer.i d = kVar.d();
            ?? obj2 = new Object();
            obj2.f3757a = 0;
            obj2.f3758b = 0;
            obj2.f3759c = false;
            t tVar = new t(obj2);
            obj2.d = d;
            obj2.f3760e = d.f4968b.surfaceTexture();
            d.d = tVar;
            return obj2;
        }
    }

    public final C0157i b(L1.f fVar, boolean z3) {
        Object obj;
        Context context;
        String str = fVar.f842b;
        C0158j c0158j = (C0158j) ((HashMap) this.f5084a.f5082a).get(str);
        if (c0158j != null) {
            ByteBuffer byteBuffer = fVar.f848i;
            if (byteBuffer != null) {
                obj = c0158j.f2082a.b(byteBuffer);
            } else {
                obj = null;
            }
            if (z3) {
                context = new MutableContextWrapper(this.f5086c);
            } else {
                context = this.f5086c;
            }
            Context context2 = context;
            l0 l0Var = (l0) obj;
            Objects.requireNonNull(l0Var);
            C0155g c0155g = new C0155g();
            j0 j0Var = l0Var.f2108b;
            AbstractC0644a.v(j0Var, c0155g);
            J j3 = l0Var.f2107a;
            float floatValue = j3.f1948a.floatValue();
            CameraPosition cameraPosition = new CameraPosition(AbstractC0644a.B(j3.f1949b), j3.d.floatValue(), j3.f1950c.floatValue(), floatValue);
            GoogleMapOptions googleMapOptions = c0155g.f2021a;
            googleMapOptions.d = cameraPosition;
            c0155g.f2028k = l0Var.f2114i;
            c0155g.f2027j = l0Var.d;
            c0155g.f2029l = l0Var.f2110e;
            c0155g.f2030m = l0Var.f2111f;
            c0155g.f2031n = l0Var.f2109c;
            c0155g.f2032o = l0Var.f2112g;
            c0155g.f2033p = l0Var.f2113h;
            c0155g.f2034q = l0Var.f2115j;
            String str2 = j0Var.f2102s;
            if (str2 != null) {
                googleMapOptions.u = str2;
            }
            C0157i c0157i = new C0157i(fVar.f841a, context2, c0158j.f2083b, c0158j.f2084c, googleMapOptions);
            ((C0160l) c0157i.f2073t.f393b).f2106a.a(c0157i);
            C0821f c0821f = c0157i.f2060g;
            c0821f.getClass();
            if (Looper.getMainLooper() == Looper.myLooper()) {
                C0825j c0825j = c0821f.f5915a;
                t.c cVar = c0825j.f5928a;
                if (cVar != null) {
                    cVar.a(c0157i);
                } else {
                    c0825j.f5935i.add(c0157i);
                }
                c0157i.m(c0155g.f2023c);
                c0157i.j(c0155g.d);
                c0157i.f2066m = c0155g.f2024g;
                c0157i.C(c0155g.f2025h);
                c0157i.f2068o = c0155g.f2026i;
                c0157i.f2062i = c0155g.f2022b;
                List list = c0155g.f2028k;
                c0157i.f2048F = list;
                if (c0157i.f2061h != null && list != null) {
                    c0157i.f2074v.a(list);
                }
                List<m0> list2 = c0155g.f2027j;
                c0157i.f2047E = list2;
                if (c0157i.f2061h != null && list2 != null) {
                    C0169v c0169v = c0157i.u;
                    c0169v.getClass();
                    for (m0 m0Var : list2) {
                        c0169v.a(m0Var);
                    }
                }
                List list3 = c0155g.f2029l;
                c0157i.f2049G = list3;
                if (c0157i.f2061h != null && list3 != null) {
                    c0157i.f2075w.b(list3);
                }
                List list4 = c0155g.f2030m;
                c0157i.f2050H = list4;
                if (c0157i.f2061h != null && list4 != null) {
                    c0157i.f2076x.a(list4);
                }
                List list5 = c0155g.f2031n;
                c0157i.f2051I = list5;
                if (c0157i.f2061h != null && list5 != null) {
                    c0157i.f2077y.a(list5);
                }
                List list6 = c0155g.f2032o;
                c0157i.f2052J = list6;
                if (c0157i.f2061h != null && list6 != null) {
                    c0157i.f2078z.c(list6);
                }
                Rect rect = c0155g.f2035r;
                c0157i.c(rect.top, rect.left, rect.bottom, rect.right);
                List list7 = c0155g.f2033p;
                c0157i.f2053K = list7;
                if (c0157i.f2061h != null && list7 != null) {
                    c0157i.f2043A.E(list7);
                }
                List list8 = c0155g.f2034q;
                c0157i.f2054L = list8;
                if (c0157i.f2061h != null && list8 != null) {
                    c0157i.f2044B.a(list8);
                }
                c0157i.q(c0155g.f2036s);
                C0821f c0821f2 = c0157i.f2060g;
                if (c0821f2 != null) {
                    c0821f2.setLayoutDirection(fVar.f846g);
                    this.f5093k.put(fVar.f841a, c0157i);
                    return c0157i;
                }
                throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
            }
            throw new IllegalStateException("getMapAsync() must be called on the main thread");
        }
        throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
    }

    public final void c() {
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.f5095m;
            if (i3 < sparseArray.size()) {
                d dVar = (d) sparseArray.valueAt(i3);
                dVar.c();
                dVar.f285a.close();
                i3++;
            } else {
                return;
            }
        }
    }

    public final void e(boolean z3) {
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.f5095m;
            if (i3 >= sparseArray.size()) {
                break;
            }
            int keyAt = sparseArray.keyAt(i3);
            d dVar = (d) sparseArray.valueAt(i3);
            if (this.f5100r.contains(Integer.valueOf(keyAt))) {
                D1.c cVar = this.d.f311h;
                if (cVar != null) {
                    dVar.a(cVar.f353b);
                }
                z3 &= dVar.e();
            } else {
                if (!this.f5098p) {
                    dVar.c();
                }
                dVar.setVisibility(8);
                this.d.removeView(dVar);
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            SparseArray sparseArray2 = this.f5094l;
            if (i4 < sparseArray2.size()) {
                int keyAt2 = sparseArray2.keyAt(i4);
                View view = (View) sparseArray2.get(keyAt2);
                if (this.f5101s.contains(Integer.valueOf(keyAt2)) && (z3 || !this.f5099q)) {
                    view.setVisibility(0);
                } else {
                    view.setVisibility(8);
                }
                i4++;
            } else {
                return;
            }
        }
    }

    public final float f() {
        return this.f5086c.getResources().getDisplayMetrics().density;
    }

    public final C0821f g(int i3) {
        if (m(i3)) {
            return ((x) this.f5091i.get(Integer.valueOf(i3))).a();
        }
        g gVar = (g) this.f5093k.get(i3);
        if (gVar == null) {
            return null;
        }
        return ((C0157i) gVar).f2060g;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    public final void h() {
        if (this.f5099q && !this.f5098p) {
            C1.u uVar = this.d;
            uVar.d.b();
            C0047j c0047j = uVar.f307c;
            if (c0047j == null) {
                C0047j c0047j2 = new C0047j(uVar.getContext(), uVar.getWidth(), uVar.getHeight(), 1);
                uVar.f307c = c0047j2;
                uVar.addView(c0047j2);
            } else {
                c0047j.g(uVar.getWidth(), uVar.getHeight());
            }
            uVar.f308e = uVar.d;
            C0047j c0047j3 = uVar.f307c;
            uVar.d = c0047j3;
            D1.c cVar = uVar.f311h;
            if (cVar != null) {
                c0047j3.a(cVar.f353b);
            }
            this.f5098p = true;
        }
    }

    public final void j() {
        for (x xVar : this.f5091i.values()) {
            int width = xVar.f5125f.getWidth();
            h hVar = xVar.f5125f;
            int height = hVar.getHeight();
            boolean isFocused = xVar.a().isFocused();
            s detachState = xVar.f5121a.detachState();
            xVar.f5127h.setSurface(null);
            xVar.f5127h.release();
            xVar.f5127h = ((DisplayManager) xVar.f5122b.getSystemService("display")).createVirtualDisplay("flutter-vd#" + xVar.f5124e, width, height, xVar.d, hVar.getSurface(), 0, x.f5120i, null);
            SingleViewPresentation singleViewPresentation = new SingleViewPresentation(xVar.f5122b, xVar.f5127h.getDisplay(), xVar.f5123c, detachState, xVar.f5126g, isFocused);
            singleViewPresentation.show();
            xVar.f5121a.cancel();
            xVar.f5121a = singleViewPresentation;
        }
    }

    public final MotionEvent k(float f3, L1.h hVar, boolean z3) {
        PriorityQueue priorityQueue;
        LongSparseArray longSparseArray;
        long j3;
        M m3 = new M(hVar.f866p);
        while (true) {
            B.d dVar = this.f5102t;
            priorityQueue = (PriorityQueue) dVar.f60c;
            boolean isEmpty = priorityQueue.isEmpty();
            longSparseArray = (LongSparseArray) dVar.f59b;
            j3 = m3.f258a;
            if (isEmpty || ((Long) priorityQueue.peek()).longValue() >= j3) {
                break;
            }
            longSparseArray.remove(((Long) priorityQueue.poll()).longValue());
        }
        if (!priorityQueue.isEmpty() && ((Long) priorityQueue.peek()).longValue() == j3) {
            priorityQueue.poll();
        }
        MotionEvent motionEvent = (MotionEvent) longSparseArray.get(j3);
        longSparseArray.remove(j3);
        ArrayList arrayList = new ArrayList();
        for (List list : (List) hVar.f857g) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.orientation = (float) ((Double) list.get(0)).doubleValue();
            pointerCoords.pressure = (float) ((Double) list.get(1)).doubleValue();
            pointerCoords.size = (float) ((Double) list.get(2)).doubleValue();
            double d = f3;
            pointerCoords.toolMajor = (float) (((Double) list.get(3)).doubleValue() * d);
            pointerCoords.toolMinor = (float) (((Double) list.get(4)).doubleValue() * d);
            pointerCoords.touchMajor = (float) (((Double) list.get(5)).doubleValue() * d);
            pointerCoords.touchMinor = (float) (((Double) list.get(6)).doubleValue() * d);
            pointerCoords.x = (float) (((Double) list.get(7)).doubleValue() * d);
            pointerCoords.y = (float) (((Double) list.get(8)).doubleValue() * d);
            arrayList.add(pointerCoords);
        }
        int i3 = hVar.f855e;
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i3]);
        if (!z3 && motionEvent != null) {
            if (pointerCoordsArr.length >= 1) {
                motionEvent.offsetLocation(pointerCoordsArr[0].x - motionEvent.getX(), pointerCoordsArr[0].y - motionEvent.getY());
            }
            return motionEvent;
        }
        ArrayList arrayList2 = new ArrayList();
        for (List list2 : (List) hVar.f856f) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = ((Integer) list2.get(0)).intValue();
            pointerProperties.toolType = ((Integer) list2.get(1)).intValue();
            arrayList2.add(pointerProperties);
        }
        return MotionEvent.obtain(hVar.f853b.longValue(), hVar.f854c.longValue(), hVar.d, hVar.f855e, (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i3]), pointerCoordsArr, hVar.f858h, hVar.f859i, hVar.f860j, hVar.f861k, hVar.f862l, hVar.f863m, hVar.f864n, hVar.f865o);
    }

    public final int l(double d) {
        return (int) Math.round(d * f());
    }

    public final boolean m(int i3) {
        return this.f5091i.containsKey(Integer.valueOf(i3));
    }
}
