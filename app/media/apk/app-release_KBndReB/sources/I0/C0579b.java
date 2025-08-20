package i0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: i0.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0579b extends AbstractC0557a {
    public static final Parcelable.Creator<C0579b> CREATOR = new d0.c(6);

    /* renamed from: a  reason: collision with root package name */
    public final int f4941a;

    /* renamed from: b  reason: collision with root package name */
    public final C0578a f4942b;

    public C0579b(int i3, C0578a c0578a) {
        this.f4941a = i3;
        this.f4942b = c0578a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f4941a);
        AbstractC0822g.B(parcel, 2, this.f4942b, i3, false);
        AbstractC0822g.L(H2, parcel);
    }

    public C0579b(C0578a c0578a) {
        this.f4941a = 1;
        this.f4942b = c0578a;
    }
}
