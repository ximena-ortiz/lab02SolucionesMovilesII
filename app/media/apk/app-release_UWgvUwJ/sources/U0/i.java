package u0;

import android.os.Parcelable;
import com.google.android.gms.fido.u2f.api.common.SignRequestParams;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import n1.A0;
import n1.H0;
import v0.C0806b;
import v0.C0807c;
import v0.C0808d;
import v0.C0811g;
import v0.C0812h;
import v0.l;
import v0.n;
import v0.o;
import v0.p;
import v0.q;
import v0.r;
import v0.s;
import y.C0839b;
import y.C0840c;
import y.F;
import y.K;
import y.N;
import y0.C0862B;
import y0.C0864D;
import y0.C0871d;
import y0.C0891x;
import y0.C0892y;
import y0.C0893z;
/* loaded from: classes.dex */
public final class i implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5828a;

    public /* synthetic */ i(int i3) {
        this.f5828a = i3;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 739
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:59)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r43) {
        /*
            Method dump skipped, instructions count: 2512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.i.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f5828a) {
            case 0:
                return new h[i3];
            case 1:
                return new SignRequestParams[i3];
            case 2:
                return new n[i3];
            case 3:
                return new o[i3];
            case 4:
                return new q[i3];
            case 5:
                return new p[i3];
            case 6:
                return new r[i3];
            case 7:
                return new s[i3];
            case 8:
                return new C0806b[i3];
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return new C0807c[i3];
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return new C0808d[i3];
            case 11:
                return new C0811g[i3];
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                return new C0812h[i3];
            case 13:
                return new LocationAvailability[i3];
            case 14:
                return new LocationRequest[i3];
            case 15:
                return new LocationResult[i3];
            case 16:
                return new l[i3];
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return new GoogleMapOptions[i3];
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return new C0839b[i3];
            case 19:
                return new C0840c[i3];
            case 20:
                return new F[i3];
            case 21:
                return new K[i3];
            case 22:
                return new N[i3];
            case 23:
                return new CameraPosition[i3];
            case 24:
                return new C0891x[i3];
            case 25:
                return new C0892y[i3];
            case 26:
                return new C0893z[i3];
            case 27:
                return new C0862B[i3];
            case 28:
                return new C0864D[i3];
            default:
                return new C0871d[i3];
        }
    }
}
