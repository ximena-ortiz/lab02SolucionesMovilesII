package y0;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import f0.AbstractC0557a;
import java.util.ArrayList;
import w0.AbstractC0822g;
/* renamed from: y0.v  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0889v extends AbstractC0557a {
    public static final Parcelable.Creator<C0889v> CREATOR = new C0866F(9);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f6275a;

    /* renamed from: b  reason: collision with root package name */
    public float f6276b;

    /* renamed from: c  reason: collision with root package name */
    public int f6277c;
    public float d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6278e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6279f;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6280i;

    /* renamed from: j  reason: collision with root package name */
    public C0871d f6281j;

    /* renamed from: k  reason: collision with root package name */
    public C0871d f6282k;

    /* renamed from: l  reason: collision with root package name */
    public int f6283l;

    /* renamed from: m  reason: collision with root package name */
    public ArrayList f6284m;

    /* renamed from: n  reason: collision with root package name */
    public final ArrayList f6285n;

    public C0889v() {
        this.f6276b = 10.0f;
        this.f6277c = -16777216;
        this.d = 0.0f;
        this.f6278e = true;
        this.f6279f = false;
        this.f6280i = false;
        this.f6281j = new C0870c(0);
        this.f6282k = new C0870c(0);
        this.f6283l = 0;
        this.f6284m = null;
        this.f6285n = new ArrayList();
        this.f6275a = new ArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.G(parcel, 2, this.f6275a, false);
        float f3 = this.f6276b;
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeFloat(f3);
        int i4 = this.f6277c;
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(i4);
        float f4 = this.d;
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeFloat(f4);
        boolean z3 = this.f6278e;
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = this.f6279f;
        AbstractC0822g.N(parcel, 7, 4);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z5 = this.f6280i;
        AbstractC0822g.N(parcel, 8, 4);
        parcel.writeInt(z5 ? 1 : 0);
        AbstractC0822g.B(parcel, 9, this.f6281j.h(), i3, false);
        AbstractC0822g.B(parcel, 10, this.f6282k.h(), i3, false);
        int i5 = this.f6283l;
        AbstractC0822g.N(parcel, 11, 4);
        parcel.writeInt(i5);
        AbstractC0822g.G(parcel, 12, this.f6284m, false);
        ArrayList<C0892y> arrayList = this.f6285n;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (C0892y c0892y : arrayList) {
            C0891x c0891x = c0892y.f6291a;
            float f5 = c0891x.f6287a;
            Pair pair = new Pair(Integer.valueOf(c0891x.f6288b), Integer.valueOf(c0891x.f6289c));
            arrayList2.add(new C0892y(new C0891x(this.f6276b, ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), this.f6278e, c0891x.f6290e), c0892y.f6292b));
        }
        AbstractC0822g.G(parcel, 13, arrayList2, false);
        AbstractC0822g.L(H2, parcel);
    }

    public C0889v(ArrayList arrayList, float f3, int i3, float f4, boolean z3, boolean z4, boolean z5, C0871d c0871d, C0871d c0871d2, int i4, ArrayList arrayList2, ArrayList arrayList3) {
        this.f6276b = 10.0f;
        this.f6277c = -16777216;
        this.d = 0.0f;
        this.f6278e = true;
        this.f6279f = false;
        this.f6280i = false;
        this.f6281j = new C0870c(0);
        this.f6282k = new C0870c(0);
        this.f6283l = 0;
        this.f6284m = null;
        this.f6285n = new ArrayList();
        this.f6275a = arrayList;
        this.f6276b = f3;
        this.f6277c = i3;
        this.d = f4;
        this.f6278e = z3;
        this.f6279f = z4;
        this.f6280i = z5;
        if (c0871d != null) {
            this.f6281j = c0871d;
        }
        if (c0871d2 != null) {
            this.f6282k = c0871d2;
        }
        this.f6283l = i4;
        this.f6284m = arrayList2;
        if (arrayList3 != null) {
            this.f6285n = arrayList3;
        }
    }
}
