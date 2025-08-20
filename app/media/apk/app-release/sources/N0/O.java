package N0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import f0.InterfaceC0558b;
import java.util.ArrayList;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class O implements InterfaceC0558b {
    public static final Parcelable.Creator<O> CREATOR = new C0070b(7);

    /* renamed from: a  reason: collision with root package name */
    public final C0073e f1130a;

    /* renamed from: b  reason: collision with root package name */
    public final N f1131b;

    /* renamed from: c  reason: collision with root package name */
    public final M0.K f1132c;

    public O(C0073e c0073e) {
        com.google.android.gms.common.internal.F.h(c0073e);
        this.f1130a = c0073e;
        ArrayList arrayList = c0073e.f1145e;
        this.f1131b = null;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (!TextUtils.isEmpty(((C0071c) arrayList.get(i3)).f1141k)) {
                this.f1131b = new N(((C0071c) arrayList.get(i3)).f1135b, ((C0071c) arrayList.get(i3)).f1141k, c0073e.f1150l);
            }
        }
        if (this.f1131b == null) {
            this.f1131b = new N(c0073e.f1150l);
        }
        this.f1132c = c0073e.f1151m;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 1, this.f1130a, i3, false);
        AbstractC0822g.B(parcel, 2, this.f1131b, i3, false);
        AbstractC0822g.B(parcel, 3, this.f1132c, i3, false);
        AbstractC0822g.L(H2, parcel);
    }

    public O(C0073e c0073e, N n3, M0.K k3) {
        this.f1130a = c0073e;
        this.f1131b = n3;
        this.f1132c = k3;
    }
}
