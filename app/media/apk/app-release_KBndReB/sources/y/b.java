package Y;

import Z.c;
import Z.d;
import Z.e;
import Z.f;
import Z.g;
import Z.i;
import Z.j;
import Z.k;
import Z.l;
import Z.m;
import Z.o;
import Z.p;
import android.os.Parcel;
import android.os.Parcelable;
import b0.C0342a;
import b0.C0343b;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.auth.api.credentials.IdToken;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.google.android.gms.common.internal.A;
import com.google.android.gms.common.internal.B;
import com.google.android.gms.common.internal.C0445g;
import com.google.android.gms.common.internal.C0448j;
import com.google.android.gms.common.internal.C0449k;
import com.google.android.gms.common.internal.C0456s;
import com.google.android.gms.common.internal.L;
import com.google.android.gms.common.internal.u;
import com.google.android.gms.common.internal.v;
import n1.A0;
import n1.H0;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2255a;

    public /* synthetic */ b(int i3) {
        this.f2255a = i3;
    }

    public static void a(C0449k c0449k, Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        int i4 = c0449k.f4125a;
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(i4);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(c0449k.f4126b);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(c0449k.f4127c);
        AbstractC0822g.C(parcel, 4, c0449k.d, false);
        AbstractC0822g.w(parcel, 5, c0449k.f4128e);
        AbstractC0822g.F(parcel, 6, c0449k.f4129f, i3);
        AbstractC0822g.s(parcel, 7, c0449k.f4130i, false);
        AbstractC0822g.B(parcel, 8, c0449k.f4131j, i3, false);
        AbstractC0822g.F(parcel, 10, c0449k.f4132k, i3);
        AbstractC0822g.F(parcel, 11, c0449k.f4133l, i3);
        AbstractC0822g.N(parcel, 12, 4);
        parcel.writeInt(c0449k.f4134m ? 1 : 0);
        AbstractC0822g.N(parcel, 13, 4);
        parcel.writeInt(c0449k.f4135n);
        boolean z3 = c0449k.f4136o;
        AbstractC0822g.N(parcel, 14, 4);
        parcel.writeInt(z3 ? 1 : 0);
        AbstractC0822g.C(parcel, 15, c0449k.f4137p, false);
        AbstractC0822g.L(H2, parcel);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 735
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:59)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r24) {
        /*
            Method dump skipped, instructions count: 2470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.b.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        switch (this.f2255a) {
            case 0:
                return new a[i3];
            case 1:
                return new HintRequest[i3];
            case 2:
                return new IdToken[i3];
            case 3:
                return new AuthorizationRequest[i3];
            case 4:
                return new Z.a[i3];
            case 5:
                return new f[i3];
            case 6:
                return new g[i3];
            case 7:
                return new i[i3];
            case 8:
                return new j[i3];
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return new Z.b[i3];
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return new c[i3];
            case 11:
                return new d[i3];
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return new e[i3];
            case 13:
                return new SaveAccountLinkingTokenRequest[i3];
            case 14:
                return new k[i3];
            case 15:
                return new l[i3];
            case 16:
                return new m[i3];
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return new o[i3];
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return new p[i3];
            case 19:
                return new C0342a[i3];
            case 20:
                return new C0343b[i3];
            case 21:
                return new C0445g[i3];
            case 22:
                return new v[i3];
            case 23:
                return new C0456s[i3];
            case 24:
                return new A[i3];
            case 25:
                return new B[i3];
            case 26:
                return new u[i3];
            case 27:
                return new L[i3];
            case 28:
                return new C0448j[i3];
            default:
                return new C0449k[i3];
        }
    }
}
