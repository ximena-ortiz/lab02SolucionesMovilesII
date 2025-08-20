package y0;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import o0.BinderC0690b;
import w0.AbstractC0822g;
/* renamed from: y0.w  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0890w extends AbstractC0557a {
    public static final Parcelable.Creator<C0890w> CREATOR = new C0866F(10);

    /* renamed from: a  reason: collision with root package name */
    public final C0869b f6286a;

    public C0890w(IBinder iBinder) {
        this.f6286a = new C0869b(BinderC0690b.a(iBinder));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.w(parcel, 2, this.f6286a.f6206a.asBinder());
        AbstractC0822g.L(H2, parcel);
    }
}
