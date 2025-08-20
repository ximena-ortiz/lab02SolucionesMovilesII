package W0;

import W1.C0157i;
import W1.C0171x;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.recaptcha.internal.zzln;
import java.util.ArrayList;
import java.util.Objects;
import n0.AbstractC0644a;
import n1.A0;
import n1.H0;
import o0.BinderC0690b;
import o0.InterfaceC0689a;
import x0.C0831c;
import y.V;
/* loaded from: classes.dex */
public abstract /* synthetic */ class z {
    public static /* synthetic */ int a(int i3) {
        if (i3 != 1) {
            if (i3 == 2) {
                return -1;
            }
            throw null;
        }
        return 1;
    }

    public static /* synthetic */ int b(int i3) {
        switch (i3) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 8;
            case 5:
                return 16;
            case 6:
                return 32;
            case 7:
                return 64;
            case 8:
                return 128;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return 256;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return 512;
            case 11:
                return 1024;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return 2048;
            case 13:
                return 4096;
            case 14:
                return 8192;
            case 15:
                return 16384;
            case 16:
                return 32768;
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return 65536;
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return 131072;
            case 19:
                return 262144;
            case 20:
                return 524288;
            case 21:
                return 1048576;
            case 22:
                return 2097152;
            case 23:
                return 4194304;
            case 24:
                return 8388608;
            case 25:
                return 16777216;
            case 26:
                return 33554432;
            case 27:
                return 67108864;
            case 28:
                return 134217728;
            case 29:
                return 268435456;
            default:
                throw null;
        }
    }

    public static int c(int i3, int i4, int i5) {
        return zzln.zzA(i3) + i4 + i5;
    }

    public static int d(int i3, int i4, int i5, int i6) {
        return ((i3 * i4) / i5) + i6;
    }

    public static String e(String str, int i3, String str2) {
        return str + i3 + str2;
    }

    public static String f(String str, String str2) {
        return str + str2;
    }

    public static String g(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String h(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static InterfaceC0689a i(Parcel parcel) {
        InterfaceC0689a a3 = BinderC0690b.a(parcel.readStrongBinder());
        parcel.recycle();
        return a3;
    }

    public static /* synthetic */ void j(int i3, String str) {
        if (i3 != 0) {
            return;
        }
        throw new NullPointerException(String.valueOf(str));
    }

    public static /* synthetic */ void k(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static String l(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static /* synthetic */ void m(int i3, String str) {
        if (i3 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = kotlin.jvm.internal.i.class.getName();
            int i4 = 0;
            while (!stackTrace[i4].getClassName().equals(name)) {
                i4++;
            }
            while (stackTrace[i4].getClassName().equals(name)) {
                i4++;
            }
            StackTraceElement stackTraceElement = stackTrace[i4];
            String className = stackTraceElement.getClassName();
            String methodName = stackTraceElement.getMethodName();
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + str);
            kotlin.jvm.internal.i.f(nullPointerException, kotlin.jvm.internal.i.class.getName());
            throw nullPointerException;
        }
    }

    public static void n(M1.f fVar, String str, C0157i c0157i) {
        String concat;
        if (str.isEmpty()) {
            concat = "";
        } else {
            concat = ".".concat(str);
        }
        String e3 = V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.waitForMap", concat);
        W1.B b3 = W1.B.d;
        A1.b bVar = new A1.b((Object) fVar, (Object) e3, (Object) b3);
        if (c0157i != null) {
            bVar.i0(new C0171x(c0157i, 0));
        } else {
            bVar.i0(null);
        }
        A1.b bVar2 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateMapConfiguration", concat), (Object) b3);
        if (c0157i != null) {
            bVar2.i0(new C0171x(c0157i, 2));
        } else {
            bVar2.i0(null);
        }
        A1.b bVar3 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateCircles", concat), (Object) b3);
        if (c0157i != null) {
            bVar3.i0(new C0171x(c0157i, 6));
        } else {
            bVar3.i0(null);
        }
        A1.b bVar4 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateHeatmaps", concat), (Object) b3);
        if (c0157i != null) {
            bVar4.i0(new C0171x(c0157i, 7));
        } else {
            bVar4.i0(null);
        }
        A1.b bVar5 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateClusterManagers", concat), (Object) b3);
        if (c0157i != null) {
            bVar5.i0(new C0171x(c0157i, 8));
        } else {
            bVar5.i0(null);
        }
        A1.b bVar6 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateMarkers", concat), (Object) b3);
        if (c0157i != null) {
            bVar6.i0(new C0171x(c0157i, 9));
        } else {
            bVar6.i0(null);
        }
        A1.b bVar7 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updatePolygons", concat), (Object) b3);
        if (c0157i != null) {
            bVar7.i0(new C0171x(c0157i, 10));
        } else {
            bVar7.i0(null);
        }
        A1.b bVar8 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updatePolylines", concat), (Object) b3);
        if (c0157i != null) {
            bVar8.i0(new C0171x(c0157i, 12));
        } else {
            bVar8.i0(null);
        }
        A1.b bVar9 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateTileOverlays", concat), (Object) b3);
        if (c0157i != null) {
            bVar9.i0(new C0171x(c0157i, 13));
        } else {
            bVar9.i0(null);
        }
        A1.b bVar10 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateGroundOverlays", concat), (Object) b3);
        if (c0157i != null) {
            bVar10.i0(new C0171x(c0157i, 14));
        } else {
            bVar10.i0(null);
        }
        A1.b bVar11 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getScreenCoordinate", concat), (Object) b3);
        if (c0157i != null) {
            bVar11.i0(new C0171x(c0157i, 11));
        } else {
            bVar11.i0(null);
        }
        A1.b bVar12 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getLatLng", concat), (Object) b3);
        if (c0157i != null) {
            bVar12.i0(new C0171x(c0157i, 15));
        } else {
            bVar12.i0(null);
        }
        A1.b bVar13 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getVisibleRegion", concat), (Object) b3);
        if (c0157i != null) {
            bVar13.i0(new C0171x(c0157i, 16));
        } else {
            bVar13.i0(null);
        }
        A1.b bVar14 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.moveCamera", concat), (Object) b3);
        if (c0157i != null) {
            bVar14.i0(new C0171x(c0157i, 17));
        } else {
            bVar14.i0(null);
        }
        A1.b bVar15 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.animateCamera", concat), (Object) b3);
        if (c0157i != null) {
            bVar15.i0(new C0171x(c0157i, 18));
        } else {
            bVar15.i0(null);
        }
        A1.b bVar16 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getZoomLevel", concat), (Object) b3);
        if (c0157i != null) {
            bVar16.i0(new C0171x(c0157i, 19));
        } else {
            bVar16.i0(null);
        }
        A1.b bVar17 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.showInfoWindow", concat), (Object) b3);
        if (c0157i != null) {
            bVar17.i0(new C0171x(c0157i, 20));
        } else {
            bVar17.i0(null);
        }
        A1.b bVar18 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.hideInfoWindow", concat), (Object) b3);
        if (c0157i != null) {
            bVar18.i0(new C0171x(c0157i, 21));
        } else {
            bVar18.i0(null);
        }
        A1.b bVar19 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.isInfoWindowShown", concat), (Object) b3);
        if (c0157i != null) {
            bVar19.i0(new C0171x(c0157i, 22));
        } else {
            bVar19.i0(null);
        }
        A1.b bVar20 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.setStyle", concat), (Object) b3);
        if (c0157i != null) {
            bVar20.i0(new C0171x(c0157i, 1));
        } else {
            bVar20.i0(null);
        }
        A1.b bVar21 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.didLastStyleSucceed", concat), (Object) b3);
        if (c0157i != null) {
            bVar21.i0(new C0171x(c0157i, 3));
        } else {
            bVar21.i0(null);
        }
        A1.b bVar22 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.clearTileCache", concat), (Object) b3);
        if (c0157i != null) {
            bVar22.i0(new C0171x(c0157i, 4));
        } else {
            bVar22.i0(null);
        }
        A1.b bVar23 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.takeSnapshot", concat), (Object) b3);
        if (c0157i != null) {
            bVar23.i0(new C0171x(c0157i, 5));
        } else {
            bVar23.i0(null);
        }
    }

    public static void o(M1.f fVar, String str, final C0157i c0157i) {
        String concat;
        if (str.isEmpty()) {
            concat = "";
        } else {
            concat = ".".concat(str);
        }
        String e3 = V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areBuildingsEnabled", concat);
        W1.B b3 = W1.B.d;
        A1.b bVar = new A1.b((Object) fVar, (Object) e3, (Object) b3);
        if (c0157i != null) {
            bVar.i0(new C0171x(c0157i, 23));
        } else {
            bVar.i0(null);
        }
        A1.b bVar2 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areRotateGesturesEnabled", concat), (Object) b3);
        if (c0157i != null) {
            bVar2.i0(new M1.b() { // from class: W1.A
                @Override // M1.b
                public final void e(Object obj, B.d dVar) {
                    C0173z c0173z;
                    D1.i U2;
                    D1.i U3;
                    switch (r2) {
                        case 0:
                            C0157i c0157i2 = c0157i;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0173z = c0157i2.f2061h;
                                Objects.requireNonNull(c0173z);
                            } catch (Throwable th) {
                                arrayList = n1.C.B(th);
                            }
                            try {
                                x0.f fVar2 = (x0.f) c0173z.f2207b;
                                Parcel zzJ = fVar2.zzJ(17, fVar2.zza());
                                boolean zzf = zzc.zzf(zzJ);
                                zzJ.recycle();
                                arrayList.add(0, Boolean.valueOf(zzf));
                                dVar.b(arrayList);
                                return;
                            } catch (RemoteException e4) {
                                throw new RuntimeException(e4);
                            }
                        case 1:
                            C0157i c0157i3 = c0157i;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c0157i3.O((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = n1.C.B(th2);
                            }
                            dVar.b(arrayList2);
                            return;
                        case 2:
                            C0157i c0157i4 = c0157i;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c0157i4.L((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = n1.C.B(th3);
                            }
                            dVar.b(arrayList3);
                            return;
                        case 3:
                            C0157i c0157i5 = c0157i;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0157i5.P());
                            } catch (Throwable th4) {
                                arrayList4 = n1.C.B(th4);
                            }
                            dVar.b(arrayList4);
                            return;
                        case 4:
                            C0157i c0157i6 = c0157i;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c0157i6.K((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = n1.C.B(th5);
                            }
                            dVar.b(arrayList5);
                            return;
                        case 5:
                            C0157i c0157i7 = c0157i;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                C0173z c0173z2 = c0157i7.f2061h;
                                Objects.requireNonNull(c0173z2);
                                arrayList6.add(0, AbstractC0644a.c(c0173z2.R()));
                            } catch (Throwable th6) {
                                arrayList6 = n1.C.B(th6);
                            }
                            dVar.b(arrayList6);
                            return;
                        case 6:
                            C0157i c0157i8 = c0157i;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                C0173z c0173z3 = c0157i8.f2061h;
                                Objects.requireNonNull(c0173z3);
                                D1.i U4 = c0173z3.U();
                                U4.getClass();
                                try {
                                    C0831c c0831c = (C0831c) U4.f393b;
                                    Parcel zzJ2 = c0831c.zzJ(15, c0831c.zza());
                                    boolean zzf2 = zzc.zzf(zzJ2);
                                    zzJ2.recycle();
                                    arrayList7.add(0, Boolean.valueOf(zzf2));
                                } catch (RemoteException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = n1.C.B(th7);
                            }
                            dVar.b(arrayList7);
                            return;
                        case 7:
                            C0157i c0157i9 = c0157i;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                C0173z c0173z4 = c0157i9.f2061h;
                                Objects.requireNonNull(c0173z4);
                                U2 = c0173z4.U();
                                U2.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = n1.C.B(th8);
                            }
                            try {
                                C0831c c0831c2 = (C0831c) U2.f393b;
                                Parcel zzJ3 = c0831c2.zzJ(9, c0831c2.zza());
                                boolean zzf3 = zzc.zzf(zzJ3);
                                zzJ3.recycle();
                                arrayList8.add(0, Boolean.valueOf(zzf3));
                                dVar.b(arrayList8);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        default:
                            C0157i c0157i10 = c0157i;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0173z c0173z5 = c0157i10.f2061h;
                                Objects.requireNonNull(c0173z5);
                                U3 = c0173z5.U();
                                U3.getClass();
                            } catch (Throwable th9) {
                                arrayList9 = n1.C.B(th9);
                            }
                            try {
                                C0831c c0831c3 = (C0831c) U3.f393b;
                                Parcel zzJ4 = c0831c3.zzJ(12, c0831c3.zza());
                                boolean zzf4 = zzc.zzf(zzJ4);
                                zzJ4.recycle();
                                arrayList9.add(0, Boolean.valueOf(zzf4));
                                dVar.b(arrayList9);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                    }
                }
            });
        } else {
            bVar2.i0(null);
        }
        A1.b bVar3 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areZoomControlsEnabled", concat), (Object) b3);
        if (c0157i != null) {
            bVar3.i0(new M1.b() { // from class: W1.A
                @Override // M1.b
                public final void e(Object obj, B.d dVar) {
                    C0173z c0173z;
                    D1.i U2;
                    D1.i U3;
                    switch (r2) {
                        case 0:
                            C0157i c0157i2 = c0157i;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0173z = c0157i2.f2061h;
                                Objects.requireNonNull(c0173z);
                            } catch (Throwable th) {
                                arrayList = n1.C.B(th);
                            }
                            try {
                                x0.f fVar2 = (x0.f) c0173z.f2207b;
                                Parcel zzJ = fVar2.zzJ(17, fVar2.zza());
                                boolean zzf = zzc.zzf(zzJ);
                                zzJ.recycle();
                                arrayList.add(0, Boolean.valueOf(zzf));
                                dVar.b(arrayList);
                                return;
                            } catch (RemoteException e4) {
                                throw new RuntimeException(e4);
                            }
                        case 1:
                            C0157i c0157i3 = c0157i;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c0157i3.O((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = n1.C.B(th2);
                            }
                            dVar.b(arrayList2);
                            return;
                        case 2:
                            C0157i c0157i4 = c0157i;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c0157i4.L((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = n1.C.B(th3);
                            }
                            dVar.b(arrayList3);
                            return;
                        case 3:
                            C0157i c0157i5 = c0157i;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0157i5.P());
                            } catch (Throwable th4) {
                                arrayList4 = n1.C.B(th4);
                            }
                            dVar.b(arrayList4);
                            return;
                        case 4:
                            C0157i c0157i6 = c0157i;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c0157i6.K((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = n1.C.B(th5);
                            }
                            dVar.b(arrayList5);
                            return;
                        case 5:
                            C0157i c0157i7 = c0157i;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                C0173z c0173z2 = c0157i7.f2061h;
                                Objects.requireNonNull(c0173z2);
                                arrayList6.add(0, AbstractC0644a.c(c0173z2.R()));
                            } catch (Throwable th6) {
                                arrayList6 = n1.C.B(th6);
                            }
                            dVar.b(arrayList6);
                            return;
                        case 6:
                            C0157i c0157i8 = c0157i;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                C0173z c0173z3 = c0157i8.f2061h;
                                Objects.requireNonNull(c0173z3);
                                D1.i U4 = c0173z3.U();
                                U4.getClass();
                                try {
                                    C0831c c0831c = (C0831c) U4.f393b;
                                    Parcel zzJ2 = c0831c.zzJ(15, c0831c.zza());
                                    boolean zzf2 = zzc.zzf(zzJ2);
                                    zzJ2.recycle();
                                    arrayList7.add(0, Boolean.valueOf(zzf2));
                                } catch (RemoteException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = n1.C.B(th7);
                            }
                            dVar.b(arrayList7);
                            return;
                        case 7:
                            C0157i c0157i9 = c0157i;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                C0173z c0173z4 = c0157i9.f2061h;
                                Objects.requireNonNull(c0173z4);
                                U2 = c0173z4.U();
                                U2.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = n1.C.B(th8);
                            }
                            try {
                                C0831c c0831c2 = (C0831c) U2.f393b;
                                Parcel zzJ3 = c0831c2.zzJ(9, c0831c2.zza());
                                boolean zzf3 = zzc.zzf(zzJ3);
                                zzJ3.recycle();
                                arrayList8.add(0, Boolean.valueOf(zzf3));
                                dVar.b(arrayList8);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        default:
                            C0157i c0157i10 = c0157i;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0173z c0173z5 = c0157i10.f2061h;
                                Objects.requireNonNull(c0173z5);
                                U3 = c0173z5.U();
                                U3.getClass();
                            } catch (Throwable th9) {
                                arrayList9 = n1.C.B(th9);
                            }
                            try {
                                C0831c c0831c3 = (C0831c) U3.f393b;
                                Parcel zzJ4 = c0831c3.zzJ(12, c0831c3.zza());
                                boolean zzf4 = zzc.zzf(zzJ4);
                                zzJ4.recycle();
                                arrayList9.add(0, Boolean.valueOf(zzf4));
                                dVar.b(arrayList9);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                    }
                }
            });
        } else {
            bVar3.i0(null);
        }
        A1.b bVar4 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areScrollGesturesEnabled", concat), (Object) b3);
        if (c0157i != null) {
            bVar4.i0(new M1.b() { // from class: W1.A
                @Override // M1.b
                public final void e(Object obj, B.d dVar) {
                    C0173z c0173z;
                    D1.i U2;
                    D1.i U3;
                    switch (r2) {
                        case 0:
                            C0157i c0157i2 = c0157i;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0173z = c0157i2.f2061h;
                                Objects.requireNonNull(c0173z);
                            } catch (Throwable th) {
                                arrayList = n1.C.B(th);
                            }
                            try {
                                x0.f fVar2 = (x0.f) c0173z.f2207b;
                                Parcel zzJ = fVar2.zzJ(17, fVar2.zza());
                                boolean zzf = zzc.zzf(zzJ);
                                zzJ.recycle();
                                arrayList.add(0, Boolean.valueOf(zzf));
                                dVar.b(arrayList);
                                return;
                            } catch (RemoteException e4) {
                                throw new RuntimeException(e4);
                            }
                        case 1:
                            C0157i c0157i3 = c0157i;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c0157i3.O((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = n1.C.B(th2);
                            }
                            dVar.b(arrayList2);
                            return;
                        case 2:
                            C0157i c0157i4 = c0157i;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c0157i4.L((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = n1.C.B(th3);
                            }
                            dVar.b(arrayList3);
                            return;
                        case 3:
                            C0157i c0157i5 = c0157i;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0157i5.P());
                            } catch (Throwable th4) {
                                arrayList4 = n1.C.B(th4);
                            }
                            dVar.b(arrayList4);
                            return;
                        case 4:
                            C0157i c0157i6 = c0157i;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c0157i6.K((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = n1.C.B(th5);
                            }
                            dVar.b(arrayList5);
                            return;
                        case 5:
                            C0157i c0157i7 = c0157i;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                C0173z c0173z2 = c0157i7.f2061h;
                                Objects.requireNonNull(c0173z2);
                                arrayList6.add(0, AbstractC0644a.c(c0173z2.R()));
                            } catch (Throwable th6) {
                                arrayList6 = n1.C.B(th6);
                            }
                            dVar.b(arrayList6);
                            return;
                        case 6:
                            C0157i c0157i8 = c0157i;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                C0173z c0173z3 = c0157i8.f2061h;
                                Objects.requireNonNull(c0173z3);
                                D1.i U4 = c0173z3.U();
                                U4.getClass();
                                try {
                                    C0831c c0831c = (C0831c) U4.f393b;
                                    Parcel zzJ2 = c0831c.zzJ(15, c0831c.zza());
                                    boolean zzf2 = zzc.zzf(zzJ2);
                                    zzJ2.recycle();
                                    arrayList7.add(0, Boolean.valueOf(zzf2));
                                } catch (RemoteException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = n1.C.B(th7);
                            }
                            dVar.b(arrayList7);
                            return;
                        case 7:
                            C0157i c0157i9 = c0157i;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                C0173z c0173z4 = c0157i9.f2061h;
                                Objects.requireNonNull(c0173z4);
                                U2 = c0173z4.U();
                                U2.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = n1.C.B(th8);
                            }
                            try {
                                C0831c c0831c2 = (C0831c) U2.f393b;
                                Parcel zzJ3 = c0831c2.zzJ(9, c0831c2.zza());
                                boolean zzf3 = zzc.zzf(zzJ3);
                                zzJ3.recycle();
                                arrayList8.add(0, Boolean.valueOf(zzf3));
                                dVar.b(arrayList8);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        default:
                            C0157i c0157i10 = c0157i;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0173z c0173z5 = c0157i10.f2061h;
                                Objects.requireNonNull(c0173z5);
                                U3 = c0173z5.U();
                                U3.getClass();
                            } catch (Throwable th9) {
                                arrayList9 = n1.C.B(th9);
                            }
                            try {
                                C0831c c0831c3 = (C0831c) U3.f393b;
                                Parcel zzJ4 = c0831c3.zzJ(12, c0831c3.zza());
                                boolean zzf4 = zzc.zzf(zzJ4);
                                zzJ4.recycle();
                                arrayList9.add(0, Boolean.valueOf(zzf4));
                                dVar.b(arrayList9);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                    }
                }
            });
        } else {
            bVar4.i0(null);
        }
        A1.b bVar5 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areTiltGesturesEnabled", concat), (Object) b3);
        if (c0157i != null) {
            bVar5.i0(new C0171x(c0157i, 24));
        } else {
            bVar5.i0(null);
        }
        A1.b bVar6 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areZoomGesturesEnabled", concat), (Object) b3);
        if (c0157i != null) {
            bVar6.i0(new C0171x(c0157i, 25));
        } else {
            bVar6.i0(null);
        }
        A1.b bVar7 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isCompassEnabled", concat), (Object) b3);
        if (c0157i != null) {
            bVar7.i0(new C0171x(c0157i, 26));
        } else {
            bVar7.i0(null);
        }
        A1.b bVar8 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isLiteModeEnabled", concat), (Object) b3);
        if (c0157i != null) {
            bVar8.i0(new C0171x(c0157i, 27));
        } else {
            bVar8.i0(null);
        }
        A1.b bVar9 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isMapToolbarEnabled", concat), (Object) b3);
        if (c0157i != null) {
            bVar9.i0(new C0171x(c0157i, 28));
        } else {
            bVar9.i0(null);
        }
        A1.b bVar10 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isMyLocationButtonEnabled", concat), (Object) b3);
        if (c0157i != null) {
            bVar10.i0(new C0171x(c0157i, 29));
        } else {
            bVar10.i0(null);
        }
        A1.b bVar11 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isTrafficEnabled", concat), (Object) b3);
        if (c0157i != null) {
            bVar11.i0(new M1.b() { // from class: W1.A
                @Override // M1.b
                public final void e(Object obj, B.d dVar) {
                    C0173z c0173z;
                    D1.i U2;
                    D1.i U3;
                    switch (r2) {
                        case 0:
                            C0157i c0157i2 = c0157i;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0173z = c0157i2.f2061h;
                                Objects.requireNonNull(c0173z);
                            } catch (Throwable th) {
                                arrayList = n1.C.B(th);
                            }
                            try {
                                x0.f fVar2 = (x0.f) c0173z.f2207b;
                                Parcel zzJ = fVar2.zzJ(17, fVar2.zza());
                                boolean zzf = zzc.zzf(zzJ);
                                zzJ.recycle();
                                arrayList.add(0, Boolean.valueOf(zzf));
                                dVar.b(arrayList);
                                return;
                            } catch (RemoteException e4) {
                                throw new RuntimeException(e4);
                            }
                        case 1:
                            C0157i c0157i3 = c0157i;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c0157i3.O((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = n1.C.B(th2);
                            }
                            dVar.b(arrayList2);
                            return;
                        case 2:
                            C0157i c0157i4 = c0157i;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c0157i4.L((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = n1.C.B(th3);
                            }
                            dVar.b(arrayList3);
                            return;
                        case 3:
                            C0157i c0157i5 = c0157i;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0157i5.P());
                            } catch (Throwable th4) {
                                arrayList4 = n1.C.B(th4);
                            }
                            dVar.b(arrayList4);
                            return;
                        case 4:
                            C0157i c0157i6 = c0157i;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c0157i6.K((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = n1.C.B(th5);
                            }
                            dVar.b(arrayList5);
                            return;
                        case 5:
                            C0157i c0157i7 = c0157i;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                C0173z c0173z2 = c0157i7.f2061h;
                                Objects.requireNonNull(c0173z2);
                                arrayList6.add(0, AbstractC0644a.c(c0173z2.R()));
                            } catch (Throwable th6) {
                                arrayList6 = n1.C.B(th6);
                            }
                            dVar.b(arrayList6);
                            return;
                        case 6:
                            C0157i c0157i8 = c0157i;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                C0173z c0173z3 = c0157i8.f2061h;
                                Objects.requireNonNull(c0173z3);
                                D1.i U4 = c0173z3.U();
                                U4.getClass();
                                try {
                                    C0831c c0831c = (C0831c) U4.f393b;
                                    Parcel zzJ2 = c0831c.zzJ(15, c0831c.zza());
                                    boolean zzf2 = zzc.zzf(zzJ2);
                                    zzJ2.recycle();
                                    arrayList7.add(0, Boolean.valueOf(zzf2));
                                } catch (RemoteException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = n1.C.B(th7);
                            }
                            dVar.b(arrayList7);
                            return;
                        case 7:
                            C0157i c0157i9 = c0157i;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                C0173z c0173z4 = c0157i9.f2061h;
                                Objects.requireNonNull(c0173z4);
                                U2 = c0173z4.U();
                                U2.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = n1.C.B(th8);
                            }
                            try {
                                C0831c c0831c2 = (C0831c) U2.f393b;
                                Parcel zzJ3 = c0831c2.zzJ(9, c0831c2.zza());
                                boolean zzf3 = zzc.zzf(zzJ3);
                                zzJ3.recycle();
                                arrayList8.add(0, Boolean.valueOf(zzf3));
                                dVar.b(arrayList8);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        default:
                            C0157i c0157i10 = c0157i;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0173z c0173z5 = c0157i10.f2061h;
                                Objects.requireNonNull(c0173z5);
                                U3 = c0173z5.U();
                                U3.getClass();
                            } catch (Throwable th9) {
                                arrayList9 = n1.C.B(th9);
                            }
                            try {
                                C0831c c0831c3 = (C0831c) U3.f393b;
                                Parcel zzJ4 = c0831c3.zzJ(12, c0831c3.zza());
                                boolean zzf4 = zzc.zzf(zzJ4);
                                zzJ4.recycle();
                                arrayList9.add(0, Boolean.valueOf(zzf4));
                                dVar.b(arrayList9);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                    }
                }
            });
        } else {
            bVar11.i0(null);
        }
        A1.b bVar12 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getTileOverlayInfo", concat), (Object) b3);
        if (c0157i != null) {
            bVar12.i0(new M1.b() { // from class: W1.A
                @Override // M1.b
                public final void e(Object obj, B.d dVar) {
                    C0173z c0173z;
                    D1.i U2;
                    D1.i U3;
                    switch (r2) {
                        case 0:
                            C0157i c0157i2 = c0157i;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0173z = c0157i2.f2061h;
                                Objects.requireNonNull(c0173z);
                            } catch (Throwable th) {
                                arrayList = n1.C.B(th);
                            }
                            try {
                                x0.f fVar2 = (x0.f) c0173z.f2207b;
                                Parcel zzJ = fVar2.zzJ(17, fVar2.zza());
                                boolean zzf = zzc.zzf(zzJ);
                                zzJ.recycle();
                                arrayList.add(0, Boolean.valueOf(zzf));
                                dVar.b(arrayList);
                                return;
                            } catch (RemoteException e4) {
                                throw new RuntimeException(e4);
                            }
                        case 1:
                            C0157i c0157i3 = c0157i;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c0157i3.O((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = n1.C.B(th2);
                            }
                            dVar.b(arrayList2);
                            return;
                        case 2:
                            C0157i c0157i4 = c0157i;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c0157i4.L((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = n1.C.B(th3);
                            }
                            dVar.b(arrayList3);
                            return;
                        case 3:
                            C0157i c0157i5 = c0157i;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0157i5.P());
                            } catch (Throwable th4) {
                                arrayList4 = n1.C.B(th4);
                            }
                            dVar.b(arrayList4);
                            return;
                        case 4:
                            C0157i c0157i6 = c0157i;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c0157i6.K((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = n1.C.B(th5);
                            }
                            dVar.b(arrayList5);
                            return;
                        case 5:
                            C0157i c0157i7 = c0157i;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                C0173z c0173z2 = c0157i7.f2061h;
                                Objects.requireNonNull(c0173z2);
                                arrayList6.add(0, AbstractC0644a.c(c0173z2.R()));
                            } catch (Throwable th6) {
                                arrayList6 = n1.C.B(th6);
                            }
                            dVar.b(arrayList6);
                            return;
                        case 6:
                            C0157i c0157i8 = c0157i;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                C0173z c0173z3 = c0157i8.f2061h;
                                Objects.requireNonNull(c0173z3);
                                D1.i U4 = c0173z3.U();
                                U4.getClass();
                                try {
                                    C0831c c0831c = (C0831c) U4.f393b;
                                    Parcel zzJ2 = c0831c.zzJ(15, c0831c.zza());
                                    boolean zzf2 = zzc.zzf(zzJ2);
                                    zzJ2.recycle();
                                    arrayList7.add(0, Boolean.valueOf(zzf2));
                                } catch (RemoteException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = n1.C.B(th7);
                            }
                            dVar.b(arrayList7);
                            return;
                        case 7:
                            C0157i c0157i9 = c0157i;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                C0173z c0173z4 = c0157i9.f2061h;
                                Objects.requireNonNull(c0173z4);
                                U2 = c0173z4.U();
                                U2.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = n1.C.B(th8);
                            }
                            try {
                                C0831c c0831c2 = (C0831c) U2.f393b;
                                Parcel zzJ3 = c0831c2.zzJ(9, c0831c2.zza());
                                boolean zzf3 = zzc.zzf(zzJ3);
                                zzJ3.recycle();
                                arrayList8.add(0, Boolean.valueOf(zzf3));
                                dVar.b(arrayList8);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        default:
                            C0157i c0157i10 = c0157i;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0173z c0173z5 = c0157i10.f2061h;
                                Objects.requireNonNull(c0173z5);
                                U3 = c0173z5.U();
                                U3.getClass();
                            } catch (Throwable th9) {
                                arrayList9 = n1.C.B(th9);
                            }
                            try {
                                C0831c c0831c3 = (C0831c) U3.f393b;
                                Parcel zzJ4 = c0831c3.zzJ(12, c0831c3.zza());
                                boolean zzf4 = zzc.zzf(zzJ4);
                                zzJ4.recycle();
                                arrayList9.add(0, Boolean.valueOf(zzf4));
                                dVar.b(arrayList9);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                    }
                }
            });
        } else {
            bVar12.i0(null);
        }
        A1.b bVar13 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getGroundOverlayInfo", concat), (Object) b3);
        if (c0157i != null) {
            bVar13.i0(new M1.b() { // from class: W1.A
                @Override // M1.b
                public final void e(Object obj, B.d dVar) {
                    C0173z c0173z;
                    D1.i U2;
                    D1.i U3;
                    switch (r2) {
                        case 0:
                            C0157i c0157i2 = c0157i;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0173z = c0157i2.f2061h;
                                Objects.requireNonNull(c0173z);
                            } catch (Throwable th) {
                                arrayList = n1.C.B(th);
                            }
                            try {
                                x0.f fVar2 = (x0.f) c0173z.f2207b;
                                Parcel zzJ = fVar2.zzJ(17, fVar2.zza());
                                boolean zzf = zzc.zzf(zzJ);
                                zzJ.recycle();
                                arrayList.add(0, Boolean.valueOf(zzf));
                                dVar.b(arrayList);
                                return;
                            } catch (RemoteException e4) {
                                throw new RuntimeException(e4);
                            }
                        case 1:
                            C0157i c0157i3 = c0157i;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c0157i3.O((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = n1.C.B(th2);
                            }
                            dVar.b(arrayList2);
                            return;
                        case 2:
                            C0157i c0157i4 = c0157i;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c0157i4.L((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = n1.C.B(th3);
                            }
                            dVar.b(arrayList3);
                            return;
                        case 3:
                            C0157i c0157i5 = c0157i;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0157i5.P());
                            } catch (Throwable th4) {
                                arrayList4 = n1.C.B(th4);
                            }
                            dVar.b(arrayList4);
                            return;
                        case 4:
                            C0157i c0157i6 = c0157i;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c0157i6.K((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = n1.C.B(th5);
                            }
                            dVar.b(arrayList5);
                            return;
                        case 5:
                            C0157i c0157i7 = c0157i;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                C0173z c0173z2 = c0157i7.f2061h;
                                Objects.requireNonNull(c0173z2);
                                arrayList6.add(0, AbstractC0644a.c(c0173z2.R()));
                            } catch (Throwable th6) {
                                arrayList6 = n1.C.B(th6);
                            }
                            dVar.b(arrayList6);
                            return;
                        case 6:
                            C0157i c0157i8 = c0157i;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                C0173z c0173z3 = c0157i8.f2061h;
                                Objects.requireNonNull(c0173z3);
                                D1.i U4 = c0173z3.U();
                                U4.getClass();
                                try {
                                    C0831c c0831c = (C0831c) U4.f393b;
                                    Parcel zzJ2 = c0831c.zzJ(15, c0831c.zza());
                                    boolean zzf2 = zzc.zzf(zzJ2);
                                    zzJ2.recycle();
                                    arrayList7.add(0, Boolean.valueOf(zzf2));
                                } catch (RemoteException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = n1.C.B(th7);
                            }
                            dVar.b(arrayList7);
                            return;
                        case 7:
                            C0157i c0157i9 = c0157i;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                C0173z c0173z4 = c0157i9.f2061h;
                                Objects.requireNonNull(c0173z4);
                                U2 = c0173z4.U();
                                U2.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = n1.C.B(th8);
                            }
                            try {
                                C0831c c0831c2 = (C0831c) U2.f393b;
                                Parcel zzJ3 = c0831c2.zzJ(9, c0831c2.zza());
                                boolean zzf3 = zzc.zzf(zzJ3);
                                zzJ3.recycle();
                                arrayList8.add(0, Boolean.valueOf(zzf3));
                                dVar.b(arrayList8);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        default:
                            C0157i c0157i10 = c0157i;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0173z c0173z5 = c0157i10.f2061h;
                                Objects.requireNonNull(c0173z5);
                                U3 = c0173z5.U();
                                U3.getClass();
                            } catch (Throwable th9) {
                                arrayList9 = n1.C.B(th9);
                            }
                            try {
                                C0831c c0831c3 = (C0831c) U3.f393b;
                                Parcel zzJ4 = c0831c3.zzJ(12, c0831c3.zza());
                                boolean zzf4 = zzc.zzf(zzJ4);
                                zzJ4.recycle();
                                arrayList9.add(0, Boolean.valueOf(zzf4));
                                dVar.b(arrayList9);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                    }
                }
            });
        } else {
            bVar13.i0(null);
        }
        A1.b bVar14 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getZoomRange", concat), (Object) b3);
        if (c0157i != null) {
            bVar14.i0(new M1.b() { // from class: W1.A
                @Override // M1.b
                public final void e(Object obj, B.d dVar) {
                    C0173z c0173z;
                    D1.i U2;
                    D1.i U3;
                    switch (r2) {
                        case 0:
                            C0157i c0157i2 = c0157i;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0173z = c0157i2.f2061h;
                                Objects.requireNonNull(c0173z);
                            } catch (Throwable th) {
                                arrayList = n1.C.B(th);
                            }
                            try {
                                x0.f fVar2 = (x0.f) c0173z.f2207b;
                                Parcel zzJ = fVar2.zzJ(17, fVar2.zza());
                                boolean zzf = zzc.zzf(zzJ);
                                zzJ.recycle();
                                arrayList.add(0, Boolean.valueOf(zzf));
                                dVar.b(arrayList);
                                return;
                            } catch (RemoteException e4) {
                                throw new RuntimeException(e4);
                            }
                        case 1:
                            C0157i c0157i3 = c0157i;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c0157i3.O((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = n1.C.B(th2);
                            }
                            dVar.b(arrayList2);
                            return;
                        case 2:
                            C0157i c0157i4 = c0157i;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c0157i4.L((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = n1.C.B(th3);
                            }
                            dVar.b(arrayList3);
                            return;
                        case 3:
                            C0157i c0157i5 = c0157i;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0157i5.P());
                            } catch (Throwable th4) {
                                arrayList4 = n1.C.B(th4);
                            }
                            dVar.b(arrayList4);
                            return;
                        case 4:
                            C0157i c0157i6 = c0157i;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c0157i6.K((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = n1.C.B(th5);
                            }
                            dVar.b(arrayList5);
                            return;
                        case 5:
                            C0157i c0157i7 = c0157i;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                C0173z c0173z2 = c0157i7.f2061h;
                                Objects.requireNonNull(c0173z2);
                                arrayList6.add(0, AbstractC0644a.c(c0173z2.R()));
                            } catch (Throwable th6) {
                                arrayList6 = n1.C.B(th6);
                            }
                            dVar.b(arrayList6);
                            return;
                        case 6:
                            C0157i c0157i8 = c0157i;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                C0173z c0173z3 = c0157i8.f2061h;
                                Objects.requireNonNull(c0173z3);
                                D1.i U4 = c0173z3.U();
                                U4.getClass();
                                try {
                                    C0831c c0831c = (C0831c) U4.f393b;
                                    Parcel zzJ2 = c0831c.zzJ(15, c0831c.zza());
                                    boolean zzf2 = zzc.zzf(zzJ2);
                                    zzJ2.recycle();
                                    arrayList7.add(0, Boolean.valueOf(zzf2));
                                } catch (RemoteException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = n1.C.B(th7);
                            }
                            dVar.b(arrayList7);
                            return;
                        case 7:
                            C0157i c0157i9 = c0157i;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                C0173z c0173z4 = c0157i9.f2061h;
                                Objects.requireNonNull(c0173z4);
                                U2 = c0173z4.U();
                                U2.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = n1.C.B(th8);
                            }
                            try {
                                C0831c c0831c2 = (C0831c) U2.f393b;
                                Parcel zzJ3 = c0831c2.zzJ(9, c0831c2.zza());
                                boolean zzf3 = zzc.zzf(zzJ3);
                                zzJ3.recycle();
                                arrayList8.add(0, Boolean.valueOf(zzf3));
                                dVar.b(arrayList8);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        default:
                            C0157i c0157i10 = c0157i;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0173z c0173z5 = c0157i10.f2061h;
                                Objects.requireNonNull(c0173z5);
                                U3 = c0173z5.U();
                                U3.getClass();
                            } catch (Throwable th9) {
                                arrayList9 = n1.C.B(th9);
                            }
                            try {
                                C0831c c0831c3 = (C0831c) U3.f393b;
                                Parcel zzJ4 = c0831c3.zzJ(12, c0831c3.zza());
                                boolean zzf4 = zzc.zzf(zzJ4);
                                zzJ4.recycle();
                                arrayList9.add(0, Boolean.valueOf(zzf4));
                                dVar.b(arrayList9);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                    }
                }
            });
        } else {
            bVar14.i0(null);
        }
        A1.b bVar15 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getClusters", concat), (Object) b3);
        if (c0157i != null) {
            bVar15.i0(new M1.b() { // from class: W1.A
                @Override // M1.b
                public final void e(Object obj, B.d dVar) {
                    C0173z c0173z;
                    D1.i U2;
                    D1.i U3;
                    switch (r2) {
                        case 0:
                            C0157i c0157i2 = c0157i;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0173z = c0157i2.f2061h;
                                Objects.requireNonNull(c0173z);
                            } catch (Throwable th) {
                                arrayList = n1.C.B(th);
                            }
                            try {
                                x0.f fVar2 = (x0.f) c0173z.f2207b;
                                Parcel zzJ = fVar2.zzJ(17, fVar2.zza());
                                boolean zzf = zzc.zzf(zzJ);
                                zzJ.recycle();
                                arrayList.add(0, Boolean.valueOf(zzf));
                                dVar.b(arrayList);
                                return;
                            } catch (RemoteException e4) {
                                throw new RuntimeException(e4);
                            }
                        case 1:
                            C0157i c0157i3 = c0157i;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c0157i3.O((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = n1.C.B(th2);
                            }
                            dVar.b(arrayList2);
                            return;
                        case 2:
                            C0157i c0157i4 = c0157i;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c0157i4.L((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = n1.C.B(th3);
                            }
                            dVar.b(arrayList3);
                            return;
                        case 3:
                            C0157i c0157i5 = c0157i;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0157i5.P());
                            } catch (Throwable th4) {
                                arrayList4 = n1.C.B(th4);
                            }
                            dVar.b(arrayList4);
                            return;
                        case 4:
                            C0157i c0157i6 = c0157i;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c0157i6.K((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = n1.C.B(th5);
                            }
                            dVar.b(arrayList5);
                            return;
                        case 5:
                            C0157i c0157i7 = c0157i;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                C0173z c0173z2 = c0157i7.f2061h;
                                Objects.requireNonNull(c0173z2);
                                arrayList6.add(0, AbstractC0644a.c(c0173z2.R()));
                            } catch (Throwable th6) {
                                arrayList6 = n1.C.B(th6);
                            }
                            dVar.b(arrayList6);
                            return;
                        case 6:
                            C0157i c0157i8 = c0157i;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                C0173z c0173z3 = c0157i8.f2061h;
                                Objects.requireNonNull(c0173z3);
                                D1.i U4 = c0173z3.U();
                                U4.getClass();
                                try {
                                    C0831c c0831c = (C0831c) U4.f393b;
                                    Parcel zzJ2 = c0831c.zzJ(15, c0831c.zza());
                                    boolean zzf2 = zzc.zzf(zzJ2);
                                    zzJ2.recycle();
                                    arrayList7.add(0, Boolean.valueOf(zzf2));
                                } catch (RemoteException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = n1.C.B(th7);
                            }
                            dVar.b(arrayList7);
                            return;
                        case 7:
                            C0157i c0157i9 = c0157i;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                C0173z c0173z4 = c0157i9.f2061h;
                                Objects.requireNonNull(c0173z4);
                                U2 = c0173z4.U();
                                U2.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = n1.C.B(th8);
                            }
                            try {
                                C0831c c0831c2 = (C0831c) U2.f393b;
                                Parcel zzJ3 = c0831c2.zzJ(9, c0831c2.zza());
                                boolean zzf3 = zzc.zzf(zzJ3);
                                zzJ3.recycle();
                                arrayList8.add(0, Boolean.valueOf(zzf3));
                                dVar.b(arrayList8);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        default:
                            C0157i c0157i10 = c0157i;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0173z c0173z5 = c0157i10.f2061h;
                                Objects.requireNonNull(c0173z5);
                                U3 = c0173z5.U();
                                U3.getClass();
                            } catch (Throwable th9) {
                                arrayList9 = n1.C.B(th9);
                            }
                            try {
                                C0831c c0831c3 = (C0831c) U3.f393b;
                                Parcel zzJ4 = c0831c3.zzJ(12, c0831c3.zza());
                                boolean zzf4 = zzc.zzf(zzJ4);
                                zzJ4.recycle();
                                arrayList9.add(0, Boolean.valueOf(zzf4));
                                dVar.b(arrayList9);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                    }
                }
            });
        } else {
            bVar15.i0(null);
        }
        A1.b bVar16 = new A1.b((Object) fVar, (Object) V.e("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getCameraPosition", concat), (Object) b3);
        if (c0157i != null) {
            bVar16.i0(new M1.b() { // from class: W1.A
                @Override // M1.b
                public final void e(Object obj, B.d dVar) {
                    C0173z c0173z;
                    D1.i U2;
                    D1.i U3;
                    switch (r2) {
                        case 0:
                            C0157i c0157i2 = c0157i;
                            ArrayList arrayList = new ArrayList();
                            try {
                                c0173z = c0157i2.f2061h;
                                Objects.requireNonNull(c0173z);
                            } catch (Throwable th) {
                                arrayList = n1.C.B(th);
                            }
                            try {
                                x0.f fVar2 = (x0.f) c0173z.f2207b;
                                Parcel zzJ = fVar2.zzJ(17, fVar2.zza());
                                boolean zzf = zzc.zzf(zzJ);
                                zzJ.recycle();
                                arrayList.add(0, Boolean.valueOf(zzf));
                                dVar.b(arrayList);
                                return;
                            } catch (RemoteException e4) {
                                throw new RuntimeException(e4);
                            }
                        case 1:
                            C0157i c0157i3 = c0157i;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                arrayList2.add(0, c0157i3.O((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th2) {
                                arrayList2 = n1.C.B(th2);
                            }
                            dVar.b(arrayList2);
                            return;
                        case 2:
                            C0157i c0157i4 = c0157i;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, c0157i4.L((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th3) {
                                arrayList3 = n1.C.B(th3);
                            }
                            dVar.b(arrayList3);
                            return;
                        case 3:
                            C0157i c0157i5 = c0157i;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c0157i5.P());
                            } catch (Throwable th4) {
                                arrayList4 = n1.C.B(th4);
                            }
                            dVar.b(arrayList4);
                            return;
                        case 4:
                            C0157i c0157i6 = c0157i;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                arrayList5.add(0, c0157i6.K((String) ((ArrayList) obj).get(0)));
                            } catch (Throwable th5) {
                                arrayList5 = n1.C.B(th5);
                            }
                            dVar.b(arrayList5);
                            return;
                        case 5:
                            C0157i c0157i7 = c0157i;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                C0173z c0173z2 = c0157i7.f2061h;
                                Objects.requireNonNull(c0173z2);
                                arrayList6.add(0, AbstractC0644a.c(c0173z2.R()));
                            } catch (Throwable th6) {
                                arrayList6 = n1.C.B(th6);
                            }
                            dVar.b(arrayList6);
                            return;
                        case 6:
                            C0157i c0157i8 = c0157i;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                C0173z c0173z3 = c0157i8.f2061h;
                                Objects.requireNonNull(c0173z3);
                                D1.i U4 = c0173z3.U();
                                U4.getClass();
                                try {
                                    C0831c c0831c = (C0831c) U4.f393b;
                                    Parcel zzJ2 = c0831c.zzJ(15, c0831c.zza());
                                    boolean zzf2 = zzc.zzf(zzJ2);
                                    zzJ2.recycle();
                                    arrayList7.add(0, Boolean.valueOf(zzf2));
                                } catch (RemoteException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } catch (Throwable th7) {
                                arrayList7 = n1.C.B(th7);
                            }
                            dVar.b(arrayList7);
                            return;
                        case 7:
                            C0157i c0157i9 = c0157i;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                C0173z c0173z4 = c0157i9.f2061h;
                                Objects.requireNonNull(c0173z4);
                                U2 = c0173z4.U();
                                U2.getClass();
                            } catch (Throwable th8) {
                                arrayList8 = n1.C.B(th8);
                            }
                            try {
                                C0831c c0831c2 = (C0831c) U2.f393b;
                                Parcel zzJ3 = c0831c2.zzJ(9, c0831c2.zza());
                                boolean zzf3 = zzc.zzf(zzJ3);
                                zzJ3.recycle();
                                arrayList8.add(0, Boolean.valueOf(zzf3));
                                dVar.b(arrayList8);
                                return;
                            } catch (RemoteException e6) {
                                throw new RuntimeException(e6);
                            }
                        default:
                            C0157i c0157i10 = c0157i;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                C0173z c0173z5 = c0157i10.f2061h;
                                Objects.requireNonNull(c0173z5);
                                U3 = c0173z5.U();
                                U3.getClass();
                            } catch (Throwable th9) {
                                arrayList9 = n1.C.B(th9);
                            }
                            try {
                                C0831c c0831c3 = (C0831c) U3.f393b;
                                Parcel zzJ4 = c0831c3.zzJ(12, c0831c3.zza());
                                boolean zzf4 = zzc.zzf(zzJ4);
                                zzJ4.recycle();
                                arrayList9.add(0, Boolean.valueOf(zzf4));
                                dVar.b(arrayList9);
                                return;
                            } catch (RemoteException e7) {
                                throw new RuntimeException(e7);
                            }
                    }
                }
            });
        } else {
            bVar16.i0(null);
        }
    }

    public static /* synthetic */ String p(int i3) {
        return i3 != 1 ? i3 != 2 ? "null" : "PLAINTEXT" : "TLS";
    }

    public static /* synthetic */ String q(int i3) {
        return i3 != 1 ? i3 != 2 ? "null" : "OUTBOUND" : "INBOUND";
    }

    public static /* synthetic */ String r(int i3) {
        switch (i3) {
            case 1:
                return "NULL_VALUE";
            case 2:
                return "BOOLEAN_VALUE";
            case 3:
                return "INTEGER_VALUE";
            case 4:
                return "DOUBLE_VALUE";
            case 5:
                return "TIMESTAMP_VALUE";
            case 6:
                return "STRING_VALUE";
            case 7:
                return "BYTES_VALUE";
            case 8:
                return "REFERENCE_VALUE";
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return "GEO_POINT_VALUE";
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return "ARRAY_VALUE";
            case 11:
                return "MAP_VALUE";
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return "VALUETYPE_NOT_SET";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String s(int i3) {
        switch (i3) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return "NULL";
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String t(int i3) {
        return i3 != 1 ? i3 != 2 ? "null" : "LATEST" : "LEGACY";
    }
}
