package v0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.internal.location.zzdj;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: v0.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0812h extends AbstractC0557a {
    public static final Parcelable.Creator<C0812h> CREATOR = new u0.i(12);

    /* renamed from: a  reason: collision with root package name */
    public final long f5871a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5872b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5873c;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public final zzd f5874e;

    public C0812h(long j3, int i3, boolean z3, String str, zzd zzdVar) {
        this.f5871a = j3;
        this.f5872b = i3;
        this.f5873c = z3;
        this.d = str;
        this.f5874e = zzdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0812h)) {
            return false;
        }
        C0812h c0812h = (C0812h) obj;
        if (this.f5871a != c0812h.f5871a || this.f5872b != c0812h.f5872b || this.f5873c != c0812h.f5873c || !F.k(this.d, c0812h.d) || !F.k(this.f5874e, c0812h.f5874e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f5871a), Integer.valueOf(this.f5872b), Boolean.valueOf(this.f5873c)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LastLocationRequest[");
        long j3 = this.f5871a;
        if (j3 != Long.MAX_VALUE) {
            sb.append("maxAge=");
            zzdj.zzb(j3, sb);
        }
        int i3 = this.f5872b;
        if (i3 != 0) {
            sb.append(", ");
            sb.append(u.d(i3));
        }
        if (this.f5873c) {
            sb.append(", bypass");
        }
        String str = this.d;
        if (str != null) {
            sb.append(", moduleId=");
            sb.append(str);
        }
        zzd zzdVar = this.f5874e;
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
        parcel.writeLong(this.f5871a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f5872b);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f5873c ? 1 : 0);
        AbstractC0822g.C(parcel, 4, this.d, false);
        AbstractC0822g.B(parcel, 5, this.f5874e, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
