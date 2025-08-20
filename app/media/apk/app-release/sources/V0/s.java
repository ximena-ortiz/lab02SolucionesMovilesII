package v0;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class s extends AbstractC0557a {
    public static final Parcelable.Creator<s> CREATOR = new u0.i(7);

    /* renamed from: a  reason: collision with root package name */
    public final long f5894a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f5895b;

    /* renamed from: c  reason: collision with root package name */
    public final WorkSource f5896c;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public final int[] f5897e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f5898f;

    /* renamed from: i  reason: collision with root package name */
    public final String f5899i;

    /* renamed from: j  reason: collision with root package name */
    public final long f5900j;

    /* renamed from: k  reason: collision with root package name */
    public String f5901k;

    public s(long j3, boolean z3, WorkSource workSource, String str, int[] iArr, boolean z4, String str2, long j4, String str3) {
        this.f5894a = j3;
        this.f5895b = z3;
        this.f5896c = workSource;
        this.d = str;
        this.f5897e = iArr;
        this.f5898f = z4;
        this.f5899i = str2;
        this.f5900j = j4;
        this.f5901k = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        F.h(parcel);
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 8);
        parcel.writeLong(this.f5894a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f5895b ? 1 : 0);
        AbstractC0822g.B(parcel, 3, this.f5896c, i3, false);
        AbstractC0822g.C(parcel, 4, this.d, false);
        AbstractC0822g.y(parcel, 5, this.f5897e, false);
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeInt(this.f5898f ? 1 : 0);
        AbstractC0822g.C(parcel, 7, this.f5899i, false);
        AbstractC0822g.N(parcel, 8, 8);
        parcel.writeLong(this.f5900j);
        AbstractC0822g.C(parcel, 9, this.f5901k, false);
        AbstractC0822g.L(H2, parcel);
    }
}
