package y0;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;
import n1.A0;
import n1.H0;
import o0.BinderC0690b;
import o0.InterfaceC0689a;
import p0.AbstractC0708h;
/* renamed from: y0.F  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0866F implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6204a;

    public /* synthetic */ C0866F(int i3) {
        this.f6204a = i3;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [y0.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, y0.q] */
    /* JADX WARN: Type inference failed for: r1v3, types: [y0.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, y0.o] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        View view;
        View view2;
        switch (this.f6204a) {
            case 0:
                int Y2 = AbstractC0708h.Y(parcel);
                LatLng latLng = null;
                boolean z3 = false;
                float f3 = 0.0f;
                float f4 = 0.0f;
                double d = 0.0d;
                ArrayList arrayList = null;
                int i3 = 0;
                int i4 = 0;
                boolean z4 = false;
                while (parcel.dataPosition() < Y2) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            latLng = (LatLng) AbstractC0708h.k(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            d = AbstractC0708h.H(readInt, parcel);
                            break;
                        case 4:
                            f3 = AbstractC0708h.J(readInt, parcel);
                            break;
                        case 5:
                            i3 = AbstractC0708h.M(readInt, parcel);
                            break;
                        case 6:
                            i4 = AbstractC0708h.M(readInt, parcel);
                            break;
                        case 7:
                            f4 = AbstractC0708h.J(readInt, parcel);
                            break;
                        case '\b':
                            z4 = AbstractC0708h.F(readInt, parcel);
                            break;
                        case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            z3 = AbstractC0708h.F(readInt, parcel);
                            break;
                        case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            arrayList = AbstractC0708h.p(parcel, readInt, C0883p.CREATOR);
                            break;
                        default:
                            AbstractC0708h.U(readInt, parcel);
                            break;
                    }
                }
                AbstractC0708h.q(Y2, parcel);
                ?? obj = new Object();
                obj.f6211a = latLng;
                obj.f6212b = d;
                obj.f6213c = f3;
                obj.d = i3;
                obj.f6214e = i4;
                obj.f6215f = f4;
                obj.f6216i = z4;
                obj.f6217j = z3;
                obj.f6218k = arrayList;
                return obj;
            case 1:
                int Y3 = AbstractC0708h.Y(parcel);
                int i5 = 0;
                C0869b c0869b = null;
                int i6 = 0;
                String str = null;
                IBinder iBinder = null;
                while (parcel.dataPosition() < Y3) {
                    int readInt2 = parcel.readInt();
                    char c3 = (char) readInt2;
                    if (c3 != 2) {
                        if (c3 != 3) {
                            if (c3 != 4) {
                                if (c3 != 5) {
                                    AbstractC0708h.U(readInt2, parcel);
                                } else {
                                    i6 = AbstractC0708h.M(readInt2, parcel);
                                }
                            } else {
                                i5 = AbstractC0708h.M(readInt2, parcel);
                            }
                        } else {
                            iBinder = AbstractC0708h.L(readInt2, parcel);
                        }
                    } else {
                        str = AbstractC0708h.l(readInt2, parcel);
                    }
                }
                AbstractC0708h.q(Y3, parcel);
                ?? obj2 = new Object();
                obj2.f6259c = -5041134;
                obj2.d = -16777216;
                obj2.f6257a = str;
                if (iBinder != null) {
                    c0869b = new C0869b(BinderC0690b.a(iBinder));
                }
                obj2.f6258b = c0869b;
                obj2.f6259c = i5;
                obj2.d = i6;
                return obj2;
            case 2:
                int Y4 = AbstractC0708h.Y(parcel);
                IBinder iBinder2 = null;
                LatLng latLng2 = null;
                LatLngBounds latLngBounds = null;
                float f5 = 0.0f;
                float f6 = 0.0f;
                float f7 = 0.0f;
                float f8 = 0.0f;
                boolean z5 = false;
                float f9 = 0.0f;
                float f10 = 0.0f;
                float f11 = 0.0f;
                boolean z6 = false;
                while (parcel.dataPosition() < Y4) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            iBinder2 = AbstractC0708h.L(readInt3, parcel);
                            break;
                        case 3:
                            latLng2 = (LatLng) AbstractC0708h.k(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 4:
                            f5 = AbstractC0708h.J(readInt3, parcel);
                            break;
                        case 5:
                            f6 = AbstractC0708h.J(readInt3, parcel);
                            break;
                        case 6:
                            latLngBounds = (LatLngBounds) AbstractC0708h.k(parcel, readInt3, LatLngBounds.CREATOR);
                            break;
                        case 7:
                            f7 = AbstractC0708h.J(readInt3, parcel);
                            break;
                        case '\b':
                            f8 = AbstractC0708h.J(readInt3, parcel);
                            break;
                        case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            z5 = AbstractC0708h.F(readInt3, parcel);
                            break;
                        case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            f9 = AbstractC0708h.J(readInt3, parcel);
                            break;
                        case 11:
                            f10 = AbstractC0708h.J(readInt3, parcel);
                            break;
                        case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            f11 = AbstractC0708h.J(readInt3, parcel);
                            break;
                        case '\r':
                            z6 = AbstractC0708h.F(readInt3, parcel);
                            break;
                        default:
                            AbstractC0708h.U(readInt3, parcel);
                            break;
                    }
                }
                AbstractC0708h.q(Y4, parcel);
                ?? obj3 = new Object();
                obj3.f6228j = true;
                obj3.f6229k = 0.0f;
                obj3.f6230l = 0.5f;
                obj3.f6231m = 0.5f;
                obj3.f6232n = false;
                obj3.f6222a = new C0869b(BinderC0690b.a(iBinder2));
                obj3.f6223b = latLng2;
                obj3.f6224c = f5;
                obj3.d = f6;
                obj3.f6225e = latLngBounds;
                obj3.f6226f = f7;
                obj3.f6227i = f8;
                obj3.f6228j = z5;
                obj3.f6229k = f9;
                obj3.f6230l = f10;
                obj3.f6231m = f11;
                obj3.f6232n = z6;
                return obj3;
            case 3:
                int Y5 = AbstractC0708h.Y(parcel);
                LatLng latLng3 = null;
                LatLng latLng4 = null;
                while (parcel.dataPosition() < Y5) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 != 2) {
                        if (c4 != 3) {
                            AbstractC0708h.U(readInt4, parcel);
                        } else {
                            latLng4 = (LatLng) AbstractC0708h.k(parcel, readInt4, LatLng.CREATOR);
                        }
                    } else {
                        latLng3 = (LatLng) AbstractC0708h.k(parcel, readInt4, LatLng.CREATOR);
                    }
                }
                AbstractC0708h.q(Y5, parcel);
                return new LatLngBounds(latLng3, latLng4);
            case 4:
                int Y6 = AbstractC0708h.Y(parcel);
                double d3 = 0.0d;
                double d4 = 0.0d;
                while (parcel.dataPosition() < Y6) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 != 2) {
                        if (c5 != 3) {
                            AbstractC0708h.U(readInt5, parcel);
                        } else {
                            d4 = AbstractC0708h.H(readInt5, parcel);
                        }
                    } else {
                        d3 = AbstractC0708h.H(readInt5, parcel);
                    }
                }
                AbstractC0708h.q(Y6, parcel);
                return new LatLng(d3, d4);
            case 5:
                int Y7 = AbstractC0708h.Y(parcel);
                String str2 = null;
                while (parcel.dataPosition() < Y7) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 2) {
                        AbstractC0708h.U(readInt6, parcel);
                    } else {
                        str2 = AbstractC0708h.l(readInt6, parcel);
                    }
                }
                AbstractC0708h.q(Y7, parcel);
                return new C0880m(str2);
            case 6:
                int Y8 = AbstractC0708h.Y(parcel);
                boolean z7 = false;
                boolean z8 = false;
                boolean z9 = false;
                int i7 = 0;
                int i8 = 0;
                float f12 = 1.0f;
                float f13 = 0.5f;
                LatLng latLng5 = null;
                String str3 = null;
                String str4 = null;
                IBinder iBinder3 = null;
                float f14 = 0.0f;
                float f15 = 0.0f;
                IBinder iBinder4 = null;
                float f16 = 0.0f;
                float f17 = 0.0f;
                float f18 = 0.0f;
                String str5 = null;
                float f19 = 0.0f;
                while (parcel.dataPosition() < Y8) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 2:
                            latLng5 = (LatLng) AbstractC0708h.k(parcel, readInt7, LatLng.CREATOR);
                            break;
                        case 3:
                            str3 = AbstractC0708h.l(readInt7, parcel);
                            break;
                        case 4:
                            str4 = AbstractC0708h.l(readInt7, parcel);
                            break;
                        case 5:
                            iBinder3 = AbstractC0708h.L(readInt7, parcel);
                            break;
                        case 6:
                            f14 = AbstractC0708h.J(readInt7, parcel);
                            break;
                        case 7:
                            f15 = AbstractC0708h.J(readInt7, parcel);
                            break;
                        case '\b':
                            z7 = AbstractC0708h.F(readInt7, parcel);
                            break;
                        case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            z8 = AbstractC0708h.F(readInt7, parcel);
                            break;
                        case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            z9 = AbstractC0708h.F(readInt7, parcel);
                            break;
                        case 11:
                            f16 = AbstractC0708h.J(readInt7, parcel);
                            break;
                        case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            f13 = AbstractC0708h.J(readInt7, parcel);
                            break;
                        case '\r':
                            f17 = AbstractC0708h.J(readInt7, parcel);
                            break;
                        case 14:
                            f12 = AbstractC0708h.J(readInt7, parcel);
                            break;
                        case 15:
                            f18 = AbstractC0708h.J(readInt7, parcel);
                            break;
                        case 16:
                        default:
                            AbstractC0708h.U(readInt7, parcel);
                            break;
                        case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                            i7 = AbstractC0708h.M(readInt7, parcel);
                            break;
                        case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                            iBinder4 = AbstractC0708h.L(readInt7, parcel);
                            break;
                        case 19:
                            i8 = AbstractC0708h.M(readInt7, parcel);
                            break;
                        case 20:
                            str5 = AbstractC0708h.l(readInt7, parcel);
                            break;
                        case 21:
                            f19 = AbstractC0708h.J(readInt7, parcel);
                            break;
                    }
                }
                AbstractC0708h.q(Y8, parcel);
                ?? obj4 = new Object();
                obj4.f6241e = 0.5f;
                obj4.f6242f = 1.0f;
                obj4.f6244j = true;
                obj4.f6245k = false;
                obj4.f6246l = 0.0f;
                obj4.f6247m = 0.5f;
                obj4.f6248n = 0.0f;
                obj4.f6249o = 1.0f;
                obj4.f6251q = 0;
                obj4.f6238a = latLng5;
                obj4.f6239b = str3;
                obj4.f6240c = str4;
                if (iBinder3 == null) {
                    view = null;
                    obj4.d = null;
                } else {
                    view = null;
                    obj4.d = new C0869b(BinderC0690b.a(iBinder3));
                }
                obj4.f6241e = f14;
                obj4.f6242f = f15;
                obj4.f6243i = z7;
                obj4.f6244j = z8;
                obj4.f6245k = z9;
                obj4.f6246l = f16;
                obj4.f6247m = f13;
                obj4.f6248n = f17;
                obj4.f6249o = f12;
                obj4.f6250p = f18;
                obj4.f6253s = i8;
                obj4.f6251q = i7;
                InterfaceC0689a a3 = BinderC0690b.a(iBinder4);
                if (a3 == null) {
                    view2 = view;
                } else {
                    view2 = (View) BinderC0690b.b(a3);
                }
                obj4.f6252r = view2;
                obj4.f6254t = str5;
                obj4.u = f19;
                return obj4;
            case 7:
                int Y9 = AbstractC0708h.Y(parcel);
                Float f20 = null;
                int i9 = 0;
                while (parcel.dataPosition() < Y9) {
                    int readInt8 = parcel.readInt();
                    char c6 = (char) readInt8;
                    if (c6 != 2) {
                        if (c6 != 3) {
                            AbstractC0708h.U(readInt8, parcel);
                        } else {
                            f20 = AbstractC0708h.K(readInt8, parcel);
                        }
                    } else {
                        i9 = AbstractC0708h.M(readInt8, parcel);
                    }
                }
                AbstractC0708h.q(Y9, parcel);
                return new C0883p(i9, f20);
            case 8:
                int Y10 = AbstractC0708h.Y(parcel);
                C0884q c0884q = null;
                int i10 = 0;
                int i11 = 0;
                while (parcel.dataPosition() < Y10) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 != 2) {
                        if (c7 != 3) {
                            if (c7 != 4) {
                                AbstractC0708h.U(readInt9, parcel);
                            } else {
                                c0884q = (C0884q) AbstractC0708h.k(parcel, readInt9, C0884q.CREATOR);
                            }
                        } else {
                            i11 = AbstractC0708h.M(readInt9, parcel);
                        }
                    } else {
                        i10 = AbstractC0708h.M(readInt9, parcel);
                    }
                }
                AbstractC0708h.q(Y10, parcel);
                return new C0885r(i10, i11, c0884q);
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                int Y11 = AbstractC0708h.Y(parcel);
                ArrayList arrayList2 = null;
                C0871d c0871d = null;
                C0871d c0871d2 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                int i12 = 0;
                boolean z10 = false;
                boolean z11 = false;
                boolean z12 = false;
                int i13 = 0;
                float f21 = 0.0f;
                float f22 = 0.0f;
                while (parcel.dataPosition() < Y11) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 2:
                            arrayList2 = AbstractC0708h.p(parcel, readInt10, LatLng.CREATOR);
                            break;
                        case 3:
                            f21 = AbstractC0708h.J(readInt10, parcel);
                            break;
                        case 4:
                            i12 = AbstractC0708h.M(readInt10, parcel);
                            break;
                        case 5:
                            f22 = AbstractC0708h.J(readInt10, parcel);
                            break;
                        case 6:
                            z10 = AbstractC0708h.F(readInt10, parcel);
                            break;
                        case 7:
                            z11 = AbstractC0708h.F(readInt10, parcel);
                            break;
                        case '\b':
                            z12 = AbstractC0708h.F(readInt10, parcel);
                            break;
                        case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            c0871d = (C0871d) AbstractC0708h.k(parcel, readInt10, C0871d.CREATOR);
                            break;
                        case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            c0871d2 = (C0871d) AbstractC0708h.k(parcel, readInt10, C0871d.CREATOR);
                            break;
                        case 11:
                            i13 = AbstractC0708h.M(readInt10, parcel);
                            break;
                        case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            arrayList3 = AbstractC0708h.p(parcel, readInt10, C0883p.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = AbstractC0708h.p(parcel, readInt10, C0892y.CREATOR);
                            break;
                        default:
                            AbstractC0708h.U(readInt10, parcel);
                            break;
                    }
                }
                AbstractC0708h.q(Y11, parcel);
                return new C0889v(arrayList2, f21, i12, f22, z10, z11, z12, c0871d, c0871d2, i13, arrayList3, arrayList4);
            default:
                int Y12 = AbstractC0708h.Y(parcel);
                IBinder iBinder5 = null;
                while (parcel.dataPosition() < Y12) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        AbstractC0708h.U(readInt11, parcel);
                    } else {
                        iBinder5 = AbstractC0708h.L(readInt11, parcel);
                    }
                }
                AbstractC0708h.q(Y12, parcel);
                return new C0890w(iBinder5);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        switch (this.f6204a) {
            case 0:
                return new C0873f[i3];
            case 1:
                return new C0884q[i3];
            case 2:
                return new C0878k[i3];
            case 3:
                return new LatLngBounds[i3];
            case 4:
                return new LatLng[i3];
            case 5:
                return new C0880m[i3];
            case 6:
                return new C0882o[i3];
            case 7:
                return new C0883p[i3];
            case 8:
                return new C0885r[i3];
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return new C0889v[i3];
            default:
                return new C0890w[i3];
        }
    }
}
