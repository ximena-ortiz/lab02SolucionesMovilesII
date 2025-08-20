package W1;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import n0.AbstractC0644a;
import n1.H0;
import w0.BinderC0823h;
import x0.C0831c;
import y0.C0861A;
import y0.C0881n;
/* renamed from: W1.x  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0171x implements M1.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2199a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0157i f2200b;

    public /* synthetic */ C0171x(C0157i c0157i, int i3) {
        this.f2199a = i3;
        this.f2200b = c0157i;
    }

    @Override // M1.b
    public final void e(Object obj, B.d dVar) {
        C0173z c0173z;
        C0173z c0173z2;
        C0167t c0167t;
        C0167t c0167t2;
        boolean zzH;
        C0173z c0173z3;
        D1.i U2;
        D1.i U3;
        D1.i U4;
        switch (this.f2199a) {
            case 0:
                Q1.x xVar = new Q1.x(new ArrayList(), dVar, 27);
                C0157i c0157i = this.f2200b;
                if (c0157i.f2061h == null) {
                    c0157i.f2071r = xVar;
                    return;
                } else {
                    xVar.d();
                    return;
                }
            case 1:
                C0157i c0157i2 = this.f2200b;
                ArrayList arrayList = new ArrayList();
                try {
                    arrayList.add(0, Boolean.valueOf(c0157i2.Y((String) ((ArrayList) obj).get(0))));
                } catch (Throwable th) {
                    arrayList = n1.C.B(th);
                }
                dVar.b(arrayList);
                return;
            case 2:
                C0157i c0157i3 = this.f2200b;
                ArrayList arrayList2 = new ArrayList();
                j0 j0Var = (j0) ((ArrayList) obj).get(0);
                try {
                    c0157i3.getClass();
                    AbstractC0644a.v(j0Var, c0157i3);
                    arrayList2.add(0, null);
                } catch (Throwable th2) {
                    arrayList2 = n1.C.B(th2);
                }
                dVar.b(arrayList2);
                return;
            case 3:
                C0157i c0157i4 = this.f2200b;
                ArrayList arrayList3 = new ArrayList();
                try {
                    arrayList3.add(0, Boolean.valueOf(c0157i4.f2055N));
                } catch (Throwable th3) {
                    arrayList3 = n1.C.B(th3);
                }
                dVar.b(arrayList3);
                return;
            case 4:
                C0157i c0157i5 = this.f2200b;
                ArrayList arrayList4 = new ArrayList();
                String str = (String) ((ArrayList) obj).get(0);
                try {
                    A1.b bVar = c0157i5.f2043A;
                    if (str == null) {
                        bVar.getClass();
                    } else {
                        D0 d02 = (D0) ((HashMap) bVar.f5a).get(str);
                        if (d02 != null) {
                            C0861A c0861a = d02.f1928a;
                            c0861a.getClass();
                            try {
                                c0861a.f6193a.zzh();
                            } catch (RemoteException e3) {
                                throw new RuntimeException(e3);
                            }
                        }
                    }
                    arrayList4.add(0, null);
                } catch (Throwable th4) {
                    arrayList4 = n1.C.B(th4);
                }
                dVar.b(arrayList4);
                return;
            case 5:
                Q1.x xVar2 = new Q1.x(new ArrayList(), dVar, 28);
                C0173z c0173z4 = this.f2200b.f2061h;
                if (c0173z4 == null) {
                    xVar2.b(new C0170w(null, "GoogleMap uninitialized", "takeSnapshot"));
                    return;
                }
                R1.d dVar2 = new R1.d(xVar2, 8);
                try {
                    x0.f fVar = (x0.f) c0173z4.f2207b;
                    BinderC0823h binderC0823h = new BinderC0823h(dVar2);
                    Parcel zza = fVar.zza();
                    zzc.zze(zza, binderC0823h);
                    zzc.zze(zza, null);
                    fVar.zzc(38, zza);
                    return;
                } catch (RemoteException e4) {
                    throw new RuntimeException(e4);
                }
            case 6:
                C0157i c0157i6 = this.f2200b;
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = (ArrayList) obj;
                try {
                    c0157i6.U((List) arrayList6.get(0), (List) arrayList6.get(1), (List) arrayList6.get(2));
                    arrayList5.add(0, null);
                } catch (Throwable th5) {
                    arrayList5 = n1.C.B(th5);
                }
                dVar.b(arrayList5);
                return;
            case 7:
                C0157i c0157i7 = this.f2200b;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = (ArrayList) obj;
                try {
                    c0157i7.X((List) arrayList8.get(0), (List) arrayList8.get(1), (List) arrayList8.get(2));
                    arrayList7.add(0, null);
                } catch (Throwable th6) {
                    arrayList7 = n1.C.B(th6);
                }
                dVar.b(arrayList7);
                return;
            case 8:
                C0157i c0157i8 = this.f2200b;
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = (ArrayList) obj;
                try {
                    c0157i8.V((List) arrayList10.get(0), (List) arrayList10.get(1));
                    arrayList9.add(0, null);
                } catch (Throwable th7) {
                    arrayList9 = n1.C.B(th7);
                }
                dVar.b(arrayList9);
                return;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                C0157i c0157i9 = this.f2200b;
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = (ArrayList) obj;
                try {
                    c0157i9.Z((List) arrayList12.get(0), (List) arrayList12.get(1), (List) arrayList12.get(2));
                    arrayList11.add(0, null);
                } catch (Throwable th8) {
                    arrayList11 = n1.C.B(th8);
                }
                dVar.b(arrayList11);
                return;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                C0157i c0157i10 = this.f2200b;
                ArrayList arrayList13 = new ArrayList();
                ArrayList arrayList14 = (ArrayList) obj;
                try {
                    c0157i10.b0((List) arrayList14.get(0), (List) arrayList14.get(1), (List) arrayList14.get(2));
                    arrayList13.add(0, null);
                } catch (Throwable th9) {
                    arrayList13 = n1.C.B(th9);
                }
                dVar.b(arrayList13);
                return;
            case 11:
                C0157i c0157i11 = this.f2200b;
                ArrayList arrayList15 = new ArrayList();
                try {
                    arrayList15.add(0, c0157i11.N((g0) ((ArrayList) obj).get(0)));
                } catch (Throwable th10) {
                    arrayList15 = n1.C.B(th10);
                }
                dVar.b(arrayList15);
                return;
            case n1.A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                C0157i c0157i12 = this.f2200b;
                ArrayList arrayList16 = new ArrayList();
                ArrayList arrayList17 = (ArrayList) obj;
                try {
                    c0157i12.c0((List) arrayList17.get(0), (List) arrayList17.get(1), (List) arrayList17.get(2));
                    arrayList16.add(0, null);
                } catch (Throwable th11) {
                    arrayList16 = n1.C.B(th11);
                }
                dVar.b(arrayList16);
                return;
            case 13:
                C0157i c0157i13 = this.f2200b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = (ArrayList) obj;
                try {
                    c0157i13.d0((List) arrayList19.get(0), (List) arrayList19.get(1), (List) arrayList19.get(2));
                    arrayList18.add(0, null);
                } catch (Throwable th12) {
                    arrayList18 = n1.C.B(th12);
                }
                dVar.b(arrayList18);
                return;
            case 14:
                C0157i c0157i14 = this.f2200b;
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = (ArrayList) obj;
                try {
                    c0157i14.W((List) arrayList21.get(0), (List) arrayList21.get(1), (List) arrayList21.get(2));
                    arrayList20.add(0, null);
                } catch (Throwable th13) {
                    arrayList20 = n1.C.B(th13);
                }
                dVar.b(arrayList20);
                return;
            case 15:
                C0157i c0157i15 = this.f2200b;
                ArrayList arrayList22 = new ArrayList();
                try {
                    arrayList22.add(0, c0157i15.M((p0) ((ArrayList) obj).get(0)));
                } catch (Throwable th14) {
                    arrayList22 = n1.C.B(th14);
                }
                dVar.b(arrayList22);
                return;
            case 16:
                C0157i c0157i16 = this.f2200b;
                ArrayList arrayList23 = new ArrayList();
                try {
                    c0173z = c0157i16.f2061h;
                } catch (Throwable th15) {
                    arrayList23 = n1.C.B(th15);
                }
                if (c0173z != null) {
                    arrayList23.add(0, AbstractC0644a.A(c0173z.S().p().f6202e));
                    dVar.b(arrayList23);
                    return;
                }
                throw new C0170w(null, "GoogleMap uninitialized", "getVisibleRegion called prior to map initialization");
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                C0157i c0157i17 = this.f2200b;
                ArrayList arrayList24 = new ArrayList();
                try {
                    c0157i17.R((L) ((ArrayList) obj).get(0));
                    arrayList24.add(0, null);
                } catch (Throwable th16) {
                    arrayList24 = n1.C.B(th16);
                }
                dVar.b(arrayList24);
                return;
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                C0157i c0157i18 = this.f2200b;
                ArrayList arrayList25 = new ArrayList();
                ArrayList arrayList26 = (ArrayList) obj;
                try {
                    c0157i18.G((L) arrayList26.get(0), (Long) arrayList26.get(1));
                    arrayList25.add(0, null);
                } catch (Throwable th17) {
                    arrayList25 = n1.C.B(th17);
                }
                dVar.b(arrayList25);
                return;
            case 19:
                C0157i c0157i19 = this.f2200b;
                ArrayList arrayList27 = new ArrayList();
                try {
                } catch (Throwable th18) {
                    arrayList27 = n1.C.B(th18);
                }
                if (c0157i19.f2061h != null) {
                    arrayList27.add(0, Double.valueOf(c0173z2.R().f4223b));
                    dVar.b(arrayList27);
                    return;
                }
                throw new C0170w(null, "GoogleMap uninitialized", "getZoomLevel called prior to map initialization");
            case 20:
                C0157i c0157i20 = this.f2200b;
                ArrayList arrayList28 = new ArrayList();
                try {
                    c0167t = (C0167t) c0157i20.u.f2183b.get((String) ((ArrayList) obj).get(0));
                } catch (Throwable th19) {
                    arrayList28 = n1.C.B(th19);
                }
                if (c0167t != null) {
                    C0881n c0881n = (C0881n) c0167t.f2173a.get();
                    if (c0881n != null) {
                        try {
                            c0881n.f6237a.zzD();
                        } catch (RemoteException e5) {
                            throw new RuntimeException(e5);
                        }
                    }
                    arrayList28.add(0, null);
                    dVar.b(arrayList28);
                    return;
                }
                throw new C0170w(null, "Invalid markerId", "showInfoWindow called with invalid markerId");
            case 21:
                C0157i c0157i21 = this.f2200b;
                ArrayList arrayList29 = new ArrayList();
                try {
                    c0157i21.Q((String) ((ArrayList) obj).get(0));
                    arrayList29.add(0, null);
                } catch (Throwable th20) {
                    arrayList29 = n1.C.B(th20);
                }
                dVar.b(arrayList29);
                return;
            case 22:
                C0157i c0157i22 = this.f2200b;
                ArrayList arrayList30 = new ArrayList();
                try {
                    c0167t2 = (C0167t) c0157i22.u.f2183b.get((String) ((ArrayList) obj).get(0));
                } catch (Throwable th21) {
                    arrayList30 = n1.C.B(th21);
                }
                if (c0167t2 != null) {
                    C0881n c0881n2 = (C0881n) c0167t2.f2173a.get();
                    if (c0881n2 == null) {
                        zzH = false;
                    } else {
                        try {
                            zzH = c0881n2.f6237a.zzH();
                        } catch (RemoteException e6) {
                            throw new RuntimeException(e6);
                        }
                    }
                    arrayList30.add(0, Boolean.valueOf(zzH));
                    dVar.b(arrayList30);
                    return;
                }
                throw new C0170w(null, "Invalid markerId", "isInfoWindowShown called with invalid markerId");
            case 23:
                C0157i c0157i23 = this.f2200b;
                ArrayList arrayList31 = new ArrayList();
                try {
                    c0173z3 = c0157i23.f2061h;
                    Objects.requireNonNull(c0173z3);
                } catch (Throwable th22) {
                    arrayList31 = n1.C.B(th22);
                }
                try {
                    x0.f fVar2 = (x0.f) c0173z3.f2207b;
                    Parcel zzJ = fVar2.zzJ(40, fVar2.zza());
                    boolean zzf = zzc.zzf(zzJ);
                    zzJ.recycle();
                    arrayList31.add(0, Boolean.valueOf(zzf));
                    dVar.b(arrayList31);
                    return;
                } catch (RemoteException e7) {
                    throw new RuntimeException(e7);
                }
            case 24:
                C0157i c0157i24 = this.f2200b;
                ArrayList arrayList32 = new ArrayList();
                try {
                    C0173z c0173z5 = c0157i24.f2061h;
                    Objects.requireNonNull(c0173z5);
                    D1.i U5 = c0173z5.U();
                    U5.getClass();
                    try {
                        C0831c c0831c = (C0831c) U5.f393b;
                        Parcel zzJ2 = c0831c.zzJ(14, c0831c.zza());
                        boolean zzf2 = zzc.zzf(zzJ2);
                        zzJ2.recycle();
                        arrayList32.add(0, Boolean.valueOf(zzf2));
                    } catch (RemoteException e8) {
                        throw new RuntimeException(e8);
                    }
                } catch (Throwable th23) {
                    arrayList32 = n1.C.B(th23);
                }
                dVar.b(arrayList32);
                return;
            case 25:
                C0157i c0157i25 = this.f2200b;
                ArrayList arrayList33 = new ArrayList();
                try {
                    C0173z c0173z6 = c0157i25.f2061h;
                    Objects.requireNonNull(c0173z6);
                    D1.i U6 = c0173z6.U();
                    U6.getClass();
                    try {
                        C0831c c0831c2 = (C0831c) U6.f393b;
                        Parcel zzJ3 = c0831c2.zzJ(13, c0831c2.zza());
                        boolean zzf3 = zzc.zzf(zzJ3);
                        zzJ3.recycle();
                        arrayList33.add(0, Boolean.valueOf(zzf3));
                    } catch (RemoteException e9) {
                        throw new RuntimeException(e9);
                    }
                } catch (Throwable th24) {
                    arrayList33 = n1.C.B(th24);
                }
                dVar.b(arrayList33);
                return;
            case 26:
                C0157i c0157i26 = this.f2200b;
                ArrayList arrayList34 = new ArrayList();
                try {
                    C0173z c0173z7 = c0157i26.f2061h;
                    Objects.requireNonNull(c0173z7);
                    U2 = c0173z7.U();
                    U2.getClass();
                } catch (Throwable th25) {
                    arrayList34 = n1.C.B(th25);
                }
                try {
                    C0831c c0831c3 = (C0831c) U2.f393b;
                    Parcel zzJ4 = c0831c3.zzJ(10, c0831c3.zza());
                    boolean zzf4 = zzc.zzf(zzJ4);
                    zzJ4.recycle();
                    arrayList34.add(0, Boolean.valueOf(zzf4));
                    dVar.b(arrayList34);
                    return;
                } catch (RemoteException e10) {
                    throw new RuntimeException(e10);
                }
            case 27:
                C0157i c0157i27 = this.f2200b;
                ArrayList arrayList35 = new ArrayList();
                try {
                    arrayList35.add(0, c0157i27.d.f4214m);
                } catch (Throwable th26) {
                    arrayList35 = n1.C.B(th26);
                }
                dVar.b(arrayList35);
                return;
            case 28:
                C0157i c0157i28 = this.f2200b;
                ArrayList arrayList36 = new ArrayList();
                try {
                    C0173z c0173z8 = c0157i28.f2061h;
                    Objects.requireNonNull(c0173z8);
                    U3 = c0173z8.U();
                    U3.getClass();
                } catch (Throwable th27) {
                    arrayList36 = n1.C.B(th27);
                }
                try {
                    C0831c c0831c4 = (C0831c) U3.f393b;
                    Parcel zzJ5 = c0831c4.zzJ(19, c0831c4.zza());
                    boolean zzf5 = zzc.zzf(zzJ5);
                    zzJ5.recycle();
                    arrayList36.add(0, Boolean.valueOf(zzf5));
                    dVar.b(arrayList36);
                    return;
                } catch (RemoteException e11) {
                    throw new RuntimeException(e11);
                }
            default:
                C0157i c0157i29 = this.f2200b;
                ArrayList arrayList37 = new ArrayList();
                try {
                    C0173z c0173z9 = c0157i29.f2061h;
                    Objects.requireNonNull(c0173z9);
                    U4 = c0173z9.U();
                    U4.getClass();
                } catch (Throwable th28) {
                    arrayList37 = n1.C.B(th28);
                }
                try {
                    C0831c c0831c5 = (C0831c) U4.f393b;
                    Parcel zzJ6 = c0831c5.zzJ(11, c0831c5.zza());
                    boolean zzf6 = zzc.zzf(zzJ6);
                    zzJ6.recycle();
                    arrayList37.add(0, Boolean.valueOf(zzf6));
                    dVar.b(arrayList37);
                    return;
                } catch (RemoteException e12) {
                    throw new RuntimeException(e12);
                }
        }
    }
}
