package y0;

import M0.C0052b;
import M0.C0055e;
import M0.C0056f;
import M0.C0067q;
import M0.J;
import M0.K;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import n1.A0;
import n1.H0;
/* renamed from: y0.G  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0867G implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6205a;

    public /* synthetic */ C0867G(int i3) {
        this.f6205a = i3;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 733
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:59)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r18) {
        /*
            Method dump skipped, instructions count: 2304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.C0867G.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f6205a) {
            case 0:
                return new C0887t[i3];
            case 1:
                return new B0.b[i3];
            case 2:
                return new B0.e[i3];
            case 3:
                return new B0.f[i3];
            case 4:
                return new B0.g[i3];
            case 5:
                return new ParcelImpl[i3];
            case 6:
                return new C0067q[i3];
            case 7:
                return new M0.r[i3];
            case 8:
                return new J[i3];
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return new M0.u[i3];
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return new M0.z[i3];
            case 11:
                return new M0.A[i3];
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return new M0.C[i3];
            case 13:
                return new M0.D[i3];
            case 14:
                return new M0.F[i3];
            case 15:
                return new C0052b[i3];
            case 16:
                return new M0.w[i3];
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return new K[i3];
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return new C0055e[i3];
            case 19:
                return new C0056f[i3];
            case 20:
                return new U.a[i3];
            case 21:
                return new U.b[i3];
            case 22:
                return new U.c[i3];
            case 23:
                return new X.b[i3];
            case 24:
                return new X.d[i3];
            case 25:
                return new X.e[i3];
            case 26:
                return new X.f[i3];
            case 27:
                return new X.a[i3];
            case 28:
                return new Credential[i3];
            default:
                return new CredentialPickerConfig[i3];
        }
    }
}
