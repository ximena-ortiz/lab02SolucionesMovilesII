package B0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.s;
import f0.AbstractC0557a;
import java.util.ArrayList;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class e extends AbstractC0557a implements s {
    public static final Parcelable.Creator<e> CREATOR = new C0867G(2);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f67a;

    /* renamed from: b  reason: collision with root package name */
    public final String f68b;

    public e(String str, ArrayList arrayList) {
        this.f67a = arrayList;
        this.f68b = str;
    }

    @Override // com.google.android.gms.common.api.s
    public final Status getStatus() {
        if (this.f68b != null) {
            return Status.f3927e;
        }
        return Status.f3931k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.E(parcel, 1, this.f67a);
        AbstractC0822g.C(parcel, 2, this.f68b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
