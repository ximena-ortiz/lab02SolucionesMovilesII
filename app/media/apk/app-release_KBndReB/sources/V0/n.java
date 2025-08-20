package v0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class n extends AbstractC0557a implements com.google.android.gms.common.api.s {
    public static final Parcelable.Creator<n> CREATOR = new u0.i(2);

    /* renamed from: a  reason: collision with root package name */
    public final Status f5879a;

    /* renamed from: b  reason: collision with root package name */
    public final o f5880b;

    public n(Status status, o oVar) {
        this.f5879a = status;
        this.f5880b = oVar;
    }

    @Override // com.google.android.gms.common.api.s
    public final Status getStatus() {
        return this.f5879a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 1, this.f5879a, i3, false);
        AbstractC0822g.B(parcel, 2, this.f5880b, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
