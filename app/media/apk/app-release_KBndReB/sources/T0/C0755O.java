package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.O  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0755O extends AbstractC0557a {
    public static final Parcelable.Creator<C0755O> CREATOR = new C0760U(6);

    /* renamed from: a  reason: collision with root package name */
    public final int f5722a;

    /* renamed from: b  reason: collision with root package name */
    public final short f5723b;

    /* renamed from: c  reason: collision with root package name */
    public final short f5724c;

    public C0755O(int i3, short s2, short s3) {
        this.f5722a = i3;
        this.f5723b = s2;
        this.f5724c = s3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0755O)) {
            return false;
        }
        C0755O c0755o = (C0755O) obj;
        if (this.f5722a != c0755o.f5722a || this.f5723b != c0755o.f5723b || this.f5724c != c0755o.f5724c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5722a), Short.valueOf(this.f5723b), Short.valueOf(this.f5724c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5722a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f5723b);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f5724c);
        AbstractC0822g.L(H2, parcel);
    }
}
