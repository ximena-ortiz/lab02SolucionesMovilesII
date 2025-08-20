package W1;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC0337m;
import androidx.lifecycle.DefaultLifecycleObserver;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.internal.maps.zzr;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import e0.C0545i;
import i2.C0583c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import n0.AbstractC0644a;
import o0.BinderC0690b;
import o0.C0693e;
import o0.InterfaceC0689a;
import o0.InterfaceC0694f;
import p1.InterfaceC0711a;
import q1.C0726d;
import r1.C0736h;
import s1.C0739a;
import w0.BinderC0824i;
import w0.C0821f;
import w0.C0825j;
import w0.InterfaceC0816a;
import w0.InterfaceC0817b;
import w0.InterfaceC0819d;
import w0.InterfaceC0820e;
import x0.C0830b;
import x0.C0831c;
import y0.C0861A;
import y0.C0877j;
import y0.C0880m;
import y0.C0881n;
/* renamed from: W1.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0157i implements DefaultLifecycleObserver, InterfaceC0159k, io.flutter.plugin.platform.g, InterfaceC0816a, InterfaceC0817b, InterfaceC0819d, InterfaceC0820e {

    /* renamed from: A  reason: collision with root package name */
    public final A1.b f2043A;

    /* renamed from: B  reason: collision with root package name */
    public final C0163o f2044B;

    /* renamed from: C  reason: collision with root package name */
    public r f2045C;

    /* renamed from: D  reason: collision with root package name */
    public C0739a f2046D;

    /* renamed from: E  reason: collision with root package name */
    public List f2047E;

    /* renamed from: F  reason: collision with root package name */
    public List f2048F;

    /* renamed from: G  reason: collision with root package name */
    public List f2049G;

    /* renamed from: H  reason: collision with root package name */
    public List f2050H;

    /* renamed from: I  reason: collision with root package name */
    public List f2051I;

    /* renamed from: J  reason: collision with root package name */
    public List f2052J;

    /* renamed from: K  reason: collision with root package name */
    public List f2053K;

    /* renamed from: L  reason: collision with root package name */
    public List f2054L;
    public String M;

    /* renamed from: N  reason: collision with root package name */
    public boolean f2055N;

    /* renamed from: O  reason: collision with root package name */
    public ArrayList f2056O;

    /* renamed from: a  reason: collision with root package name */
    public final int f2057a;

    /* renamed from: b  reason: collision with root package name */
    public final C0173z f2058b;

    /* renamed from: c  reason: collision with root package name */
    public final M1.f f2059c;
    public final GoogleMapOptions d;

    /* renamed from: g  reason: collision with root package name */
    public C0821f f2060g;

    /* renamed from: h  reason: collision with root package name */
    public C0173z f2061h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2062i = false;

    /* renamed from: j  reason: collision with root package name */
    public boolean f2063j = false;

    /* renamed from: k  reason: collision with root package name */
    public boolean f2064k = false;

    /* renamed from: l  reason: collision with root package name */
    public boolean f2065l = true;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2066m = true;

    /* renamed from: n  reason: collision with root package name */
    public boolean f2067n = false;

    /* renamed from: o  reason: collision with root package name */
    public boolean f2068o = true;

    /* renamed from: p  reason: collision with root package name */
    public boolean f2069p = false;

    /* renamed from: q  reason: collision with root package name */
    public final float f2070q;

    /* renamed from: r  reason: collision with root package name */
    public Q1.x f2071r;

    /* renamed from: s  reason: collision with root package name */
    public final Context f2072s;

    /* renamed from: t  reason: collision with root package name */
    public final D1.i f2073t;
    public final C0169v u;

    /* renamed from: v  reason: collision with root package name */
    public final C0153f f2074v;

    /* renamed from: w  reason: collision with root package name */
    public final C0149d f2075w;

    /* renamed from: x  reason: collision with root package name */
    public final C0 f2076x;

    /* renamed from: y  reason: collision with root package name */
    public final C0149d f2077y;

    /* renamed from: z  reason: collision with root package name */
    public final r f2078z;

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, i2.c] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, A1.b] */
    public C0157i(int i3, Context context, M1.f fVar, D1.i iVar, GoogleMapOptions googleMapOptions) {
        this.f2057a = i3;
        this.f2072s = context;
        this.d = googleMapOptions;
        this.f2060g = new C0821f(context, googleMapOptions);
        float f3 = context.getResources().getDisplayMetrics().density;
        this.f2070q = f3;
        this.f2059c = fVar;
        C0173z c0173z = new C0173z(fVar, Integer.toString(i3));
        this.f2058b = c0173z;
        W0.z.n(fVar, Integer.toString(i3), this);
        W0.z.o(fVar, Integer.toString(i3), this);
        AssetManager assets = context.getAssets();
        this.f2073t = iVar;
        C0153f c0153f = new C0153f(c0173z, context);
        this.f2074v = c0153f;
        this.u = new C0169v(c0173z, c0153f, assets, f3, new Object());
        this.f2075w = new C0149d(c0173z, f3, 1);
        this.f2076x = new C0(c0173z, assets, f3);
        this.f2077y = new C0149d(c0173z, f3, 0);
        this.f2078z = new r();
        ?? obj = new Object();
        obj.f5a = new HashMap();
        obj.f6b = c0173z;
        this.f2043A = obj;
        this.f2044B = new C0163o(c0173z, assets, f3);
    }

    public static TextureView J(ViewGroup viewGroup) {
        TextureView J3;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt instanceof TextureView) {
                return (TextureView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (J3 = J((ViewGroup) childAt)) != null) {
                return J3;
            }
        }
        return null;
    }

    @Override // W1.InterfaceC0159k
    public final void A(Float f3, Float f4) {
        C0173z c0173z = this.f2061h;
        c0173z.getClass();
        try {
            x0.f fVar = (x0.f) c0173z.f2207b;
            fVar.zzc(94, fVar.zza());
            if (f3 != null) {
                C0173z c0173z2 = this.f2061h;
                float floatValue = f3.floatValue();
                c0173z2.getClass();
                try {
                    x0.f fVar2 = (x0.f) c0173z2.f2207b;
                    Parcel zza = fVar2.zza();
                    zza.writeFloat(floatValue);
                    fVar2.zzc(92, zza);
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            }
            if (f4 != null) {
                C0173z c0173z3 = this.f2061h;
                float floatValue2 = f4.floatValue();
                c0173z3.getClass();
                try {
                    x0.f fVar3 = (x0.f) c0173z3.f2207b;
                    Parcel zza2 = fVar3.zza();
                    zza2.writeFloat(floatValue2);
                    fVar3.zzc(93, zza2);
                } catch (RemoteException e4) {
                    throw new RuntimeException(e4);
                }
            }
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // w0.InterfaceC0819d
    public final boolean B(C0881n c0881n) {
        String a3 = c0881n.a();
        C0169v c0169v = this.u;
        String str = (String) c0169v.f2184c.get(a3);
        if (str == null) {
            return false;
        }
        return c0169v.b(str);
    }

    @Override // W1.InterfaceC0159k
    public final void C(boolean z3) {
        this.f2067n = z3;
        C0173z c0173z = this.f2061h;
        if (c0173z == null) {
            return;
        }
        c0173z.j0(z3);
    }

    @Override // W1.InterfaceC0159k
    public final void D(boolean z3) {
        D1.i U2 = this.f2061h.U();
        U2.getClass();
        try {
            C0831c c0831c = (C0831c) U2.f393b;
            Parcel zza = c0831c.zza();
            int i3 = zzc.zza;
            zza.writeInt(z3 ? 1 : 0);
            c0831c.zzc(7, zza);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // w0.InterfaceC0820e
    public final void E(C0881n c0881n) {
        String a3 = c0881n.a();
        LatLng b3 = c0881n.b();
        C0169v c0169v = this.u;
        String str = (String) c0169v.f2184c.get(a3);
        if (str != null) {
            g0 C3 = AbstractC0644a.C(b3);
            T0.U u = new T0.U(7);
            StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDrag");
            C0173z c0173z = c0169v.d;
            sb.append((String) c0173z.f2208c);
            String sb2 = sb.toString();
            new A1.b((Object) ((M1.f) c0173z.f2207b), (Object) sb2, (Object) B.d).h0(new ArrayList(Arrays.asList(str, C3)), new C0172y(u, sb2, 13));
        }
    }

    @Override // w0.InterfaceC0816a
    public final void F() {
        this.f2074v.F();
        T0.U u = new T0.U(7);
        StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraIdle");
        C0173z c0173z = this.f2058b;
        sb.append((String) c0173z.f2208c);
        String sb2 = sb.toString();
        new A1.b((Object) ((M1.f) c0173z.f2207b), (Object) sb2, (Object) B.d).h0(null, new C0172y(u, sb2, 1));
    }

    public final void G(L l3, Long l4) {
        if (this.f2061h != null) {
            InterfaceC0689a interfaceC0689a = (InterfaceC0689a) AbstractC0644a.d(l3, this.f2070q).f4759b;
            if (l4 != null) {
                C0173z c0173z = this.f2061h;
                int intValue = l4.intValue();
                c0173z.getClass();
                try {
                    x0.f fVar = (x0.f) c0173z.f2207b;
                    Parcel zza = fVar.zza();
                    zzc.zze(zza, interfaceC0689a);
                    zza.writeInt(intValue);
                    zzc.zze(zza, null);
                    fVar.zzc(7, zza);
                    return;
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            }
            C0173z c0173z2 = this.f2061h;
            c0173z2.getClass();
            try {
                x0.f fVar2 = (x0.f) c0173z2.f2207b;
                Parcel zza2 = fVar2.zza();
                zzc.zze(zza2, interfaceC0689a);
                fVar2.zzc(5, zza2);
                return;
            } catch (RemoteException e4) {
                throw new RuntimeException(e4);
            }
        }
        throw new C0170w(null, "GoogleMap uninitialized", "animateCamera called prior to map initialization");
    }

    public final void H() {
        C0821f c0821f = this.f2060g;
        if (c0821f == null) {
            return;
        }
        C0825j c0825j = c0821f.f5915a;
        t.c cVar = c0825j.f5928a;
        if (cVar != null) {
            try {
                x0.g gVar = (x0.g) cVar.f5664b;
                gVar.zzc(5, gVar.zza());
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            }
        } else {
            while (!c0825j.f5930c.isEmpty() && ((InterfaceC0694f) c0825j.f5930c.getLast()).a() >= 1) {
                c0825j.f5930c.removeLast();
            }
        }
        this.f2060g = null;
    }

    public final void I() {
        if (this.f2069p) {
            return;
        }
        this.f2069p = true;
        int i3 = this.f2057a;
        String num = Integer.toString(i3);
        M1.f fVar = this.f2059c;
        W0.z.n(fVar, num, null);
        W0.z.o(fVar, Integer.toString(i3), null);
        T(null);
        if (this.f2061h == null) {
            Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
        } else {
            C0739a c0739a = this.f2046D;
            c0739a.f5659e = null;
            c0739a.f5660f = null;
            c0739a.f5658c = null;
        }
        S(null);
        if (this.f2061h == null) {
            Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
        } else {
            this.f2074v.f2018i = null;
        }
        H();
        AbstractC0337m abstractC0337m = ((C0160l) this.f2073t.f393b).f2106a;
        if (abstractC0337m != null) {
            abstractC0337m.b(this);
        }
    }

    public final ArrayList K(String str) {
        C0153f c0153f = this.f2074v;
        p1.c cVar = (p1.c) c0153f.f2014b.get(str);
        if (cVar != null) {
            Set<InterfaceC0711a> f3 = cVar.d.f5602b.f(c0153f.f2016g.R().f4223b);
            ArrayList arrayList = new ArrayList(f3.size());
            for (InterfaceC0711a interfaceC0711a : f3) {
                arrayList.add(AbstractC0644a.k(str, interfaceC0711a));
            }
            return arrayList;
        }
        throw new C0170w(null, "Invalid clusterManagerId", y.V.e("getClusters called with invalid clusterManagerId:", str));
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, W1.H] */
    /* JADX WARN: Type inference failed for: r1v2, types: [W1.C, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9, types: [W1.c0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [W1.a0, java.lang.Object] */
    public final C0148c0 L(String str) {
        C0877j c0877j;
        boolean z3;
        h0 A3;
        double d;
        C0163o c0163o = this.f2044B;
        C0161m c0161m = (C0161m) c0163o.f2133a.get(str);
        g0 g0Var = null;
        if (c0161m == null) {
            c0877j = null;
        } else {
            c0877j = c0161m.f2116a;
        }
        if (c0877j == null) {
            return null;
        }
        zzr zzrVar = c0877j.f6221a;
        C0161m c0161m2 = (C0161m) c0163o.f2133a.get(str);
        if (c0161m2 == null) {
            z3 = false;
        } else {
            z3 = c0161m2.f2118c;
        }
        Double valueOf = Double.valueOf(1.0d);
        i0 i0Var = i0.NONE;
        ?? obj = new Object();
        obj.f1943a = new byte[]{0};
        obj.f1944b = i0Var;
        obj.f1945c = valueOf;
        obj.d = null;
        obj.f1946e = null;
        ?? obj2 = new Object();
        obj2.f1920a = obj;
        try {
            Double valueOf2 = Double.valueOf(zzrVar.zzg());
            try {
                Double valueOf3 = Double.valueOf(zzrVar.zze());
                try {
                    Double valueOf4 = Double.valueOf(zzrVar.zzd());
                    try {
                        Double valueOf5 = Double.valueOf(zzrVar.zzf());
                        try {
                            Long valueOf6 = Long.valueOf(zzrVar.zzh());
                            try {
                                Boolean valueOf7 = Boolean.valueOf(zzrVar.zzB());
                                try {
                                    Boolean valueOf8 = Boolean.valueOf(zzrVar.zzA());
                                    if (z3) {
                                        try {
                                            A3 = AbstractC0644a.A(zzrVar.zzl());
                                        } catch (RemoteException e3) {
                                            throw new RuntimeException(e3);
                                        }
                                    } else {
                                        try {
                                            g0Var = AbstractC0644a.C(zzrVar.zzk());
                                            A3 = null;
                                        } catch (RemoteException e4) {
                                            throw new RuntimeException(e4);
                                        }
                                    }
                                    try {
                                        LatLng zzk = zzrVar.zzk();
                                        try {
                                            LatLngBounds zzl = zzrVar.zzl();
                                            LatLng latLng = zzl.f4228b;
                                            double d3 = latLng.f4225a;
                                            LatLng latLng2 = zzl.f4227a;
                                            double d4 = latLng2.f4225a;
                                            double d5 = 1.0d - ((zzk.f4225a - d4) / (d3 - d4));
                                            double d6 = latLng2.f4226b;
                                            double d7 = latLng.f4226b;
                                            if (d6 <= d7) {
                                                d = d7 - d6;
                                            } else {
                                                d = 360.0d - (d6 - d7);
                                            }
                                            double d8 = zzk.f4226b;
                                            if (d8 < d6) {
                                                d8 += 360.0d;
                                            }
                                            Double valueOf9 = Double.valueOf((d8 - d6) / d);
                                            Double valueOf10 = Double.valueOf(d5);
                                            ?? obj3 = new Object();
                                            obj3.f1985a = valueOf9;
                                            obj3.f1986b = valueOf10;
                                            ?? obj4 = new Object();
                                            if (str != null) {
                                                obj4.f1993a = str;
                                                obj4.f1994b = obj2;
                                                obj4.f1995c = g0Var;
                                                obj4.d = A3;
                                                obj4.f1996e = valueOf2;
                                                obj4.f1997f = valueOf3;
                                                obj4.f1998g = obj3;
                                                obj4.f1999h = valueOf5;
                                                obj4.f2000i = valueOf4;
                                                obj4.f2001j = valueOf6;
                                                obj4.f2002k = valueOf7;
                                                obj4.f2003l = valueOf8;
                                                return obj4;
                                            }
                                            throw new IllegalStateException("Nonnull field \"groundOverlayId\" is null.");
                                        } catch (RemoteException e5) {
                                            throw new RuntimeException(e5);
                                        }
                                    } catch (RemoteException e6) {
                                        throw new RuntimeException(e6);
                                    }
                                } catch (RemoteException e7) {
                                    throw new RuntimeException(e7);
                                }
                            } catch (RemoteException e8) {
                                throw new RuntimeException(e8);
                            }
                        } catch (RemoteException e9) {
                            throw new RuntimeException(e9);
                        }
                    } catch (RemoteException e10) {
                        throw new RuntimeException(e10);
                    }
                } catch (RemoteException e11) {
                    throw new RuntimeException(e11);
                }
            } catch (RemoteException e12) {
                throw new RuntimeException(e12);
            }
        } catch (RemoteException e13) {
            throw new RuntimeException(e13);
        }
    }

    public final g0 M(p0 p0Var) {
        C0173z c0173z = this.f2061h;
        if (c0173z != null) {
            j1.c S = c0173z.S();
            Point point = new Point(p0Var.f2143a.intValue(), p0Var.f2144b.intValue());
            try {
                C0830b c0830b = (C0830b) S.f5300b;
                BinderC0690b binderC0690b = new BinderC0690b(point);
                Parcel zza = c0830b.zza();
                zzc.zze(zza, binderC0690b);
                Parcel zzJ = c0830b.zzJ(1, zza);
                LatLng latLng = (LatLng) zzc.zza(zzJ, LatLng.CREATOR);
                zzJ.recycle();
                return AbstractC0644a.C(latLng);
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            }
        }
        throw new C0170w(null, "GoogleMap uninitialized", "getLatLng called prior to map initialization");
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [W1.p0, java.lang.Object] */
    public final p0 N(g0 g0Var) {
        C0173z c0173z = this.f2061h;
        if (c0173z != null) {
            j1.c S = c0173z.S();
            LatLng B3 = AbstractC0644a.B(g0Var);
            try {
                C0830b c0830b = (C0830b) S.f5300b;
                Parcel zza = c0830b.zza();
                zzc.zzd(zza, B3);
                Parcel zzJ = c0830b.zzJ(2, zza);
                InterfaceC0689a a3 = BinderC0690b.a(zzJ.readStrongBinder());
                zzJ.recycle();
                Point point = (Point) BinderC0690b.b(a3);
                Long valueOf = Long.valueOf(point.x);
                Long valueOf2 = Long.valueOf(point.y);
                ?? obj = new Object();
                obj.f2143a = valueOf;
                obj.f2144b = valueOf2;
                return obj;
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            }
        }
        throw new C0170w(null, "GoogleMap uninitialized", "getScreenCoordinate called prior to map initialization");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, W1.u0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final W1.u0 O(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            A1.b r1 = r4.f2043A
            if (r5 != 0) goto La
            r1.getClass()
        L8:
            r5 = r0
            goto L19
        La:
            java.lang.Object r1 = r1.f5a
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r5 = r1.get(r5)
            W1.D0 r5 = (W1.D0) r5
            if (r5 != 0) goto L17
            goto L8
        L17:
            y0.A r5 = r5.f1928a
        L19:
            if (r5 != 0) goto L1c
            return r0
        L1c:
            com.google.android.gms.internal.maps.zzam r5 = r5.f6193a
            boolean r0 = r5.zzo()     // Catch: android.os.RemoteException -> L63
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            float r1 = r5.zzd()     // Catch: android.os.RemoteException -> L5c
            double r1 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            float r2 = r5.zze()     // Catch: android.os.RemoteException -> L55
            double r2 = (double) r2
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            boolean r5 = r5.zzp()     // Catch: android.os.RemoteException -> L4e
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            W1.u0 r3 = new W1.u0
            r3.<init>()
            r3.f2179a = r5
            r3.f2180b = r0
            r3.f2181c = r1
            r3.d = r2
            return r3
        L4e:
            r5 = move-exception
            B2.w r0 = new B2.w
            r0.<init>(r5)
            throw r0
        L55:
            r5 = move-exception
            B2.w r0 = new B2.w
            r0.<init>(r5)
            throw r0
        L5c:
            r5 = move-exception
            B2.w r0 = new B2.w
            r0.<init>(r5)
            throw r0
        L63:
            r5 = move-exception
            B2.w r0 = new B2.w
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: W1.C0157i.O(java.lang.String):W1.u0");
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, W1.w0] */
    public final w0 P() {
        C0173z c0173z = this.f2061h;
        Objects.requireNonNull(c0173z);
        try {
            x0.f fVar = (x0.f) c0173z.f2207b;
            Parcel zzJ = fVar.zzJ(3, fVar.zza());
            float readFloat = zzJ.readFloat();
            zzJ.recycle();
            Double valueOf = Double.valueOf(readFloat);
            C0173z c0173z2 = this.f2061h;
            Objects.requireNonNull(c0173z2);
            try {
                x0.f fVar2 = (x0.f) c0173z2.f2207b;
                Parcel zzJ2 = fVar2.zzJ(2, fVar2.zza());
                float readFloat2 = zzJ2.readFloat();
                zzJ2.recycle();
                Double valueOf2 = Double.valueOf(readFloat2);
                ?? obj = new Object();
                obj.f2197a = valueOf;
                obj.f2198b = valueOf2;
                return obj;
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            }
        } catch (RemoteException e4) {
            throw new RuntimeException(e4);
        }
    }

    public final void Q(String str) {
        C0167t c0167t = (C0167t) this.u.f2183b.get(str);
        if (c0167t != null) {
            C0881n c0881n = (C0881n) c0167t.f2173a.get();
            if (c0881n != null) {
                try {
                    c0881n.f6237a.zzn();
                    return;
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            }
            return;
        }
        throw new C0170w(null, "Invalid markerId", "hideInfoWindow called with invalid markerId");
    }

    public final void R(L l3) {
        C0173z c0173z = this.f2061h;
        if (c0173z != null) {
            C0545i d = AbstractC0644a.d(l3, this.f2070q);
            c0173z.getClass();
            try {
                x0.f fVar = (x0.f) c0173z.f2207b;
                Parcel zza = fVar.zza();
                zzc.zze(zza, (InterfaceC0689a) d.f4759b);
                fVar.zzc(4, zza);
                return;
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            }
        }
        throw new C0170w(null, "GoogleMap uninitialized", "moveCamera called prior to map initialization");
    }

    public final void S(C0157i c0157i) {
        if (this.f2061h == null) {
            Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
            return;
        }
        C0153f c0153f = this.f2074v;
        c0153f.f2017h = c0157i;
        for (Map.Entry entry : c0153f.f2014b.entrySet()) {
            p1.c cVar = (p1.c) entry.getValue();
            C0157i c0157i2 = c0153f.f2017h;
            cVar.f5582m = c0153f;
            C0736h c0736h = cVar.f5576g;
            c0736h.f5651p = c0153f;
            cVar.f5581l = c0157i2;
            c0736h.f5652q = c0157i2;
        }
    }

    public final void T(C0157i c0157i) {
        C0173z c0173z = this.f2061h;
        if (c0173z == null) {
            Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
            return;
        }
        x0.f fVar = (x0.f) c0173z.f2207b;
        try {
            if (c0157i == null) {
                Parcel zza = fVar.zza();
                zzc.zze(zza, null);
                fVar.zzc(96, zza);
            } else {
                BinderC0824i binderC0824i = new BinderC0824i(c0157i, 6);
                Parcel zza2 = fVar.zza();
                zzc.zze(zza2, binderC0824i);
                fVar.zzc(96, zza2);
            }
            x0.f fVar2 = (x0.f) this.f2061h.f2207b;
            try {
                if (c0157i == null) {
                    Parcel zza3 = fVar2.zza();
                    zzc.zze(zza3, null);
                    fVar2.zzc(97, zza3);
                } else {
                    BinderC0824i binderC0824i2 = new BinderC0824i(c0157i, 7);
                    Parcel zza4 = fVar2.zza();
                    zzc.zze(zza4, binderC0824i2);
                    fVar2.zzc(97, zza4);
                }
                x0.f fVar3 = (x0.f) this.f2061h.f2207b;
                try {
                    if (c0157i == null) {
                        Parcel zza5 = fVar3.zza();
                        zzc.zze(zza5, null);
                        fVar3.zzc(99, zza5);
                    } else {
                        BinderC0824i binderC0824i3 = new BinderC0824i(c0157i, 8);
                        Parcel zza6 = fVar3.zza();
                        zzc.zze(zza6, binderC0824i3);
                        fVar3.zzc(99, zza6);
                    }
                    x0.f fVar4 = (x0.f) this.f2061h.f2207b;
                    try {
                        if (c0157i == null) {
                            Parcel zza7 = fVar4.zza();
                            zzc.zze(zza7, null);
                            fVar4.zzc(85, zza7);
                        } else {
                            BinderC0824i binderC0824i4 = new BinderC0824i(c0157i, 4);
                            Parcel zza8 = fVar4.zza();
                            zzc.zze(zza8, binderC0824i4);
                            fVar4.zzc(85, zza8);
                        }
                        x0.f fVar5 = (x0.f) this.f2061h.f2207b;
                        try {
                            if (c0157i == null) {
                                Parcel zza9 = fVar5.zza();
                                zzc.zze(zza9, null);
                                fVar5.zzc(87, zza9);
                            } else {
                                BinderC0824i binderC0824i5 = new BinderC0824i(c0157i, 5);
                                Parcel zza10 = fVar5.zza();
                                zzc.zze(zza10, binderC0824i5);
                                fVar5.zzc(87, zza10);
                            }
                            x0.f fVar6 = (x0.f) this.f2061h.f2207b;
                            try {
                                if (c0157i == null) {
                                    Parcel zza11 = fVar6.zza();
                                    zzc.zze(zza11, null);
                                    fVar6.zzc(89, zza11);
                                } else {
                                    BinderC0824i binderC0824i6 = new BinderC0824i(c0157i, 3);
                                    Parcel zza12 = fVar6.zza();
                                    zzc.zze(zza12, binderC0824i6);
                                    fVar6.zzc(89, zza12);
                                }
                                x0.f fVar7 = (x0.f) this.f2061h.f2207b;
                                try {
                                    if (c0157i == null) {
                                        Parcel zza13 = fVar7.zza();
                                        zzc.zze(zza13, null);
                                        fVar7.zzc(28, zza13);
                                    } else {
                                        BinderC0824i binderC0824i7 = new BinderC0824i(c0157i, 9);
                                        Parcel zza14 = fVar7.zza();
                                        zzc.zze(zza14, binderC0824i7);
                                        fVar7.zzc(28, zza14);
                                    }
                                    x0.f fVar8 = (x0.f) this.f2061h.f2207b;
                                    try {
                                        if (c0157i == null) {
                                            Parcel zza15 = fVar8.zza();
                                            zzc.zze(zza15, null);
                                            fVar8.zzc(29, zza15);
                                        } else {
                                            BinderC0824i binderC0824i8 = new BinderC0824i(c0157i, 0);
                                            Parcel zza16 = fVar8.zza();
                                            zzc.zze(zza16, binderC0824i8);
                                            fVar8.zzc(29, zza16);
                                        }
                                        x0.f fVar9 = (x0.f) this.f2061h.f2207b;
                                        try {
                                            if (c0157i == null) {
                                                Parcel zza17 = fVar9.zza();
                                                zzc.zze(zza17, null);
                                                fVar9.zzc(83, zza17);
                                                return;
                                            }
                                            BinderC0824i binderC0824i9 = new BinderC0824i(c0157i, 2);
                                            Parcel zza18 = fVar9.zza();
                                            zzc.zze(zza18, binderC0824i9);
                                            fVar9.zzc(83, zza18);
                                        } catch (RemoteException e3) {
                                            throw new RuntimeException(e3);
                                        }
                                    } catch (RemoteException e4) {
                                        throw new RuntimeException(e4);
                                    }
                                } catch (RemoteException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        } catch (RemoteException e7) {
                            throw new RuntimeException(e7);
                        }
                    } catch (RemoteException e8) {
                        throw new RuntimeException(e8);
                    }
                } catch (RemoteException e9) {
                    throw new RuntimeException(e9);
                }
            } catch (RemoteException e10) {
                throw new RuntimeException(e10);
            }
        } catch (RemoteException e11) {
            throw new RuntimeException(e11);
        }
    }

    public final void U(List list, List list2, List list3) {
        HashMap hashMap;
        C0149d c0149d = this.f2077y;
        c0149d.a(list);
        Iterator it = list2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = c0149d.f2004a;
            if (!hasNext) {
                break;
            }
            X x3 = (X) it.next();
            C0145b c0145b = (C0145b) hashMap.get(x3.f1977i);
            if (c0145b != null) {
                AbstractC0644a.s(x3, c0145b);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            C0145b c0145b2 = (C0145b) hashMap.remove((String) it2.next());
            if (c0145b2 != null) {
                try {
                    c0145b2.f1987a.f6210a.zzn();
                    c0149d.f2005b.remove(c0145b2.f1988b);
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
    }

    public final void V(List list, List list2) {
        C0153f c0153f = this.f2074v;
        c0153f.a(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            p1.c cVar = (p1.c) c0153f.f2014b.remove((String) it.next());
            if (cVar != null) {
                cVar.f5582m = null;
                C0736h c0736h = cVar.f5576g;
                c0736h.f5651p = null;
                cVar.f5581l = null;
                c0736h.f5652q = null;
                C0726d c0726d = cVar.d;
                ((ReentrantReadWriteLock) c0726d.f1a).writeLock().lock();
                try {
                    c0726d.e();
                    c0726d.c();
                    cVar.a();
                } catch (Throwable th) {
                    c0726d.c();
                    throw th;
                }
            }
        }
    }

    public final void W(List list, List list2, List list3) {
        HashMap hashMap;
        C0163o c0163o = this.f2044B;
        c0163o.a(list);
        Iterator it = list2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = c0163o.f2133a;
            if (!hasNext) {
                break;
            }
            C0148c0 c0148c0 = (C0148c0) it.next();
            C0161m c0161m = (C0161m) hashMap.get(c0148c0.f1993a);
            if (c0161m != null) {
                AbstractC0644a.t(c0148c0, c0161m, c0163o.f2136e, c0163o.f2137f, c0163o.f2138g);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            C0161m c0161m2 = (C0161m) hashMap.get(str);
            if (c0161m2 != null) {
                try {
                    c0161m2.f2116a.f6221a.zzn();
                    hashMap.remove(str);
                    c0163o.f2134b.remove(c0161m2.f2117b);
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
    }

    public final void X(List list, List list2, List list3) {
        HashMap hashMap;
        C0164p c0164p;
        r rVar = this.f2078z;
        rVar.c(list);
        Iterator it = list2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = rVar.f2155b;
            if (!hasNext) {
                break;
            }
            Map map = ((C0150d0) it.next()).f2008a;
            if (map != null && (c0164p = (C0164p) hashMap.get((String) map.get("heatmapId"))) != null) {
                AbstractC0644a.u(map, c0164p);
                C0861A c0861a = c0164p.f2142b;
                c0861a.getClass();
                try {
                    c0861a.f6193a.zzh();
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            C0164p c0164p2 = (C0164p) hashMap.remove(str);
            if (c0164p2 != null) {
                C0861A c0861a2 = c0164p2.f2142b;
                c0861a2.getClass();
                try {
                    c0861a2.f6193a.zzi();
                    hashMap.remove(str);
                } catch (RemoteException e4) {
                    throw new RuntimeException(e4);
                }
            }
        }
    }

    public final boolean Y(String str) {
        C0880m c0880m;
        if (str != null && !str.isEmpty()) {
            c0880m = new C0880m(str);
        } else {
            c0880m = null;
        }
        C0173z c0173z = this.f2061h;
        Objects.requireNonNull(c0173z);
        try {
            x0.f fVar = (x0.f) c0173z.f2207b;
            Parcel zza = fVar.zza();
            zzc.zzd(zza, c0880m);
            Parcel zzJ = fVar.zzJ(91, zza);
            boolean zzf = zzc.zzf(zzJ);
            zzJ.recycle();
            this.f2055N = zzf;
            return zzf;
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final void Z(List list, List list2, List list3) {
        C0169v c0169v = this.u;
        c0169v.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c0169v.a((m0) it.next());
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            m0 m0Var = (m0) it2.next();
            String str = m0Var.f2129l;
            C0166s c0166s = (C0166s) c0169v.f2182a.get(str);
            if (c0166s != null) {
                if (!Objects.equals(m0Var.f2130m, c0166s.f2168b)) {
                    c0169v.c(str);
                    c0169v.a(m0Var);
                } else {
                    AssetManager assetManager = c0169v.f2187g;
                    float f3 = c0169v.f2188h;
                    C0583c c0583c = c0169v.f2189i;
                    AbstractC0644a.w(m0Var, c0166s, assetManager, f3, c0583c);
                    C0167t c0167t = (C0167t) c0169v.f2183b.get(str);
                    if (c0167t != null) {
                        AbstractC0644a.w(m0Var, c0167t, assetManager, f3, c0583c);
                    }
                }
            }
        }
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            c0169v.c((String) it3.next());
        }
    }

    @Override // W1.InterfaceC0159k
    public final void a(int i3) {
        C0173z c0173z = this.f2061h;
        c0173z.getClass();
        try {
            x0.f fVar = (x0.f) c0173z.f2207b;
            Parcel zza = fVar.zza();
            zza.writeInt(i3);
            fVar.zzc(16, zza);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public final void a0() {
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        Context context = this.f2072s;
        if (context.checkPermission("android.permission.ACCESS_FINE_LOCATION", myPid, myUid) != 0 && context.checkPermission("android.permission.ACCESS_COARSE_LOCATION", Process.myPid(), Process.myUid()) != 0) {
            Log.e("GoogleMapController", "Cannot enable MyLocation layer as location permissions are not granted");
            return;
        }
        C0173z c0173z = this.f2061h;
        boolean z3 = this.f2063j;
        c0173z.getClass();
        try {
            x0.f fVar = (x0.f) c0173z.f2207b;
            Parcel zza = fVar.zza();
            int i3 = zzc.zza;
            zza.writeInt(z3 ? 1 : 0);
            fVar.zzc(22, zza);
            D1.i U2 = this.f2061h.U();
            boolean z4 = this.f2064k;
            U2.getClass();
            try {
                C0831c c0831c = (C0831c) U2.f393b;
                Parcel zza2 = c0831c.zza();
                zza2.writeInt(z4 ? 1 : 0);
                c0831c.zzc(3, zza2);
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            }
        } catch (RemoteException e4) {
            throw new RuntimeException(e4);
        }
    }

    @Override // w0.InterfaceC0817b
    public final void b(C0881n c0881n) {
        String a3 = c0881n.a();
        C0169v c0169v = this.u;
        String str = (String) c0169v.f2184c.get(a3);
        if (str != null) {
            T0.U u = new T0.U(7);
            StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onInfoWindowTap");
            C0173z c0173z = c0169v.d;
            sb.append((String) c0173z.f2208c);
            String sb2 = sb.toString();
            new A1.b((Object) ((M1.f) c0173z.f2207b), (Object) sb2, (Object) B.d).h0(new ArrayList(Collections.singletonList(str)), new C0172y(u, sb2, 3));
        }
    }

    public final void b0(List list, List list2, List list3) {
        HashMap hashMap;
        C0149d c0149d = this.f2075w;
        c0149d.b(list);
        Iterator it = list2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = c0149d.f2004a;
            if (!hasNext) {
                break;
            }
            q0 q0Var = (q0) it.next();
            y0 y0Var = (y0) hashMap.get(q0Var.f2145a);
            if (y0Var != null) {
                AbstractC0644a.x(q0Var, y0Var);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            y0 y0Var2 = (y0) hashMap.remove((String) it2.next());
            if (y0Var2 != null) {
                try {
                    y0Var2.f2203a.f6263a.zzo();
                    c0149d.f2005b.remove(y0Var2.f2204b);
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
    }

    @Override // W1.InterfaceC0159k
    public final void c(float f3, float f4, float f5, float f6) {
        C0173z c0173z = this.f2061h;
        if (c0173z != null) {
            float f7 = this.f2070q;
            int i3 = (int) (f4 * f7);
            int i4 = (int) (f3 * f7);
            int i5 = (int) (f6 * f7);
            int i6 = (int) (f5 * f7);
            try {
                x0.f fVar = (x0.f) c0173z.f2207b;
                Parcel zza = fVar.zza();
                zza.writeInt(i3);
                zza.writeInt(i4);
                zza.writeInt(i5);
                zza.writeInt(i6);
                fVar.zzc(39, zza);
                return;
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            }
        }
        ArrayList arrayList = this.f2056O;
        if (arrayList == null) {
            this.f2056O = new ArrayList();
        } else {
            arrayList.clear();
        }
        this.f2056O.add(Float.valueOf(f3));
        this.f2056O.add(Float.valueOf(f4));
        this.f2056O.add(Float.valueOf(f5));
        this.f2056O.add(Float.valueOf(f6));
    }

    public final void c0(List list, List list2, List list3) {
        HashMap hashMap;
        C0 c02 = this.f2076x;
        c02.a(list);
        Iterator it = list2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = c02.f1921a;
            if (!hasNext) {
                break;
            }
            r0 r0Var = (r0) it.next();
            A0 a02 = (A0) hashMap.get(r0Var.f2156a);
            if (a02 != null) {
                AbstractC0644a.y(r0Var, a02, c02.f1925f, c02.f1924e);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            A0 a03 = (A0) hashMap.remove((String) it2.next());
            if (a03 != null) {
                try {
                    a03.f1917a.f6274a.zzp();
                    c02.f1922b.remove(a03.f1918b);
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
    }

    @Override // W1.InterfaceC0159k
    public final void d(boolean z3) {
        this.f2068o = z3;
    }

    public final void d0(List list, List list2, List list3) {
        HashMap hashMap;
        D0 d02;
        A1.b bVar = this.f2043A;
        bVar.E(list);
        Iterator it = list2.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = (HashMap) bVar.f5a;
            if (!hasNext) {
                break;
            }
            v0 v0Var = (v0) it.next();
            D0 d03 = (D0) hashMap.get(v0Var.f2190a);
            if (d03 != null) {
                AbstractC0644a.z(v0Var, d03);
            }
        }
        if (list3 != null) {
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (str != null && (d02 = (D0) hashMap.get(str)) != null) {
                    C0861A c0861a = d02.f1928a;
                    c0861a.getClass();
                    try {
                        c0861a.f6193a.zzi();
                        hashMap.remove(str);
                    } catch (RemoteException e3) {
                        throw new RuntimeException(e3);
                    }
                }
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void e() {
        if (this.f2069p) {
            return;
        }
        C0825j c0825j = this.f2060g.f5915a;
        c0825j.getClass();
        c0825j.b(null, new C0693e(c0825j, 1));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void f(androidx.lifecycle.r rVar) {
        rVar.i().b(this);
        if (this.f2069p) {
            return;
        }
        H();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void g(androidx.lifecycle.r rVar) {
        if (this.f2069p) {
            return;
        }
        this.f2060g.a(null);
    }

    @Override // W1.InterfaceC0159k
    public final void h(LatLngBounds latLngBounds) {
        C0173z c0173z = this.f2061h;
        c0173z.getClass();
        try {
            x0.f fVar = (x0.f) c0173z.f2207b;
            Parcel zza = fVar.zza();
            zzc.zzd(zza, latLngBounds);
            fVar.zzc(95, zza);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0159k
    public final void i(boolean z3) {
        this.f2066m = z3;
    }

    @Override // W1.InterfaceC0159k
    public final void j(boolean z3) {
        if (this.f2064k == z3) {
            return;
        }
        this.f2064k = z3;
        if (this.f2061h != null) {
            a0();
        }
    }

    @Override // W1.InterfaceC0159k
    public final void k(boolean z3) {
        D1.i U2 = this.f2061h.U();
        U2.getClass();
        try {
            C0831c c0831c = (C0831c) U2.f393b;
            Parcel zza = c0831c.zza();
            int i3 = zzc.zza;
            zza.writeInt(z3 ? 1 : 0);
            c0831c.zzc(6, zza);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0159k
    public final void m(boolean z3) {
        if (this.f2063j == z3) {
            return;
        }
        this.f2063j = z3;
        if (this.f2061h != null) {
            a0();
        }
    }

    @Override // W1.InterfaceC0159k
    public final void n(boolean z3) {
        D1.i U2 = this.f2061h.U();
        U2.getClass();
        try {
            C0831c c0831c = (C0831c) U2.f393b;
            Parcel zza = c0831c.zza();
            int i3 = zzc.zza;
            zza.writeInt(z3 ? 1 : 0);
            c0831c.zzc(2, zza);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0159k
    public final void o(boolean z3) {
        D1.i U2 = this.f2061h.U();
        U2.getClass();
        try {
            C0831c c0831c = (C0831c) U2.f393b;
            Parcel zza = c0831c.zza();
            int i3 = zzc.zza;
            zza.writeInt(z3 ? 1 : 0);
            c0831c.zzc(5, zza);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0159k
    public final void p(boolean z3) {
        D1.i U2 = this.f2061h.U();
        U2.getClass();
        try {
            C0831c c0831c = (C0831c) U2.f393b;
            Parcel zza = c0831c.zza();
            int i3 = zzc.zza;
            zza.writeInt(z3 ? 1 : 0);
            c0831c.zzc(18, zza);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0159k
    public final void q(String str) {
        if (this.f2061h == null) {
            this.M = str;
        } else {
            Y(str);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void r(androidx.lifecycle.r rVar) {
        if (this.f2069p) {
            return;
        }
        C0825j c0825j = this.f2060g.f5915a;
        c0825j.getClass();
        c0825j.b(null, new C0693e(c0825j, 1));
    }

    @Override // W1.InterfaceC0159k
    public final void s(boolean z3) {
        this.f2062i = z3;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void t(androidx.lifecycle.r rVar) {
        if (this.f2069p) {
            return;
        }
        C0825j c0825j = this.f2060g.f5915a;
        t.c cVar = c0825j.f5928a;
        if (cVar != null) {
            try {
                x0.g gVar = (x0.g) cVar.f5664b;
                gVar.zzc(13, gVar.zza());
                return;
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            }
        }
        while (!c0825j.f5930c.isEmpty() && ((InterfaceC0694f) c0825j.f5930c.getLast()).a() >= 4) {
            c0825j.f5930c.removeLast();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void u(androidx.lifecycle.r rVar) {
        if (this.f2069p) {
            return;
        }
        C0825j c0825j = this.f2060g.f5915a;
        c0825j.getClass();
        c0825j.b(null, new C0693e(c0825j, 0));
    }

    @Override // w0.InterfaceC0820e
    public final void v(C0881n c0881n) {
        String a3 = c0881n.a();
        LatLng b3 = c0881n.b();
        C0169v c0169v = this.u;
        String str = (String) c0169v.f2184c.get(a3);
        if (str != null) {
            g0 C3 = AbstractC0644a.C(b3);
            T0.U u = new T0.U(7);
            StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDragStart");
            C0173z c0173z = c0169v.d;
            sb.append((String) c0173z.f2208c);
            String sb2 = sb.toString();
            new A1.b((Object) ((M1.f) c0173z.f2207b), (Object) sb2, (Object) B.d).h0(new ArrayList(Arrays.asList(str, C3)), new C0172y(u, sb2, 9));
        }
    }

    @Override // w0.InterfaceC0820e
    public final void w(C0881n c0881n) {
        String a3 = c0881n.a();
        LatLng b3 = c0881n.b();
        C0169v c0169v = this.u;
        String str = (String) c0169v.f2184c.get(a3);
        if (str != null) {
            g0 C3 = AbstractC0644a.C(b3);
            T0.U u = new T0.U(7);
            StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onMarkerDragEnd");
            C0173z c0173z = c0169v.d;
            sb.append((String) c0173z.f2208c);
            String sb2 = sb.toString();
            new A1.b((Object) ((M1.f) c0173z.f2207b), (Object) sb2, (Object) B.d).h0(new ArrayList(Arrays.asList(str, C3)), new C0172y(u, sb2, 0));
        }
    }

    @Override // W1.InterfaceC0159k
    public final void x(boolean z3) {
        D1.i U2 = this.f2061h.U();
        U2.getClass();
        try {
            C0831c c0831c = (C0831c) U2.f393b;
            Parcel zza = c0831c.zza();
            int i3 = zzc.zza;
            zza.writeInt(z3 ? 1 : 0);
            c0831c.zzc(4, zza);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // W1.InterfaceC0159k
    public final void y(boolean z3) {
        this.d.f4214m = Boolean.valueOf(z3);
    }

    @Override // W1.InterfaceC0159k
    public final void z(boolean z3) {
        if (this.f2065l == z3) {
            return;
        }
        this.f2065l = z3;
        C0173z c0173z = this.f2061h;
        if (c0173z != null) {
            D1.i U2 = c0173z.U();
            U2.getClass();
            try {
                C0831c c0831c = (C0831c) U2.f393b;
                Parcel zza = c0831c.zza();
                int i3 = zzc.zza;
                zza.writeInt(z3 ? 1 : 0);
                c0831c.zzc(1, zza);
            } catch (RemoteException e3) {
                throw new RuntimeException(e3);
            }
        }
    }
}
