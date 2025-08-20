package y0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.ArrayList;
import w0.AbstractC0822g;
/* renamed from: y0.t  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0887t extends AbstractC0557a {
    public static final Parcelable.Creator<C0887t> CREATOR = new C0867G(0);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f6264a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f6265b;

    /* renamed from: c  reason: collision with root package name */
    public float f6266c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public int f6267e;

    /* renamed from: f  reason: collision with root package name */
    public float f6268f;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6269i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6270j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f6271k;

    /* renamed from: l  reason: collision with root package name */
    public final int f6272l;

    /* renamed from: m  reason: collision with root package name */
    public final ArrayList f6273m;

    public C0887t() {
        this.f6266c = 10.0f;
        this.d = -16777216;
        this.f6267e = 0;
        this.f6268f = 0.0f;
        this.f6269i = true;
        this.f6270j = false;
        this.f6271k = false;
        this.f6272l = 0;
        this.f6273m = null;
        this.f6264a = new ArrayList();
        this.f6265b = new ArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.G(parcel, 2, this.f6264a, false);
        ArrayList arrayList = this.f6265b;
        if (arrayList != null) {
            int H3 = AbstractC0822g.H(3, parcel);
            parcel.writeList(arrayList);
            AbstractC0822g.L(H3, parcel);
        }
        float f3 = this.f6266c;
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeFloat(f3);
        int i4 = this.d;
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(i4);
        int i5 = this.f6267e;
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeInt(i5);
        float f4 = this.f6268f;
        AbstractC0822g.N(parcel, 7, 4);
        parcel.writeFloat(f4);
        boolean z3 = this.f6269i;
        AbstractC0822g.N(parcel, 8, 4);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = this.f6270j;
        AbstractC0822g.N(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z5 = this.f6271k;
        AbstractC0822g.N(parcel, 10, 4);
        parcel.writeInt(z5 ? 1 : 0);
        AbstractC0822g.N(parcel, 11, 4);
        parcel.writeInt(this.f6272l);
        AbstractC0822g.G(parcel, 12, this.f6273m, false);
        AbstractC0822g.L(H2, parcel);
    }

    public C0887t(ArrayList arrayList, ArrayList arrayList2, float f3, int i3, int i4, float f4, boolean z3, boolean z4, boolean z5, int i5, ArrayList arrayList3) {
        this.f6264a = arrayList;
        this.f6265b = arrayList2;
        this.f6266c = f3;
        this.d = i3;
        this.f6267e = i4;
        this.f6268f = f4;
        this.f6269i = z3;
        this.f6270j = z4;
        this.f6271k = z5;
        this.f6272l = i5;
        this.f6273m = arrayList3;
    }
}
