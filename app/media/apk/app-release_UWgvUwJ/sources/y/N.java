package y;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class N implements Parcelable {
    public static final Parcelable.Creator<N> CREATOR = new u0.i(22);

    /* renamed from: a  reason: collision with root package name */
    public final String f6025a;

    /* renamed from: b  reason: collision with root package name */
    public final String f6026b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f6027c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final int f6028e;

    /* renamed from: f  reason: collision with root package name */
    public final String f6029f;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f6030i;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f6031j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f6032k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f6033l;

    /* renamed from: m  reason: collision with root package name */
    public final int f6034m;

    /* renamed from: n  reason: collision with root package name */
    public final String f6035n;

    /* renamed from: o  reason: collision with root package name */
    public final int f6036o;

    /* renamed from: p  reason: collision with root package name */
    public final boolean f6037p;

    public N(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        this.f6025a = abstractComponentCallbacksC0856t.getClass().getName();
        this.f6026b = abstractComponentCallbacksC0856t.f6154e;
        this.f6027c = abstractComponentCallbacksC0856t.f6163n;
        this.d = abstractComponentCallbacksC0856t.f6171w;
        this.f6028e = abstractComponentCallbacksC0856t.f6172x;
        this.f6029f = abstractComponentCallbacksC0856t.f6173y;
        this.f6030i = abstractComponentCallbacksC0856t.f6136B;
        this.f6031j = abstractComponentCallbacksC0856t.f6161l;
        this.f6032k = abstractComponentCallbacksC0856t.f6135A;
        this.f6033l = abstractComponentCallbacksC0856t.f6174z;
        this.f6034m = abstractComponentCallbacksC0856t.f6146L.ordinal();
        this.f6035n = abstractComponentCallbacksC0856t.f6157h;
        this.f6036o = abstractComponentCallbacksC0856t.f6158i;
        this.f6037p = abstractComponentCallbacksC0856t.f6141G;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f6025a);
        sb.append(" (");
        sb.append(this.f6026b);
        sb.append(")}:");
        if (this.f6027c) {
            sb.append(" fromLayout");
        }
        int i3 = this.f6028e;
        if (i3 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i3));
        }
        String str = this.f6029f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f6030i) {
            sb.append(" retainInstance");
        }
        if (this.f6031j) {
            sb.append(" removing");
        }
        if (this.f6032k) {
            sb.append(" detached");
        }
        if (this.f6033l) {
            sb.append(" hidden");
        }
        String str2 = this.f6035n;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.f6036o);
        }
        if (this.f6037p) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f6025a);
        parcel.writeString(this.f6026b);
        parcel.writeInt(this.f6027c ? 1 : 0);
        parcel.writeInt(this.d);
        parcel.writeInt(this.f6028e);
        parcel.writeString(this.f6029f);
        parcel.writeInt(this.f6030i ? 1 : 0);
        parcel.writeInt(this.f6031j ? 1 : 0);
        parcel.writeInt(this.f6032k ? 1 : 0);
        parcel.writeInt(this.f6033l ? 1 : 0);
        parcel.writeInt(this.f6034m);
        parcel.writeString(this.f6035n);
        parcel.writeInt(this.f6036o);
        parcel.writeInt(this.f6037p ? 1 : 0);
    }

    public N(Parcel parcel) {
        this.f6025a = parcel.readString();
        this.f6026b = parcel.readString();
        this.f6027c = parcel.readInt() != 0;
        this.d = parcel.readInt();
        this.f6028e = parcel.readInt();
        this.f6029f = parcel.readString();
        this.f6030i = parcel.readInt() != 0;
        this.f6031j = parcel.readInt() != 0;
        this.f6032k = parcel.readInt() != 0;
        this.f6033l = parcel.readInt() != 0;
        this.f6034m = parcel.readInt();
        this.f6035n = parcel.readString();
        this.f6036o = parcel.readInt();
        this.f6037p = parcel.readInt() != 0;
    }
}
