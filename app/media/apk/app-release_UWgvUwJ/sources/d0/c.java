package d0;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.fido.common.Transport;
import e.C0532a;
import e.C0536e;
import e0.C0537a;
import e0.C0539c;
import i0.C0578a;
import i0.C0579b;
import j0.C0588d;
import j0.C0590f;
import j0.C0591g;
import j0.C0592h;
import n1.A0;
import n1.H0;
import t0.C0741A;
import t0.C0742B;
import t0.C0743C;
import t0.C0746F;
import t0.C0756P;
import t0.C0757Q;
import t0.C0758S;
import t0.C0759T;
import t0.C0771c0;
import t0.C0791w;
import t0.C0792x;
import t0.C0793y;
import t0.C0794z;
import t0.EnumC0745E;
import t0.EnumC0749I;
import t0.EnumC0770c;
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4607a;

    public /* synthetic */ c(int i3) {
        this.f4607a = i3;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 619
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:59)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r15) {
        /*
            Method dump skipped, instructions count: 1746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.c.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f4607a) {
            case 0:
                return new a[i3];
            case 1:
                return new SignInConfiguration[i3];
            case 2:
                return new C0532a[i3];
            case 3:
                return new C0536e[i3];
            case 4:
                return new C0537a[i3];
            case 5:
                return new C0539c[i3];
            case 6:
                return new C0579b[i3];
            case 7:
                return new C0578a[i3];
            case 8:
                return new i0.c[i3];
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return new C0591g[i3];
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return new C0592h[i3];
            case 11:
                return new C0590f[i3];
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return new C0588d[i3];
            case 13:
                return new Transport[i3];
            case 14:
                return new EnumC0770c[i3];
            case 15:
                return new C0771c0[i3];
            case 16:
                return new C0756P[i3];
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return new C0757Q[i3];
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return new C0791w[i3];
            case 19:
                return new C0758S[i3];
            case 20:
                return new C0759T[i3];
            case 21:
                return new C0793y[i3];
            case 22:
                return new C0792x[i3];
            case 23:
                return new C0794z[i3];
            case 24:
                return new C0741A[i3];
            case 25:
                return new C0742B[i3];
            case 26:
                return new C0743C[i3];
            case 27:
                return new EnumC0745E[i3];
            case 28:
                return new C0746F[i3];
            default:
                return new EnumC0749I[i3];
        }
    }
}
