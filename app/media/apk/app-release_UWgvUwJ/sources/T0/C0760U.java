package t0;

import android.os.Parcelable;
import com.google.android.gms.fido.u2f.api.common.RegisterRequestParams;
import n1.A0;
import n1.H0;
import u0.C0798c;
import u0.C0799d;
import u0.EnumC0796a;
/* renamed from: t0.U  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0760U implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5729a;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 621
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:59)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r14) {
        /*
            Method dump skipped, instructions count: 1628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.C0760U.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        switch (this.f5729a) {
            case 0:
                return new EnumC0750J[i3];
            case 1:
                return new C0752L[i3];
            case 2:
                return new C0753M[i3];
            case 3:
                return new EnumC0762W[i3];
            case 4:
                return new C0754N[i3];
            case 5:
                return new EnumC0773e[i3];
            case 6:
                return new C0755O[i3];
            case 7:
                return new C0775g[i3];
            case 8:
                return new C0774f[i3];
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return new C0776h[i3];
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return new C0763X[i3];
            case 11:
                return new C0764Y[i3];
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return new C0777i[i3];
            case 13:
                return new C0778j[i3];
            case 14:
                return new C0779k[i3];
            case 15:
                return new C0781m[i3];
            case 16:
                return new C0782n[i3];
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return new C0783o[i3];
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return new C0786r[i3];
            case 19:
                return new C0765Z[i3];
            case 20:
                return new C0767a0[i3];
            case 21:
                return new C0769b0[i3];
            case 22:
                return new EnumC0789u[i3];
            case 23:
                return new C0790v[i3];
            case 24:
                return new EnumC0796a[i3];
            case 25:
                return new C0798c[i3];
            case 26:
                return new C0799d[i3];
            case 27:
                return new u0.f[i3];
            case 28:
                return new u0.g[i3];
            default:
                return new RegisterRequestParams[i3];
        }
    }
}
