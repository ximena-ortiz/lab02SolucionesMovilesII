package t0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzam;
import com.google.android.gms.internal.fido.zzan;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0779k extends AbstractC0780l {
    public static final Parcelable.Creator<C0779k> CREATOR = new C0760U(14);

    /* renamed from: a  reason: collision with root package name */
    public final EnumC0789u f5766a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5767b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5768c;

    public C0779k(int i3, String str, int i4) {
        try {
            this.f5766a = EnumC0789u.a(i3);
            this.f5767b = str;
            this.f5768c = i4;
        } catch (C0788t e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0779k)) {
            return false;
        }
        C0779k c0779k = (C0779k) obj;
        if (!com.google.android.gms.common.internal.F.k(this.f5766a, c0779k.f5766a) || !com.google.android.gms.common.internal.F.k(this.f5767b, c0779k.f5767b) || !com.google.android.gms.common.internal.F.k(Integer.valueOf(this.f5768c), Integer.valueOf(c0779k.f5768c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5766a, this.f5767b, Integer.valueOf(this.f5768c)});
    }

    public final String toString() {
        zzam zza = zzan.zza(this);
        zza.zza("errorCode", this.f5766a.f5782a);
        String str = this.f5767b;
        if (str != null) {
            zza.zzb("errorMessage", str);
        }
        return zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        int i4 = this.f5766a.f5782a;
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(i4);
        AbstractC0822g.C(parcel, 3, this.f5767b, false);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.f5768c);
        AbstractC0822g.L(H2, parcel);
    }
}
