package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0774f extends AbstractC0557a {
    public static final Parcelable.Creator<C0774f> CREATOR = new C0760U(8);

    /* renamed from: a  reason: collision with root package name */
    public final C0790v f5746a;

    /* renamed from: b  reason: collision with root package name */
    public final C0767a0 f5747b;

    /* renamed from: c  reason: collision with root package name */
    public final C0753M f5748c;
    public final C0771c0 d;

    /* renamed from: e  reason: collision with root package name */
    public final C0756P f5749e;

    /* renamed from: f  reason: collision with root package name */
    public final C0757Q f5750f;

    /* renamed from: i  reason: collision with root package name */
    public final C0769b0 f5751i;

    /* renamed from: j  reason: collision with root package name */
    public final C0758S f5752j;

    /* renamed from: k  reason: collision with root package name */
    public final C0791w f5753k;

    /* renamed from: l  reason: collision with root package name */
    public final C0759T f5754l;

    public C0774f(C0790v c0790v, C0767a0 c0767a0, C0753M c0753m, C0771c0 c0771c0, C0756P c0756p, C0757Q c0757q, C0769b0 c0769b0, C0758S c0758s, C0791w c0791w, C0759T c0759t) {
        this.f5746a = c0790v;
        this.f5748c = c0753m;
        this.f5747b = c0767a0;
        this.d = c0771c0;
        this.f5749e = c0756p;
        this.f5750f = c0757q;
        this.f5751i = c0769b0;
        this.f5752j = c0758s;
        this.f5753k = c0791w;
        this.f5754l = c0759t;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0774f)) {
            return false;
        }
        C0774f c0774f = (C0774f) obj;
        if (!com.google.android.gms.common.internal.F.k(this.f5746a, c0774f.f5746a) || !com.google.android.gms.common.internal.F.k(this.f5747b, c0774f.f5747b) || !com.google.android.gms.common.internal.F.k(this.f5748c, c0774f.f5748c) || !com.google.android.gms.common.internal.F.k(this.d, c0774f.d) || !com.google.android.gms.common.internal.F.k(this.f5749e, c0774f.f5749e) || !com.google.android.gms.common.internal.F.k(this.f5750f, c0774f.f5750f) || !com.google.android.gms.common.internal.F.k(this.f5751i, c0774f.f5751i) || !com.google.android.gms.common.internal.F.k(this.f5752j, c0774f.f5752j) || !com.google.android.gms.common.internal.F.k(this.f5753k, c0774f.f5753k) || !com.google.android.gms.common.internal.F.k(this.f5754l, c0774f.f5754l)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5746a, this.f5747b, this.f5748c, this.d, this.f5749e, this.f5750f, this.f5751i, this.f5752j, this.f5753k, this.f5754l});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 2, this.f5746a, i3, false);
        AbstractC0822g.B(parcel, 3, this.f5747b, i3, false);
        AbstractC0822g.B(parcel, 4, this.f5748c, i3, false);
        AbstractC0822g.B(parcel, 5, this.d, i3, false);
        AbstractC0822g.B(parcel, 6, this.f5749e, i3, false);
        AbstractC0822g.B(parcel, 7, this.f5750f, i3, false);
        AbstractC0822g.B(parcel, 8, this.f5751i, i3, false);
        AbstractC0822g.B(parcel, 9, this.f5752j, i3, false);
        AbstractC0822g.B(parcel, 10, this.f5753k, i3, false);
        AbstractC0822g.B(parcel, 11, this.f5754l, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
