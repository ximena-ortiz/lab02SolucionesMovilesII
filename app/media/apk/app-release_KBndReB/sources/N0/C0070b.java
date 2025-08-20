package N0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzagw;
import java.util.ArrayList;
import n1.A0;
import n1.H0;
import p0.AbstractC0708h;
/* renamed from: N0.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0070b implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1133a;

    public /* synthetic */ C0070b(int i3) {
        this.f1133a = i3;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, N0.e] */
    /* JADX WARN: Type inference failed for: r1v3, types: [N0.i, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean z3;
        switch (this.f1133a) {
            case 0:
                int Y2 = AbstractC0708h.Y(parcel);
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                boolean z4 = false;
                while (parcel.dataPosition() < Y2) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 1:
                            str = AbstractC0708h.l(readInt, parcel);
                            break;
                        case 2:
                            str2 = AbstractC0708h.l(readInt, parcel);
                            break;
                        case 3:
                            str5 = AbstractC0708h.l(readInt, parcel);
                            break;
                        case 4:
                            str4 = AbstractC0708h.l(readInt, parcel);
                            break;
                        case 5:
                            str3 = AbstractC0708h.l(readInt, parcel);
                            break;
                        case 6:
                            str6 = AbstractC0708h.l(readInt, parcel);
                            break;
                        case 7:
                            z4 = AbstractC0708h.F(readInt, parcel);
                            break;
                        case '\b':
                            str7 = AbstractC0708h.l(readInt, parcel);
                            break;
                        default:
                            AbstractC0708h.U(readInt, parcel);
                            break;
                    }
                }
                AbstractC0708h.q(Y2, parcel);
                return new C0071c(str, str2, str3, str4, str5, str6, z4, str7);
            case 1:
                int Y3 = AbstractC0708h.Y(parcel);
                t tVar = null;
                ArrayList arrayList = null;
                zzagw zzagwVar = null;
                C0071c c0071c = null;
                String str8 = null;
                String str9 = null;
                ArrayList arrayList2 = null;
                ArrayList arrayList3 = null;
                String str10 = null;
                Boolean bool = null;
                C0074f c0074f = null;
                boolean z5 = false;
                M0.K k3 = null;
                while (parcel.dataPosition() < Y3) {
                    int readInt2 = parcel.readInt();
                    ArrayList arrayList4 = arrayList;
                    switch ((char) readInt2) {
                        case 1:
                            zzagwVar = (zzagw) AbstractC0708h.k(parcel, readInt2, zzagw.CREATOR);
                            break;
                        case 2:
                            c0071c = (C0071c) AbstractC0708h.k(parcel, readInt2, C0071c.CREATOR);
                            break;
                        case 3:
                            str8 = AbstractC0708h.l(readInt2, parcel);
                            break;
                        case 4:
                            str9 = AbstractC0708h.l(readInt2, parcel);
                            break;
                        case 5:
                            arrayList2 = AbstractC0708h.p(parcel, readInt2, C0071c.CREATOR);
                            break;
                        case 6:
                            arrayList3 = AbstractC0708h.n(readInt2, parcel);
                            break;
                        case 7:
                            str10 = AbstractC0708h.l(readInt2, parcel);
                            break;
                        case '\b':
                            int Q2 = AbstractC0708h.Q(readInt2, parcel);
                            if (Q2 == 0) {
                                bool = null;
                                break;
                            } else {
                                AbstractC0708h.i0(parcel, Q2, 4);
                                if (parcel.readInt() != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                bool = Boolean.valueOf(z3);
                                break;
                            }
                        case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            c0074f = (C0074f) AbstractC0708h.k(parcel, readInt2, C0074f.CREATOR);
                            break;
                        case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            z5 = AbstractC0708h.F(readInt2, parcel);
                            break;
                        case 11:
                            k3 = (M0.K) AbstractC0708h.k(parcel, readInt2, M0.K.CREATOR);
                            break;
                        case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            tVar = (t) AbstractC0708h.k(parcel, readInt2, t.CREATOR);
                            break;
                        case '\r':
                            arrayList = AbstractC0708h.p(parcel, readInt2, M0.J.CREATOR);
                            continue;
                        default:
                            AbstractC0708h.U(readInt2, parcel);
                            break;
                    }
                    arrayList = arrayList4;
                }
                AbstractC0708h.q(Y3, parcel);
                ?? obj = new Object();
                obj.f1142a = zzagwVar;
                obj.f1143b = c0071c;
                obj.f1144c = str8;
                obj.d = str9;
                obj.f1145e = arrayList2;
                obj.f1146f = arrayList3;
                obj.f1147i = str10;
                obj.f1148j = bool;
                obj.f1149k = c0074f;
                obj.f1150l = z5;
                obj.f1151m = k3;
                obj.f1152n = tVar;
                obj.f1153o = arrayList;
                return obj;
            case 2:
                int Y4 = AbstractC0708h.Y(parcel);
                long j3 = 0;
                long j4 = 0;
                while (parcel.dataPosition() < Y4) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 != 1) {
                        if (c3 != 2) {
                            AbstractC0708h.U(readInt3, parcel);
                        } else {
                            j4 = AbstractC0708h.O(readInt3, parcel);
                        }
                    } else {
                        j3 = AbstractC0708h.O(readInt3, parcel);
                    }
                }
                AbstractC0708h.q(Y4, parcel);
                return new C0074f(j3, j4);
            case 3:
                int Y5 = AbstractC0708h.Y(parcel);
                ArrayList arrayList5 = null;
                C0077i c0077i = null;
                String str11 = null;
                M0.K k4 = null;
                C0073e c0073e = null;
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < Y5) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 1:
                            arrayList5 = AbstractC0708h.p(parcel, readInt4, M0.z.CREATOR);
                            break;
                        case 2:
                            c0077i = (C0077i) AbstractC0708h.k(parcel, readInt4, C0077i.CREATOR);
                            break;
                        case 3:
                            str11 = AbstractC0708h.l(readInt4, parcel);
                            break;
                        case 4:
                            k4 = (M0.K) AbstractC0708h.k(parcel, readInt4, M0.K.CREATOR);
                            break;
                        case 5:
                            c0073e = (C0073e) AbstractC0708h.k(parcel, readInt4, C0073e.CREATOR);
                            break;
                        case 6:
                            arrayList6 = AbstractC0708h.p(parcel, readInt4, M0.C.CREATOR);
                            break;
                        default:
                            AbstractC0708h.U(readInt4, parcel);
                            break;
                    }
                }
                AbstractC0708h.q(Y5, parcel);
                return new C0076h(arrayList5, c0077i, str11, k4, c0073e, arrayList6);
            case 4:
                int Y6 = AbstractC0708h.Y(parcel);
                String str12 = null;
                String str13 = null;
                ArrayList arrayList7 = null;
                ArrayList arrayList8 = null;
                C0073e c0073e2 = null;
                while (parcel.dataPosition() < Y6) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 != 1) {
                        if (c4 != 2) {
                            if (c4 != 3) {
                                if (c4 != 4) {
                                    if (c4 != 5) {
                                        AbstractC0708h.U(readInt5, parcel);
                                    } else {
                                        c0073e2 = (C0073e) AbstractC0708h.k(parcel, readInt5, C0073e.CREATOR);
                                    }
                                } else {
                                    arrayList8 = AbstractC0708h.p(parcel, readInt5, M0.C.CREATOR);
                                }
                            } else {
                                arrayList7 = AbstractC0708h.p(parcel, readInt5, M0.z.CREATOR);
                            }
                        } else {
                            str13 = AbstractC0708h.l(readInt5, parcel);
                        }
                    } else {
                        str12 = AbstractC0708h.l(readInt5, parcel);
                    }
                }
                AbstractC0708h.q(Y6, parcel);
                ?? obj2 = new Object();
                obj2.f1162a = str12;
                obj2.f1163b = str13;
                obj2.f1164c = arrayList7;
                obj2.d = arrayList8;
                obj2.f1165e = c0073e2;
                return obj2;
            case 5:
                int Y7 = AbstractC0708h.Y(parcel);
                ArrayList arrayList9 = null;
                ArrayList arrayList10 = null;
                while (parcel.dataPosition() < Y7) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 != 1) {
                        if (c5 != 2) {
                            AbstractC0708h.U(readInt6, parcel);
                        } else {
                            arrayList10 = AbstractC0708h.p(parcel, readInt6, M0.C.CREATOR);
                        }
                    } else {
                        arrayList9 = AbstractC0708h.p(parcel, readInt6, M0.z.CREATOR);
                    }
                }
                AbstractC0708h.q(Y7, parcel);
                return new t(arrayList9, arrayList10);
            case 6:
                int Y8 = AbstractC0708h.Y(parcel);
                String str14 = null;
                boolean z6 = false;
                String str15 = null;
                while (parcel.dataPosition() < Y8) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 != 1) {
                        if (c6 != 2) {
                            if (c6 != 3) {
                                AbstractC0708h.U(readInt7, parcel);
                            } else {
                                z6 = AbstractC0708h.F(readInt7, parcel);
                            }
                        } else {
                            str15 = AbstractC0708h.l(readInt7, parcel);
                        }
                    } else {
                        str14 = AbstractC0708h.l(readInt7, parcel);
                    }
                }
                AbstractC0708h.q(Y8, parcel);
                return new N(str14, str15, z6);
            default:
                int Y9 = AbstractC0708h.Y(parcel);
                C0073e c0073e3 = null;
                N n3 = null;
                M0.K k5 = null;
                while (parcel.dataPosition() < Y9) {
                    int readInt8 = parcel.readInt();
                    char c7 = (char) readInt8;
                    if (c7 != 1) {
                        if (c7 != 2) {
                            if (c7 != 3) {
                                AbstractC0708h.U(readInt8, parcel);
                            } else {
                                k5 = (M0.K) AbstractC0708h.k(parcel, readInt8, M0.K.CREATOR);
                            }
                        } else {
                            n3 = (N) AbstractC0708h.k(parcel, readInt8, N.CREATOR);
                        }
                    } else {
                        c0073e3 = (C0073e) AbstractC0708h.k(parcel, readInt8, C0073e.CREATOR);
                    }
                }
                AbstractC0708h.q(Y9, parcel);
                return new O(c0073e3, n3, k5);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        switch (this.f1133a) {
            case 0:
                return new C0071c[i3];
            case 1:
                return new C0073e[i3];
            case 2:
                return new C0074f[i3];
            case 3:
                return new C0076h[i3];
            case 4:
                return new C0077i[i3];
            case 5:
                return new t[i3];
            case 6:
                return new N[i3];
            default:
                return new O[i3];
        }
    }
}
