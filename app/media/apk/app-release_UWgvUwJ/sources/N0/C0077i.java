package N0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.ArrayList;
import w0.AbstractC0822g;
/* renamed from: N0.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0077i extends AbstractC0557a {
    public static final Parcelable.Creator<C0077i> CREATOR = new C0070b(4);

    /* renamed from: a  reason: collision with root package name */
    public String f1162a;

    /* renamed from: b  reason: collision with root package name */
    public String f1163b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f1164c;
    public ArrayList d;

    /* renamed from: e  reason: collision with root package name */
    public C0073e f1165e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f1162a, false);
        AbstractC0822g.C(parcel, 2, this.f1163b, false);
        AbstractC0822g.G(parcel, 3, this.f1164c, false);
        AbstractC0822g.G(parcel, 4, this.d, false);
        AbstractC0822g.B(parcel, 5, this.f1165e, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
