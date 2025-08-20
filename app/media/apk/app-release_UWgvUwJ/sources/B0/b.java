package B0;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.s;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class b extends AbstractC0557a implements s {
    public static final Parcelable.Creator<b> CREATOR = new C0867G(1);

    /* renamed from: a  reason: collision with root package name */
    public final int f64a;

    /* renamed from: b  reason: collision with root package name */
    public final int f65b;

    /* renamed from: c  reason: collision with root package name */
    public final Intent f66c;

    public b(int i3, int i4, Intent intent) {
        this.f64a = i3;
        this.f65b = i4;
        this.f66c = intent;
    }

    @Override // com.google.android.gms.common.api.s
    public final Status getStatus() {
        if (this.f65b == 0) {
            return Status.f3927e;
        }
        return Status.f3931k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f64a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f65b);
        AbstractC0822g.B(parcel, 3, this.f66c, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
