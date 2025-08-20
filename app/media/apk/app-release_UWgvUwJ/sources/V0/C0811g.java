package v0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.ArrayList;
import w0.AbstractC0822g;
/* renamed from: v0.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0811g extends AbstractC0557a {
    public static final Parcelable.Creator<C0811g> CREATOR = new u0.i(11);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5868a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5869b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5870c;
    public final String d;

    public C0811g(ArrayList arrayList, int i3, String str, String str2) {
        this.f5868a = arrayList;
        this.f5869b = i3;
        this.f5870c = str;
        this.d = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GeofencingRequest[geofences=");
        sb.append(this.f5868a);
        sb.append(", initialTrigger=");
        sb.append(this.f5869b);
        sb.append(", tag=");
        sb.append(this.f5870c);
        sb.append(", attributionTag=");
        return W0.z.h(sb, this.d, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.G(parcel, 1, this.f5868a, false);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f5869b);
        AbstractC0822g.C(parcel, 3, this.f5870c, false);
        AbstractC0822g.C(parcel, 4, this.d, false);
        AbstractC0822g.L(H2, parcel);
    }
}
