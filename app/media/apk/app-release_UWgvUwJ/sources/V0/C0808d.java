package v0;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.internal.location.zzdj;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: v0.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0808d extends AbstractC0557a {
    public static final Parcelable.Creator<C0808d> CREATOR = new u0.i(10);

    /* renamed from: a  reason: collision with root package name */
    public final long f5860a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5861b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5862c;
    public final long d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f5863e;

    /* renamed from: f  reason: collision with root package name */
    public final int f5864f;

    /* renamed from: i  reason: collision with root package name */
    public final String f5865i;

    /* renamed from: j  reason: collision with root package name */
    public final WorkSource f5866j;

    /* renamed from: k  reason: collision with root package name */
    public final zzd f5867k;

    public C0808d(long j3, int i3, int i4, long j4, boolean z3, int i5, String str, WorkSource workSource, zzd zzdVar) {
        boolean z4 = true;
        if (Build.VERSION.SDK_INT >= 30 && str != null) {
            z4 = false;
        }
        F.c(z4);
        this.f5860a = j3;
        this.f5861b = i3;
        this.f5862c = i4;
        this.d = j4;
        this.f5863e = z3;
        this.f5864f = i5;
        this.f5865i = str;
        this.f5866j = workSource;
        this.f5867k = zzdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0808d)) {
            return false;
        }
        C0808d c0808d = (C0808d) obj;
        if (this.f5860a != c0808d.f5860a || this.f5861b != c0808d.f5861b || this.f5862c != c0808d.f5862c || this.d != c0808d.d || this.f5863e != c0808d.f5863e || this.f5864f != c0808d.f5864f || !F.k(this.f5865i, c0808d.f5865i) || !F.k(this.f5866j, c0808d.f5866j) || !F.k(this.f5867k, c0808d.f5867k)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f5860a), Integer.valueOf(this.f5861b), Integer.valueOf(this.f5862c), Long.valueOf(this.d)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("CurrentLocationRequest[");
        sb.append(u.c(this.f5862c));
        long j3 = this.f5860a;
        if (j3 != Long.MAX_VALUE) {
            sb.append(", maxAge=");
            zzdj.zzb(j3, sb);
        }
        long j4 = this.d;
        if (j4 != Long.MAX_VALUE) {
            sb.append(", duration=");
            sb.append(j4);
            sb.append("ms");
        }
        int i3 = this.f5861b;
        if (i3 != 0) {
            sb.append(", ");
            sb.append(u.d(i3));
        }
        if (this.f5863e) {
            sb.append(", bypass");
        }
        int i4 = this.f5864f;
        if (i4 != 0) {
            sb.append(", ");
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 2) {
                        str = "THROTTLE_NEVER";
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    str = "THROTTLE_ALWAYS";
                }
            } else {
                str = "THROTTLE_BACKGROUND";
            }
            sb.append(str);
        }
        String str2 = this.f5865i;
        if (str2 != null) {
            sb.append(", moduleId=");
            sb.append(str2);
        }
        WorkSource workSource = this.f5866j;
        if (!l0.d.a(workSource)) {
            sb.append(", workSource=");
            sb.append(workSource);
        }
        zzd zzdVar = this.f5867k;
        if (zzdVar != null) {
            sb.append(", impersonation=");
            sb.append(zzdVar);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 8);
        parcel.writeLong(this.f5860a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f5861b);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f5862c);
        AbstractC0822g.N(parcel, 4, 8);
        parcel.writeLong(this.d);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.f5863e ? 1 : 0);
        AbstractC0822g.B(parcel, 6, this.f5866j, i3, false);
        AbstractC0822g.N(parcel, 7, 4);
        parcel.writeInt(this.f5864f);
        AbstractC0822g.C(parcel, 8, this.f5865i, false);
        AbstractC0822g.B(parcel, 9, this.f5867k, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
