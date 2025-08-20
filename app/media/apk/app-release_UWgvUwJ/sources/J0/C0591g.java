package j0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: j0.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0591g extends AbstractC0557a {
    public static final Parcelable.Creator<C0591g> CREATOR = new d0.c(9);

    /* renamed from: a  reason: collision with root package name */
    public final int f5288a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5289b;

    /* renamed from: c  reason: collision with root package name */
    public final C0585a f5290c;

    public C0591g(C0585a c0585a, String str) {
        this.f5288a = 1;
        this.f5289b = str;
        this.f5290c = c0585a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5288a);
        AbstractC0822g.C(parcel, 2, this.f5289b, false);
        AbstractC0822g.B(parcel, 3, this.f5290c, i3, false);
        AbstractC0822g.L(H2, parcel);
    }

    public C0591g(C0585a c0585a, String str, int i3) {
        this.f5288a = i3;
        this.f5289b = str;
        this.f5290c = c0585a;
    }
}
