package w0;

import Q1.x;
import T0.U;
import W1.A0;
import W1.B;
import W1.C0;
import W1.C0145b;
import W1.C0149d;
import W1.C0153f;
import W1.C0157i;
import W1.C0163o;
import W1.C0169v;
import W1.C0172y;
import W1.C0173z;
import W1.J;
import W1.TextureView$SurfaceTextureListenerC0156h;
import W1.g0;
import W1.m0;
import W1.r;
import W1.y0;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.TextureView;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.maps.zza;
import com.google.android.gms.internal.maps.zzaf;
import com.google.android.gms.internal.maps.zzag;
import com.google.android.gms.internal.maps.zzai;
import com.google.android.gms.internal.maps.zzaj;
import com.google.android.gms.internal.maps.zzb;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.internal.maps.zzk;
import com.google.android.gms.internal.maps.zzl;
import com.google.android.gms.internal.maps.zzq;
import com.google.android.gms.internal.maps.zzr;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n0.AbstractC0644a;
import n1.H0;
import s1.C0739a;
/* renamed from: w0.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0824i extends zzb {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5926a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0157i f5927b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0824i(C0157i c0157i, int i3) {
        super("com.google.android.gms.maps.internal.IOnMapLongClickListener");
        this.f5926a = i3;
        switch (i3) {
            case 1:
                this.f5927b = c0157i;
                super("com.google.android.gms.maps.internal.IOnMapReadyCallback");
                return;
            case 2:
                this.f5927b = c0157i;
                super("com.google.android.gms.maps.internal.IOnGroundOverlayClickListener");
                return;
            case 3:
                this.f5927b = c0157i;
                super("com.google.android.gms.maps.internal.IOnCircleClickListener");
                return;
            case 4:
                this.f5927b = c0157i;
                super("com.google.android.gms.maps.internal.IOnPolygonClickListener");
                return;
            case 5:
                this.f5927b = c0157i;
                super("com.google.android.gms.maps.internal.IOnPolylineClickListener");
                return;
            case 6:
                this.f5927b = c0157i;
                super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener");
                return;
            case 7:
                this.f5927b = c0157i;
                super("com.google.android.gms.maps.internal.IOnCameraMoveListener");
                return;
            case 8:
                this.f5927b = c0157i;
                super("com.google.android.gms.maps.internal.IOnCameraIdleListener");
                return;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                this.f5927b = c0157i;
                super("com.google.android.gms.maps.internal.IOnMapClickListener");
                return;
            default:
                this.f5927b = c0157i;
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.maps.zzb
    public final boolean zza(int i3, Parcel parcel, Parcel parcel2, int i4) {
        x0.f fVar;
        switch (this.f5926a) {
            case 0:
                if (i3 == 1) {
                    zzc.zzc(parcel);
                    C0157i c0157i = this.f5927b;
                    c0157i.getClass();
                    g0 C3 = AbstractC0644a.C((LatLng) zzc.zza(parcel, LatLng.CREATOR));
                    U u = new U(7);
                    StringBuilder sb = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onLongPress");
                    C0173z c0173z = c0157i.f2058b;
                    sb.append((String) c0173z.f2208c);
                    String sb2 = sb.toString();
                    new A1.b((Object) ((M1.f) c0173z.f2207b), (Object) sb2, (Object) B.d).h0(new ArrayList(Collections.singletonList(C3)), new C0172y(u, sb2, 6));
                    parcel2.writeNoException();
                    return true;
                }
                return false;
            case 1:
                if (i3 != 1) {
                    return false;
                }
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    fVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                    if (queryLocalInterface instanceof x0.f) {
                        fVar = (x0.f) queryLocalInterface;
                    } else {
                        fVar = new zza(readStrongBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate");
                    }
                }
                zzc.zzc(parcel);
                C0173z c0173z2 = new C0173z(fVar);
                C0157i c0157i2 = this.f5927b;
                c0157i2.f2061h = c0173z2;
                boolean z3 = c0157i2.f2066m;
                try {
                    x0.f fVar2 = (x0.f) c0173z2.f2207b;
                    Parcel zza = fVar2.zza();
                    zza.writeInt(z3 ? 1 : 0);
                    Parcel zzJ = fVar2.zzJ(20, zza);
                    zzc.zzf(zzJ);
                    zzJ.recycle();
                    c0157i2.f2061h.j0(c0157i2.f2067n);
                    C0173z c0173z3 = c0157i2.f2061h;
                    boolean z4 = c0157i2.f2068o;
                    c0173z3.getClass();
                    try {
                        x0.f fVar3 = (x0.f) c0173z3.f2207b;
                        Parcel zza2 = fVar3.zza();
                        zza2.writeInt(z4 ? 1 : 0);
                        fVar3.zzc(41, zza2);
                        C0821f c0821f = c0157i2.f2060g;
                        if (c0821f != null) {
                            TextureView J3 = C0157i.J(c0821f);
                            if (J3 == null) {
                                Log.i("GoogleMapController", "No TextureView found. Likely using the LEGACY renderer.");
                            } else {
                                Log.i("GoogleMapController", "Installing custom TextureView driven invalidator.");
                                J3.setSurfaceTextureListener(new TextureView$SurfaceTextureListenerC0156h(J3.getSurfaceTextureListener(), c0157i2.f2060g));
                            }
                        }
                        x xVar = c0157i2.f2071r;
                        if (xVar != null) {
                            xVar.d();
                            c0157i2.f2071r = null;
                        }
                        c0157i2.T(c0157i2);
                        r rVar = new r(c0173z2);
                        c0157i2.f2045C = rVar;
                        c0157i2.f2046D = new C0739a(rVar);
                        c0157i2.a0();
                        C0739a c0739a = c0157i2.f2046D;
                        C0169v c0169v = c0157i2.u;
                        c0169v.f2185e = c0739a;
                        r rVar2 = c0157i2.f2045C;
                        C0153f c0153f = c0157i2.f2074v;
                        c0153f.d = rVar2;
                        c0153f.f2016g = c0173z2;
                        C0149d c0149d = c0157i2.f2075w;
                        c0149d.f2007e = c0173z2;
                        C0 c02 = c0157i2.f2076x;
                        c02.d = c0173z2;
                        C0149d c0149d2 = c0157i2.f2077y;
                        c0149d2.f2007e = c0173z2;
                        r rVar3 = c0157i2.f2078z;
                        rVar3.f2154a = c0173z2;
                        A1.b bVar = c0157i2.f2043A;
                        bVar.f7c = c0173z2;
                        C0163o c0163o = c0157i2.f2044B;
                        c0163o.d = c0173z2;
                        if (c0157i2.f2061h == null) {
                            Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
                        } else {
                            c0739a.f5659e = c0157i2;
                            c0739a.f5660f = c0157i2;
                            c0739a.f5658c = c0157i2;
                        }
                        c0157i2.S(c0157i2);
                        if (c0157i2.f2061h == null) {
                            Log.v("GoogleMapController", "Controller was disposed before GoogleMap was ready.");
                        } else {
                            c0153f.f2018i = c0157i2;
                        }
                        List list = c0157i2.f2048F;
                        if (list != null) {
                            c0153f.a(list);
                        }
                        List<m0> list2 = c0157i2.f2047E;
                        if (list2 != null) {
                            c0169v.getClass();
                            for (m0 m0Var : list2) {
                                c0169v.a(m0Var);
                            }
                        }
                        List list3 = c0157i2.f2049G;
                        if (list3 != null) {
                            c0149d.b(list3);
                        }
                        List list4 = c0157i2.f2050H;
                        if (list4 != null) {
                            c02.a(list4);
                        }
                        List list5 = c0157i2.f2051I;
                        if (list5 != null) {
                            c0149d2.a(list5);
                        }
                        List list6 = c0157i2.f2052J;
                        if (list6 != null) {
                            rVar3.c(list6);
                        }
                        List list7 = c0157i2.f2053K;
                        if (list7 != null) {
                            bVar.E(list7);
                        }
                        List list8 = c0157i2.f2054L;
                        if (list8 != null) {
                            c0163o.a(list8);
                        }
                        ArrayList arrayList = c0157i2.f2056O;
                        if (arrayList != null && arrayList.size() == 4) {
                            c0157i2.c(((Float) c0157i2.f2056O.get(0)).floatValue(), ((Float) c0157i2.f2056O.get(1)).floatValue(), ((Float) c0157i2.f2056O.get(2)).floatValue(), ((Float) c0157i2.f2056O.get(3)).floatValue());
                        }
                        String str = c0157i2.M;
                        if (str != null) {
                            c0157i2.Y(str);
                            c0157i2.M = null;
                        }
                        parcel2.writeNoException();
                        return true;
                    } catch (RemoteException e3) {
                        throw new RuntimeException(e3);
                    }
                } catch (RemoteException e4) {
                    throw new RuntimeException(e4);
                }
            case 2:
                if (i3 == 1) {
                    zzr zzb = zzq.zzb(parcel.readStrongBinder());
                    zzc.zzc(parcel);
                    F.h(zzb);
                    C0157i c0157i3 = this.f5927b;
                    c0157i3.getClass();
                    try {
                        String zzm = zzb.zzm();
                        C0163o c0163o2 = c0157i3.f2044B;
                        String str2 = (String) c0163o2.f2134b.get(zzm);
                        if (str2 != null) {
                            U u3 = new U(7);
                            StringBuilder sb3 = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onGroundOverlayTap");
                            C0173z c0173z4 = c0163o2.f2135c;
                            sb3.append((String) c0173z4.f2208c);
                            String sb4 = sb3.toString();
                            new A1.b((Object) ((M1.f) c0173z4.f2207b), (Object) sb4, (Object) B.d).h0(new ArrayList(Collections.singletonList(str2)), new C0172y(u3, sb4, 4));
                        }
                        parcel2.writeNoException();
                        return true;
                    } catch (RemoteException e5) {
                        throw new RuntimeException(e5);
                    }
                }
                return false;
            case 3:
                if (i3 == 1) {
                    zzl zzb2 = zzk.zzb(parcel.readStrongBinder());
                    zzc.zzc(parcel);
                    F.h(zzb2);
                    C0157i c0157i4 = this.f5927b;
                    c0157i4.getClass();
                    try {
                        String zzl = zzb2.zzl();
                        C0149d c0149d3 = c0157i4.f2077y;
                        String str3 = (String) c0149d3.f2005b.get(zzl);
                        if (str3 != null) {
                            U u4 = new U(7);
                            StringBuilder sb5 = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCircleTap");
                            C0173z c0173z5 = c0149d3.f2006c;
                            sb5.append((String) c0173z5.f2208c);
                            String sb6 = sb5.toString();
                            new A1.b((Object) ((M1.f) c0173z5.f2207b), (Object) sb6, (Object) B.d).h0(new ArrayList(Collections.singletonList(str3)), new C0172y(u4, sb6, 2));
                            C0145b c0145b = (C0145b) c0149d3.f2004a.get(str3);
                        }
                        parcel2.writeNoException();
                        return true;
                    } catch (RemoteException e6) {
                        throw new RuntimeException(e6);
                    }
                }
                return false;
            case 4:
                if (i3 == 1) {
                    zzag zzb3 = zzaf.zzb(parcel.readStrongBinder());
                    zzc.zzc(parcel);
                    F.h(zzb3);
                    C0157i c0157i5 = this.f5927b;
                    c0157i5.getClass();
                    try {
                        String zzk = zzb3.zzk();
                        C0149d c0149d4 = c0157i5.f2075w;
                        String str4 = (String) c0149d4.f2005b.get(zzk);
                        if (str4 != null) {
                            U u5 = new U(7);
                            StringBuilder sb7 = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onPolygonTap");
                            C0173z c0173z6 = c0149d4.f2006c;
                            sb7.append((String) c0173z6.f2208c);
                            String sb8 = sb7.toString();
                            new A1.b((Object) ((M1.f) c0173z6.f2207b), (Object) sb8, (Object) B.d).h0(new ArrayList(Collections.singletonList(str4)), new C0172y(u5, sb8, 14));
                            y0 y0Var = (y0) c0149d4.f2004a.get(str4);
                        }
                        parcel2.writeNoException();
                        return true;
                    } catch (RemoteException e7) {
                        throw new RuntimeException(e7);
                    }
                }
                return false;
            case 5:
                if (i3 == 1) {
                    zzaj zzb4 = zzai.zzb(parcel.readStrongBinder());
                    zzc.zzc(parcel);
                    F.h(zzb4);
                    C0157i c0157i6 = this.f5927b;
                    c0157i6.getClass();
                    try {
                        String zzl2 = zzb4.zzl();
                        C0 c03 = c0157i6.f2076x;
                        String str5 = (String) c03.f1922b.get(zzl2);
                        if (str5 != null) {
                            U u6 = new U(7);
                            StringBuilder sb9 = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onPolylineTap");
                            C0173z c0173z7 = c03.f1923c;
                            sb9.append((String) c0173z7.f2208c);
                            String sb10 = sb9.toString();
                            new A1.b((Object) ((M1.f) c0173z7.f2207b), (Object) sb10, (Object) B.d).h0(new ArrayList(Collections.singletonList(str5)), new C0172y(u6, sb10, 7));
                            A0 a02 = (A0) c03.f1921a.get(str5);
                        }
                        parcel2.writeNoException();
                        return true;
                    } catch (RemoteException e8) {
                        throw new RuntimeException(e8);
                    }
                }
                return false;
            case 6:
                if (i3 == 1) {
                    parcel.readInt();
                    zzc.zzc(parcel);
                    U u7 = new U(7);
                    StringBuilder sb11 = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraMoveStarted");
                    C0173z c0173z8 = this.f5927b.f2058b;
                    sb11.append((String) c0173z8.f2208c);
                    String sb12 = sb11.toString();
                    new A1.b((Object) ((M1.f) c0173z8.f2207b), (Object) sb12, (Object) B.d).h0(null, new C0172y(u7, sb12, 10));
                    parcel2.writeNoException();
                    return true;
                }
                return false;
            case 7:
                if (i3 == 1) {
                    C0157i c0157i7 = this.f5927b;
                    if (c0157i7.f2062i) {
                        J c3 = AbstractC0644a.c(c0157i7.f2061h.R());
                        U u8 = new U(7);
                        StringBuilder sb13 = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onCameraMove");
                        C0173z c0173z9 = c0157i7.f2058b;
                        sb13.append((String) c0173z9.f2208c);
                        String sb14 = sb13.toString();
                        new A1.b((Object) ((M1.f) c0173z9.f2207b), (Object) sb14, (Object) B.d).h0(new ArrayList(Collections.singletonList(c3)), new C0172y(u8, sb14, 8));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                return false;
            case 8:
                if (i3 == 1) {
                    this.f5927b.F();
                    parcel2.writeNoException();
                    return true;
                }
                return false;
            default:
                if (i3 == 1) {
                    zzc.zzc(parcel);
                    C0157i c0157i8 = this.f5927b;
                    c0157i8.getClass();
                    g0 C4 = AbstractC0644a.C((LatLng) zzc.zza(parcel, LatLng.CREATOR));
                    U u9 = new U(7);
                    StringBuilder sb15 = new StringBuilder("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onTap");
                    C0173z c0173z10 = c0157i8.f2058b;
                    sb15.append((String) c0173z10.f2208c);
                    String sb16 = sb15.toString();
                    new A1.b((Object) ((M1.f) c0173z10.f2207b), (Object) sb16, (Object) B.d).h0(new ArrayList(Collections.singletonList(C4)), new C0172y(u9, sb16, 11));
                    parcel2.writeNoException();
                    return true;
                }
                return false;
        }
    }
}
