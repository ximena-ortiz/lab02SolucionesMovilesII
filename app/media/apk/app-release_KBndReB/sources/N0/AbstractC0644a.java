package n0;

import B2.C0029u;
import B2.E;
import C0.l;
import C1.AbstractC0046i;
import G2.t;
import M0.A;
import M0.AbstractC0054d;
import M0.C0053c;
import M0.C0055e;
import M0.C0056f;
import M0.C0067q;
import M0.D;
import M0.K;
import M0.r;
import N.m;
import N.n;
import N.o;
import W1.B0;
import W1.C0144a0;
import W1.C0146b0;
import W1.C0148c0;
import W1.C0152e0;
import W1.C0166s;
import W1.C0170w;
import W1.E0;
import W1.InterfaceC0147c;
import W1.InterfaceC0159k;
import W1.InterfaceC0162n;
import W1.InterfaceC0165q;
import W1.InterfaceC0168u;
import W1.J;
import W1.L;
import W1.M;
import W1.N;
import W1.O;
import W1.P;
import W1.Q;
import W1.S;
import W1.T;
import W1.U;
import W1.V;
import W1.X;
import W1.Y;
import W1.g0;
import W1.h0;
import W1.j0;
import W1.k0;
import W1.m0;
import W1.n0;
import W1.q0;
import W1.r0;
import W1.v0;
import W1.w0;
import W1.z0;
import X1.c;
import a.AbstractC0221a;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.google.android.gms.common.api.internal.C0427n;
import com.google.android.gms.common.api.internal.C0429p;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.internal.p002firebaseauthapi.zzaic;
import com.google.android.gms.internal.p002firebaseauthapi.zzan;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import e0.C0545i;
import i2.C0583c;
import j.d;
import j.g;
import j.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.q;
import m2.EnumC0635a;
import n1.C;
import o0.BinderC0690b;
import o0.InterfaceC0689a;
import p1.InterfaceC0711a;
import t.j;
import t.k;
import t.s;
import u2.p;
import v1.C0814a;
import x0.C0829a;
import y0.C0870c;
import y0.C0871d;
import y0.C0874g;
import y0.C0875h;
import y0.C0883p;
/* renamed from: n0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0644a {

    /* renamed from: a  reason: collision with root package name */
    public static Context f5460a;

    /* renamed from: b  reason: collision with root package name */
    public static Boolean f5461b;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, W1.h0] */
    public static h0 A(LatLngBounds latLngBounds) {
        g0 C3 = C(latLngBounds.f4228b);
        g0 C4 = C(latLngBounds.f4227a);
        ?? obj = new Object();
        obj.f2041a = C3;
        obj.f2042b = C4;
        return obj;
    }

    public static LatLng B(g0 g0Var) {
        return new LatLng(g0Var.f2037a.doubleValue(), g0Var.f2038b.doubleValue());
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, W1.g0] */
    public static g0 C(LatLng latLng) {
        Double valueOf = Double.valueOf(latLng.f4225a);
        Double valueOf2 = Double.valueOf(latLng.f4226b);
        ?? obj = new Object();
        obj.f2037a = valueOf;
        obj.f2038b = valueOf2;
        return obj;
    }

    public static List D(Object obj) {
        List singletonList = Collections.singletonList(obj);
        i.d(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static ArrayList E(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g0 g0Var = (g0) it.next();
            arrayList.add(new LatLng(g0Var.f2037a.doubleValue(), g0Var.f2038b.doubleValue()));
        }
        return arrayList;
    }

    public static final Object H(t tVar, t tVar2, p pVar) {
        Object c0029u;
        Object C3;
        try {
            q.a(2, pVar);
            c0029u = pVar.invoke(tVar2, tVar);
        } catch (Throwable th) {
            c0029u = new C0029u(th, false);
        }
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        if (c0029u != enumC0635a && (C3 = tVar.C(c0029u)) != E.f84e) {
            if (!(C3 instanceof C0029u)) {
                return E.u(C3);
            }
            throw ((C0029u) C3).f172a;
        }
        return enumC0635a;
    }

    public static int I(Context context, int i3) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(16973825, new int[]{i3});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x01dd, code lost:
        r10 = java.lang.Double.valueOf(r0.doubleValue() * r12).intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0122, code lost:
        r10 = java.lang.Double.valueOf(r3.doubleValue() * r12).intValue();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21, types: [W1.F] */
    /* JADX WARN: Type inference failed for: r10v35, types: [y0.b] */
    /* JADX WARN: Type inference failed for: r10v68 */
    /* JADX WARN: Type inference failed for: r10v69 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static y0.C0869b J(W1.C r10, android.content.res.AssetManager r11, float r12, i2.C0583c r13) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.AbstractC0644a.J(W1.C, android.content.res.AssetManager, float, i2.c):y0.b");
    }

    public static LatLng K(Object obj) {
        List list = (List) obj;
        return new LatLng(((Number) list.get(0)).doubleValue(), ((Number) list.get(1)).doubleValue());
    }

    public static Bitmap L(Bitmap bitmap, float f3) {
        if (Math.abs(f3 - 1.0f) > 0.001f && f3 > 0.0f) {
            return M(bitmap, (int) (bitmap.getWidth() * f3), (int) (bitmap.getHeight() * f3));
        }
        return bitmap;
    }

    public static Bitmap M(Bitmap bitmap, int i3, int i4) {
        if (i3 > 0 && i4 > 0) {
            if (bitmap.getWidth() != i3 || bitmap.getHeight() != i4) {
                return Bitmap.createScaledBitmap(bitmap, i3, i4, true);
            }
            return bitmap;
        }
        return bitmap;
    }

    public static boolean N(View view, c cVar) {
        if (view == null) {
            return false;
        }
        if (cVar.b(view)) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                if (N(viewGroup.getChildAt(i3), cVar)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void O(Object obj, String str, boolean z3) {
        if (z3) {
            return;
        }
        throw new RuntimeException(AbstractC0221a.q(str, obj));
    }

    public static ArrayList P(Exception exc) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(exc.toString());
        arrayList.add(exc.getClass().getSimpleName());
        arrayList.add("Cause: " + exc.getCause() + ", Stacktrace: " + Log.getStackTraceString(exc));
        return arrayList;
    }

    public static zzaic Q(AbstractC0054d abstractC0054d, String str) {
        F.h(abstractC0054d);
        if (r.class.isAssignableFrom(abstractC0054d.getClass())) {
            r rVar = (r) abstractC0054d;
            return new zzaic(rVar.f1024a, rVar.f1025b, "google.com", null, null, null, str, null, null);
        } else if (C0056f.class.isAssignableFrom(abstractC0054d.getClass())) {
            return new zzaic(null, ((C0056f) abstractC0054d).f1012a, "facebook.com", null, null, null, str, null, null);
        } else {
            if (D.class.isAssignableFrom(abstractC0054d.getClass())) {
                D d = (D) abstractC0054d;
                return new zzaic(null, d.f942a, "twitter.com", null, d.f943b, null, str, null, null);
            } else if (C0067q.class.isAssignableFrom(abstractC0054d.getClass())) {
                return new zzaic(null, ((C0067q) abstractC0054d).f1023a, "github.com", null, null, null, str, null, null);
            } else {
                if (A.class.isAssignableFrom(abstractC0054d.getClass())) {
                    return new zzaic(null, null, "playgames.google.com", null, null, ((A) abstractC0054d).f935a, str, null, null);
                }
                if (K.class.isAssignableFrom(abstractC0054d.getClass())) {
                    K k3 = (K) abstractC0054d;
                    zzaic zzaicVar = k3.d;
                    if (zzaicVar == null) {
                        return new zzaic(k3.f965b, k3.f966c, k3.f964a, null, k3.f968f, null, str, k3.f967e, k3.f969i);
                    }
                    return zzaicVar;
                }
                throw new IllegalArgumentException("Unsupported credential type.");
            }
        }
    }

    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", lVar.f229a);
            bundle.putLong("event_timestamp", lVar.f230b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }

    public static void b(Context context, D1.c cVar) {
        Rect rect;
        t.l iVar;
        s _windowInsetsCompat;
        WindowMetrics maximumWindowMetrics;
        Activity o3 = o(context);
        if (o3 != null) {
            int i3 = m.f1095a;
            n.f1096a.getClass();
            int i4 = o.f1097b;
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 30) {
                maximumWindowMetrics = ((WindowManager) o3.getSystemService(WindowManager.class)).getMaximumWindowMetrics();
                rect = maximumWindowMetrics.getBounds();
                i.d(rect, "wm.maximumWindowMetrics.bounds");
            } else {
                Object systemService = o3.getSystemService("window");
                i.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display display = ((WindowManager) systemService).getDefaultDisplay();
                i.d(display, "display");
                Point point = new Point();
                display.getRealSize(point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i5 >= 30) {
                if (i5 >= 30) {
                    _windowInsetsCompat = R.a.f1465a.a(o3);
                } else {
                    throw new Exception("Incompatible SDK version");
                }
            } else {
                if (i5 >= 30) {
                    iVar = new k();
                } else if (i5 >= 29) {
                    iVar = new j();
                } else {
                    iVar = new t.i();
                }
                _windowInsetsCompat = iVar.b();
                i.d(_windowInsetsCompat, "{\n            WindowInse…ilder().build()\n        }");
            }
            int i6 = rect.left;
            int i7 = rect.top;
            int i8 = rect.right;
            int i9 = rect.bottom;
            if (i6 <= i8) {
                if (i7 <= i9) {
                    i.e(_windowInsetsCompat, "_windowInsetsCompat");
                    float f3 = context.getResources().getDisplayMetrics().density;
                    cVar.f352a.updateDisplayMetrics(0, new Rect(i6, i7, i8, i9).width(), new Rect(i6, i7, i8, i9).height(), f3);
                    return;
                }
                throw new IllegalArgumentException(AbstractC0046i.d("top must be less than or equal to bottom, top: ", i7, i9, ", bottom: ").toString());
            }
            throw new IllegalArgumentException(AbstractC0046i.d("Left must be less than or equal to right, left: ", i6, i8, ", right: ").toString());
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, W1.J] */
    public static J c(CameraPosition cameraPosition) {
        Double valueOf = Double.valueOf(cameraPosition.d);
        g0 C3 = C(cameraPosition.f4222a);
        Double valueOf2 = Double.valueOf(cameraPosition.f4224c);
        Double valueOf3 = Double.valueOf(cameraPosition.f4223b);
        ?? obj = new Object();
        obj.f1948a = valueOf;
        obj.f1949b = C3;
        obj.f1950c = valueOf2;
        obj.d = valueOf3;
        return obj;
    }

    public static C0545i d(L l3, float f3) {
        Point point;
        Object obj = l3.f1952a;
        if (obj instanceof M) {
            J j3 = ((M) obj).f1953a;
            CameraPosition cameraPosition = new CameraPosition(B(j3.f1949b), j3.d.floatValue(), j3.f1950c.floatValue(), j3.f1948a.floatValue());
            try {
                C0829a C3 = C.C();
                Parcel zza = C3.zza();
                zzc.zzd(zza, cameraPosition);
                Parcel zzJ = C3.zzJ(7, zza);
                InterfaceC0689a a3 = BinderC0690b.a(zzJ.readStrongBinder());
                zzJ.recycle();
                return new C0545i(a3);
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            }
        } else if (obj instanceof N) {
            LatLng B3 = B(((N) obj).f1954a);
            try {
                C0829a C4 = C.C();
                Parcel zza2 = C4.zza();
                zzc.zzd(zza2, B3);
                Parcel zzJ2 = C4.zzJ(8, zza2);
                InterfaceC0689a a4 = BinderC0690b.a(zzJ2.readStrongBinder());
                zzJ2.recycle();
                return new C0545i(a4);
            } catch (RemoteException e4) {
                throw new RuntimeException(e4);
            }
        } else if (obj instanceof P) {
            P p3 = (P) obj;
            LatLng B4 = B(p3.f1957a);
            float floatValue = p3.f1958b.floatValue();
            try {
                C0829a C5 = C.C();
                Parcel zza3 = C5.zza();
                zzc.zzd(zza3, B4);
                zza3.writeFloat(floatValue);
                Parcel zzJ3 = C5.zzJ(9, zza3);
                InterfaceC0689a a5 = BinderC0690b.a(zzJ3.readStrongBinder());
                zzJ3.recycle();
                return new C0545i(a5);
            } catch (RemoteException e5) {
                throw new RuntimeException(e5);
            }
        } else if (obj instanceof O) {
            O o3 = (O) obj;
            h0 h0Var = o3.f1955a;
            LatLngBounds latLngBounds = new LatLngBounds(B(h0Var.f2042b), B(h0Var.f2041a));
            int doubleValue = (int) (o3.f1956b.doubleValue() * f3);
            try {
                C0829a C6 = C.C();
                Parcel zza4 = C6.zza();
                zzc.zzd(zza4, latLngBounds);
                zza4.writeInt(doubleValue);
                Parcel zzJ4 = C6.zzJ(10, zza4);
                InterfaceC0689a a6 = BinderC0690b.a(zzJ4.readStrongBinder());
                zzJ4.recycle();
                return new C0545i(a6);
            } catch (RemoteException e6) {
                throw new RuntimeException(e6);
            }
        } else if (obj instanceof Q) {
            Q q3 = (Q) obj;
            float floatValue2 = q3.f1959a.floatValue() * f3;
            float floatValue3 = q3.f1960b.floatValue() * f3;
            try {
                C0829a C7 = C.C();
                Parcel zza5 = C7.zza();
                zza5.writeFloat(floatValue2);
                zza5.writeFloat(floatValue3);
                Parcel zzJ5 = C7.zzJ(3, zza5);
                InterfaceC0689a a7 = BinderC0690b.a(zzJ5.readStrongBinder());
                zzJ5.recycle();
                return new C0545i(a7);
            } catch (RemoteException e7) {
                throw new RuntimeException(e7);
            }
        } else if (obj instanceof T) {
            T t2 = (T) obj;
            C0144a0 c0144a0 = t2.f1963b;
            if (c0144a0 == null) {
                point = null;
            } else {
                double d = f3;
                point = new Point((int) (c0144a0.f1985a.doubleValue() * d), (int) (c0144a0.f1986b.doubleValue() * d));
            }
            if (point != null) {
                float floatValue4 = t2.f1962a.floatValue();
                try {
                    C0829a C8 = C.C();
                    int i3 = point.x;
                    int i4 = point.y;
                    Parcel zza6 = C8.zza();
                    zza6.writeFloat(floatValue4);
                    zza6.writeInt(i3);
                    zza6.writeInt(i4);
                    Parcel zzJ6 = C8.zzJ(6, zza6);
                    InterfaceC0689a a8 = BinderC0690b.a(zzJ6.readStrongBinder());
                    zzJ6.recycle();
                    return new C0545i(a8);
                } catch (RemoteException e8) {
                    throw new RuntimeException(e8);
                }
            }
            float floatValue5 = t2.f1962a.floatValue();
            try {
                C0829a C9 = C.C();
                Parcel zza7 = C9.zza();
                zza7.writeFloat(floatValue5);
                Parcel zzJ7 = C9.zzJ(5, zza7);
                InterfaceC0689a a9 = BinderC0690b.a(zzJ7.readStrongBinder());
                zzJ7.recycle();
                return new C0545i(a9);
            } catch (RemoteException e9) {
                throw new RuntimeException(e9);
            }
        } else if (obj instanceof U) {
            float floatValue6 = ((U) obj).f1964a.floatValue();
            try {
                C0829a C10 = C.C();
                Parcel zza8 = C10.zza();
                zza8.writeFloat(floatValue6);
                Parcel zzJ8 = C10.zzJ(4, zza8);
                InterfaceC0689a a10 = BinderC0690b.a(zzJ8.readStrongBinder());
                zzJ8.recycle();
                return new C0545i(a10);
            } catch (RemoteException e10) {
                throw new RuntimeException(e10);
            }
        } else if (obj instanceof S) {
            if (((S) obj).f1961a.booleanValue()) {
                try {
                    C0829a C11 = C.C();
                    Parcel zzJ9 = C11.zzJ(2, C11.zza());
                    InterfaceC0689a a11 = BinderC0690b.a(zzJ9.readStrongBinder());
                    zzJ9.recycle();
                    return new C0545i(a11);
                } catch (RemoteException e11) {
                    throw new RuntimeException(e11);
                }
            }
            try {
                C0829a C12 = C.C();
                Parcel zzJ10 = C12.zzJ(1, C12.zza());
                InterfaceC0689a a12 = BinderC0690b.a(zzJ10.readStrongBinder());
                zzJ10.recycle();
                return new C0545i(a12);
            } catch (RemoteException e12) {
                throw new RuntimeException(e12);
            }
        } else {
            throw new IllegalArgumentException("PlatformCameraUpdate's cameraUpdate field must be one of the PlatformCameraUpdate... case classes.");
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, i2.c] */
    public static C0871d e(V v3, AssetManager assetManager, float f3) {
        int ordinal = v3.f1965a.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        if (v3.f1967c != null) {
                            return new C0874g(J(v3.f1966b, assetManager, f3, new Object()), v3.f1967c.floatValue());
                        }
                        throw new IllegalArgumentException("A Custom Cap must specify a refWidth value.");
                    }
                    throw new IllegalArgumentException("Unrecognized PlatformCap type: " + v3.f1965a);
                }
                return new C0870c(2);
            }
            return new C0870c(1);
        }
        return new C0870c(0);
    }

    public static void i(String str, boolean z3, Object... objArr) {
        if (z3) {
            return;
        }
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static void j(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException(str);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, W1.Y] */
    /* JADX WARN: Type inference failed for: r3v1, types: [y0.l, java.lang.Object] */
    public static Y k(String str, InterfaceC0711a interfaceC0711a) {
        int c3 = interfaceC0711a.c();
        String[] strArr = new String[c3];
        C0166s[] c0166sArr = (C0166s[]) interfaceC0711a.b().toArray(new C0166s[c3]);
        ?? obj = new Object();
        obj.f6233a = Double.POSITIVE_INFINITY;
        obj.f6234b = Double.NEGATIVE_INFINITY;
        obj.f6235c = Double.NaN;
        obj.d = Double.NaN;
        for (int i3 = 0; i3 < c3; i3++) {
            C0166s c0166s = c0166sArr[i3];
            obj.b(c0166s.f2167a.f6238a);
            strArr[i3] = c0166s.f2169c;
        }
        g0 C3 = C(interfaceC0711a.d());
        h0 A3 = A(obj.a());
        List asList = Arrays.asList(strArr);
        ?? obj2 = new Object();
        if (str != null) {
            obj2.f1978a = str;
            obj2.f1979b = C3;
            obj2.f1980c = A3;
            if (asList != null) {
                obj2.d = asList;
                return obj2;
            }
            throw new IllegalStateException("Nonnull field \"markerIds\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"clusterManagerId\" is null.");
    }

    public static C0429p l(Looper looper, Object obj, String str) {
        F.i(obj, "Listener must not be null");
        F.i(looper, "Looper must not be null");
        F.i(str, "Listener type must not be null");
        return new C0429p(looper, obj, str);
    }

    public static C0429p m(Object obj, String str, Executor executor) {
        F.i(obj, "Listener must not be null");
        F.i(executor, "Executor must not be null");
        return new C0429p(obj, str, executor);
    }

    public static C0427n n(Object obj, String str) {
        F.i(obj, "Listener must not be null");
        F.f(str, "Listener type must not be empty");
        return new C0427n(obj, str);
    }

    public static Activity o(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return o(((ContextWrapper) context).getBaseContext());
    }

    public static C0055e p(String str, String str2) {
        C0053c c0053c;
        int i3;
        boolean z3 = false;
        if (!TextUtils.isEmpty(str2)) {
            zzan zzanVar = C0053c.d;
            F.e(str2);
            try {
                c0053c = new C0053c(str2);
            } catch (IllegalArgumentException unused) {
                c0053c = null;
            }
            if (c0053c != null) {
                zzan zzanVar2 = C0053c.d;
                String str3 = c0053c.f1006b;
                if (zzanVar2.containsKey(str3)) {
                    i3 = ((Integer) zzanVar2.get(str3)).intValue();
                } else {
                    i3 = 3;
                }
                if (i3 == 4) {
                    z3 = true;
                }
            }
        }
        if (z3) {
            return new C0055e(str, null, str2, null, false);
        }
        throw new IllegalArgumentException("Given link is not a valid email link. Please use FirebaseAuth#isSignInWithEmailLink(String) to determine this before calling this function");
    }

    public static final Class q(y2.c cVar) {
        i.e(cVar, "<this>");
        Class a3 = ((kotlin.jvm.internal.c) cVar).a();
        if (!a3.isPrimitive()) {
            return a3;
        }
        String name = a3.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return Double.class;
                }
                return a3;
            case 104431:
                if (name.equals("int")) {
                    return Integer.class;
                }
                return a3;
            case 3039496:
                if (name.equals("byte")) {
                    return Byte.class;
                }
                return a3;
            case 3052374:
                if (name.equals("char")) {
                    return Character.class;
                }
                return a3;
            case 3327612:
                if (name.equals("long")) {
                    return Long.class;
                }
                return a3;
            case 3625364:
                if (name.equals("void")) {
                    return Void.class;
                }
                return a3;
            case 64711720:
                if (name.equals("boolean")) {
                    return Boolean.class;
                }
                return a3;
            case 97526364:
                if (name.equals("float")) {
                    return Float.class;
                }
                return a3;
            case 109413500:
                if (name.equals("short")) {
                    return Short.class;
                }
                return a3;
            default:
                return a3;
        }
    }

    public static final int r(int i3, int i4, int i5) {
        if (i5 > 0) {
            if (i3 < i4) {
                int i6 = i4 % i5;
                if (i6 < 0) {
                    i6 += i5;
                }
                int i7 = i3 % i5;
                if (i7 < 0) {
                    i7 += i5;
                }
                int i8 = (i6 - i7) % i5;
                if (i8 < 0) {
                    i8 += i5;
                }
                return i4 - i8;
            }
            return i4;
        } else if (i5 < 0) {
            if (i3 > i4) {
                int i9 = -i5;
                int i10 = i3 % i9;
                if (i10 < 0) {
                    i10 += i9;
                }
                int i11 = i4 % i9;
                if (i11 < 0) {
                    i11 += i9;
                }
                int i12 = (i10 - i11) % i9;
                if (i12 < 0) {
                    i12 += i9;
                }
                return i4 + i12;
            }
            return i4;
        } else {
            throw new IllegalArgumentException("Step is zero.");
        }
    }

    public static String s(X x3, InterfaceC0147c interfaceC0147c) {
        interfaceC0147c.c(x3.f1970a.booleanValue());
        interfaceC0147c.g(x3.f1971b.intValue());
        interfaceC0147c.d(x3.f1972c.intValue());
        interfaceC0147c.h((float) x3.f1973e.longValue());
        interfaceC0147c.a(x3.f1974f.floatValue());
        interfaceC0147c.n(K(x3.f1975g.a()));
        interfaceC0147c.m(x3.f1976h.doubleValue());
        interfaceC0147c.b(x3.d.booleanValue());
        return x3.f1977i;
    }

    public static String t(C0148c0 c0148c0, InterfaceC0162n interfaceC0162n, AssetManager assetManager, float f3, C0583c c0583c) {
        interfaceC0162n.c(c0148c0.f1999h.floatValue());
        interfaceC0162n.a(c0148c0.f2001j.floatValue());
        interfaceC0162n.b(c0148c0.f2002k.booleanValue());
        C0144a0 c0144a0 = c0148c0.f1998g;
        if (c0144a0 != null) {
            interfaceC0162n.d(c0144a0.f1985a.floatValue(), c0148c0.f1998g.f1986b.floatValue());
        }
        interfaceC0162n.k(c0148c0.f2000i.floatValue());
        interfaceC0162n.f(c0148c0.f2003l.booleanValue());
        interfaceC0162n.l(J(c0148c0.f1994b, assetManager, f3, c0583c));
        g0 g0Var = c0148c0.f1995c;
        if (g0Var != null) {
            Float f4 = null;
            if (c0148c0.f1996e != null) {
                LatLng B3 = B(g0Var);
                Float valueOf = Float.valueOf(c0148c0.f1996e.floatValue());
                Double d = c0148c0.f1997f;
                if (d != null) {
                    f4 = Float.valueOf(d.floatValue());
                }
                interfaceC0162n.h(B3, valueOf, f4);
            } else {
                throw new C0170w(null, "Invalid GroundOverlay", "Width is required when using a ground overlay with a position.");
            }
        } else {
            h0 h0Var = c0148c0.d;
            if (h0Var != null) {
                interfaceC0162n.n(new LatLngBounds(B(h0Var.f2042b), B(h0Var.f2041a)));
            }
        }
        return c0148c0.f1993a;
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [u1.d, java.lang.Object] */
    public static String u(Map map, InterfaceC0165q interfaceC0165q) {
        Object obj = map.get("data");
        int i3 = 0;
        if (obj != null) {
            List<List> list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            for (List list2 : list) {
                LatLng K3 = K(list2.get(i3));
                double doubleValue = ((Number) list2.get(1)).doubleValue();
                ?? obj2 = new Object();
                double sin = Math.sin(Math.toRadians(K3.f4225a));
                ArrayList arrayList2 = arrayList;
                obj2.f5846a = new C0814a(((K3.f4226b / 360.0d) + 0.5d) * 1.0d, (((Math.log((sin + 1.0d) / (1.0d - sin)) * 0.5d) / (-6.283185307179586d)) + 0.5d) * 1.0d);
                if (doubleValue >= 0.0d) {
                    obj2.f5847b = doubleValue;
                } else {
                    obj2.f5847b = 1.0d;
                }
                arrayList2.add(obj2);
                arrayList = arrayList2;
                i3 = 0;
            }
            interfaceC0165q.g(arrayList);
        }
        Object obj3 = map.get("gradient");
        if (obj3 != null) {
            Map map2 = (Map) obj3;
            List list3 = (List) map2.get("colors");
            int[] iArr = new int[list3.size()];
            for (int i4 = 0; i4 < list3.size(); i4++) {
                iArr[i4] = ((Number) list3.get(i4)).intValue();
            }
            List list4 = (List) map2.get("startPoints");
            float[] fArr = new float[list4.size()];
            for (int i5 = 0; i5 < list4.size(); i5++) {
                fArr[i5] = ((Number) list4.get(i5)).floatValue();
            }
            interfaceC0165q.m(new W0.K(iArr, fArr, ((Number) map2.get("colorMapSize")).intValue()));
        }
        Object obj4 = map.get("maxIntensity");
        if (obj4 != null) {
            interfaceC0165q.q(((Number) obj4).doubleValue());
        }
        Object obj5 = map.get("opacity");
        if (obj5 != null) {
            interfaceC0165q.s(((Number) obj5).doubleValue());
        }
        Object obj6 = map.get("radius");
        if (obj6 != null) {
            interfaceC0165q.n(((Number) obj6).intValue());
        }
        String str = (String) map.get("heatmapId");
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("heatmapId was null");
    }

    public static void v(j0 j0Var, InterfaceC0159k interfaceC0159k) {
        Float valueOf;
        int i3;
        LatLngBounds latLngBounds;
        W1.K k3 = j0Var.f2086b;
        Float f3 = null;
        if (k3 != null) {
            h0 h0Var = k3.f1951a;
            if (h0Var == null) {
                latLngBounds = null;
            } else {
                latLngBounds = new LatLngBounds(B(h0Var.f2042b), B(h0Var.f2041a));
            }
            interfaceC0159k.h(latLngBounds);
        }
        Boolean bool = j0Var.f2085a;
        if (bool != null) {
            interfaceC0159k.n(bool.booleanValue());
        }
        Boolean bool2 = j0Var.f2088e;
        if (bool2 != null) {
            interfaceC0159k.p(bool2.booleanValue());
        }
        k0 k0Var = j0Var.f2087c;
        if (k0Var != null) {
            int ordinal = k0Var.ordinal();
            if (ordinal != 0) {
                i3 = 2;
                if (ordinal != 2) {
                    i3 = 3;
                    if (ordinal != 3) {
                        i3 = 4;
                        if (ordinal != 4) {
                            i3 = 1;
                        }
                    }
                }
            } else {
                i3 = 0;
            }
            interfaceC0159k.a(i3);
        }
        w0 w0Var = j0Var.d;
        if (w0Var != null) {
            Double d = w0Var.f2197a;
            if (d == null) {
                valueOf = null;
            } else {
                valueOf = Float.valueOf(d.floatValue());
            }
            Double d3 = w0Var.f2198b;
            if (d3 != null) {
                f3 = Float.valueOf(d3.floatValue());
            }
            interfaceC0159k.A(valueOf, f3);
        }
        C0146b0 c0146b0 = j0Var.f2097n;
        if (c0146b0 != null) {
            interfaceC0159k.c(c0146b0.f1990a.floatValue(), c0146b0.f1992c.floatValue(), c0146b0.f1991b.floatValue(), c0146b0.d.floatValue());
        }
        Boolean bool3 = j0Var.f2089f;
        if (bool3 != null) {
            interfaceC0159k.D(bool3.booleanValue());
        }
        Boolean bool4 = j0Var.f2090g;
        if (bool4 != null) {
            interfaceC0159k.x(bool4.booleanValue());
        }
        Boolean bool5 = j0Var.f2091h;
        if (bool5 != null) {
            interfaceC0159k.k(bool5.booleanValue());
        }
        Boolean bool6 = j0Var.f2092i;
        if (bool6 != null) {
            interfaceC0159k.s(bool6.booleanValue());
        }
        Boolean bool7 = j0Var.f2094k;
        if (bool7 != null) {
            interfaceC0159k.o(bool7.booleanValue());
        }
        Boolean bool8 = j0Var.f2101r;
        if (bool8 != null) {
            interfaceC0159k.y(bool8.booleanValue());
        }
        Boolean bool9 = j0Var.f2095l;
        if (bool9 != null) {
            interfaceC0159k.m(bool9.booleanValue());
        }
        Boolean bool10 = j0Var.f2093j;
        if (bool10 != null) {
            interfaceC0159k.z(bool10.booleanValue());
        }
        Boolean bool11 = j0Var.f2096m;
        if (bool11 != null) {
            interfaceC0159k.j(bool11.booleanValue());
        }
        Boolean bool12 = j0Var.f2098o;
        if (bool12 != null) {
            interfaceC0159k.i(bool12.booleanValue());
        }
        Boolean bool13 = j0Var.f2099p;
        if (bool13 != null) {
            interfaceC0159k.C(bool13.booleanValue());
        }
        Boolean bool14 = j0Var.f2100q;
        if (bool14 != null) {
            interfaceC0159k.d(bool14.booleanValue());
        }
        String str = j0Var.f2103t;
        if (str != null) {
            interfaceC0159k.q(str);
        }
    }

    public static void w(m0 m0Var, InterfaceC0168u interfaceC0168u, AssetManager assetManager, float f3, C0583c c0583c) {
        interfaceC0168u.f(m0Var.f2119a.floatValue());
        interfaceC0168u.d(m0Var.f2120b.f1985a.floatValue(), m0Var.f2120b.f1986b.floatValue());
        interfaceC0168u.c(m0Var.f2121c.booleanValue());
        interfaceC0168u.g(m0Var.d.booleanValue());
        interfaceC0168u.h(m0Var.f2122e.booleanValue());
        interfaceC0168u.e(J(m0Var.f2123f, assetManager, f3, c0583c));
        C0152e0 c0152e0 = m0Var.f2124g;
        String str = c0152e0.f2010a;
        if (str != null) {
            interfaceC0168u.l(str, c0152e0.f2011b);
        }
        C0144a0 c0144a0 = c0152e0.f2012c;
        interfaceC0168u.i(c0144a0.f1985a.floatValue(), c0144a0.f1986b.floatValue());
        interfaceC0168u.k(K(m0Var.f2125h.a()));
        interfaceC0168u.j(m0Var.f2126i.floatValue());
        interfaceC0168u.b(m0Var.f2127j.booleanValue());
        interfaceC0168u.a(m0Var.f2128k.floatValue());
    }

    public static String x(q0 q0Var, z0 z0Var) {
        z0Var.c(q0Var.f2146b.booleanValue());
        z0Var.e(q0Var.d.booleanValue());
        z0Var.b(q0Var.f2150g.booleanValue());
        z0Var.g(q0Var.f2147c.intValue());
        z0Var.d(q0Var.f2151h.intValue());
        z0Var.h((float) q0Var.f2152i.longValue());
        z0Var.a((float) q0Var.f2153j.longValue());
        z0Var.f(E(q0Var.f2148e));
        List<List> list = q0Var.f2149f;
        ArrayList arrayList = new ArrayList(list.size());
        for (List list2 : list) {
            arrayList.add(E(list2));
        }
        z0Var.k(arrayList);
        return q0Var.f2145a;
    }

    public static String y(r0 r0Var, B0 b02, AssetManager assetManager, float f3) {
        int i3;
        b02.c(r0Var.f2157b.booleanValue());
        b02.o(r0Var.f2158c.intValue());
        b02.j(e(r0Var.f2163i, assetManager, f3));
        b02.l(e(r0Var.f2162h, assetManager, f3));
        b02.e(r0Var.d.booleanValue());
        int ordinal = r0Var.f2159e.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                i3 = 0;
            } else {
                i3 = 2;
            }
        } else {
            i3 = 1;
        }
        b02.p(i3);
        b02.b(r0Var.f2164j.booleanValue());
        b02.q((float) r0Var.f2165k.longValue());
        b02.a((float) r0Var.f2166l.longValue());
        b02.f(E(r0Var.f2161g));
        List<n0> list = r0Var.f2160f;
        ArrayList arrayList = null;
        if (!list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (n0 n0Var : list) {
                int ordinal2 = n0Var.f2131a.ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 != 1) {
                        if (ordinal2 == 2) {
                            arrayList2.add(new C0875h(n0Var.f2132b.floatValue(), 1));
                        }
                    } else {
                        arrayList2.add(new C0875h(n0Var.f2132b.floatValue(), 0));
                    }
                } else {
                    arrayList2.add(new C0883p(1, null));
                }
            }
            arrayList = arrayList2;
        }
        b02.i(arrayList);
        return r0Var.f2156a;
    }

    public static String z(v0 v0Var, E0 e02) {
        e02.d(v0Var.f2191b.booleanValue());
        e02.c(v0Var.f2192c.floatValue());
        e02.a((float) v0Var.d.longValue());
        e02.b(v0Var.f2193e.booleanValue());
        return v0Var.f2190a;
    }

    public abstract void F(g gVar, g gVar2);

    public abstract void G(g gVar, Thread thread);

    public abstract boolean f(h hVar, d dVar);

    public abstract boolean g(h hVar, Object obj, Object obj2);

    public abstract boolean h(h hVar, g gVar, g gVar2);
}
