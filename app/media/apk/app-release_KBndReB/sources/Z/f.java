package Z;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class f extends AbstractC0557a {
    public static final Parcelable.Creator<f> CREATOR = new Y.b(5);

    /* renamed from: a  reason: collision with root package name */
    public final e f2600a;

    /* renamed from: b  reason: collision with root package name */
    public final b f2601b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2602c;
    public final boolean d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2603e;

    /* renamed from: f  reason: collision with root package name */
    public final d f2604f;

    /* renamed from: i  reason: collision with root package name */
    public final c f2605i;

    public f(e eVar, b bVar, String str, boolean z3, int i3, d dVar, c cVar) {
        F.h(eVar);
        this.f2600a = eVar;
        F.h(bVar);
        this.f2601b = bVar;
        this.f2602c = str;
        this.d = z3;
        this.f2603e = i3;
        this.f2604f = dVar == null ? new d(false, null, null) : dVar;
        this.f2605i = cVar == null ? new c(null, false) : cVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!F.k(this.f2600a, fVar.f2600a) || !F.k(this.f2601b, fVar.f2601b) || !F.k(this.f2604f, fVar.f2604f) || !F.k(this.f2605i, fVar.f2605i) || !F.k(this.f2602c, fVar.f2602c) || this.d != fVar.d || this.f2603e != fVar.f2603e) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2600a, this.f2601b, this.f2604f, this.f2605i, this.f2602c, Boolean.valueOf(this.d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 1, this.f2600a, i3, false);
        AbstractC0822g.B(parcel, 2, this.f2601b, i3, false);
        AbstractC0822g.C(parcel, 3, this.f2602c, false);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.f2603e);
        AbstractC0822g.B(parcel, 6, this.f2604f, i3, false);
        AbstractC0822g.B(parcel, 7, this.f2605i, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
