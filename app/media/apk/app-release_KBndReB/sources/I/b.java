package I;

import W0.z;
import android.os.Parcel;
import android.util.SparseIntArray;
import i.C0576b;
import i.k;
/* loaded from: classes.dex */
public final class b extends a {
    public final SparseIntArray d;

    /* renamed from: e  reason: collision with root package name */
    public final Parcel f696e;

    /* renamed from: f  reason: collision with root package name */
    public final int f697f;

    /* renamed from: g  reason: collision with root package name */
    public final int f698g;

    /* renamed from: h  reason: collision with root package name */
    public final String f699h;

    /* renamed from: i  reason: collision with root package name */
    public int f700i;

    /* renamed from: j  reason: collision with root package name */
    public int f701j;

    /* renamed from: k  reason: collision with root package name */
    public int f702k;

    /* JADX WARN: Type inference failed for: r5v0, types: [i.k, i.b] */
    /* JADX WARN: Type inference failed for: r6v0, types: [i.k, i.b] */
    /* JADX WARN: Type inference failed for: r7v0, types: [i.k, i.b] */
    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new k(), new k(), new k());
    }

    @Override // I.a
    public final b a() {
        Parcel parcel = this.f696e;
        int dataPosition = parcel.dataPosition();
        int i3 = this.f701j;
        if (i3 == this.f697f) {
            i3 = this.f698g;
        }
        return new b(parcel, dataPosition, i3, z.h(new StringBuilder(), this.f699h, "  "), this.f693a, this.f694b, this.f695c);
    }

    @Override // I.a
    public final boolean e(int i3) {
        while (this.f701j < this.f698g) {
            int i4 = this.f702k;
            if (i4 == i3) {
                return true;
            }
            if (String.valueOf(i4).compareTo(String.valueOf(i3)) > 0) {
                return false;
            }
            int i5 = this.f701j;
            Parcel parcel = this.f696e;
            parcel.setDataPosition(i5);
            int readInt = parcel.readInt();
            this.f702k = parcel.readInt();
            this.f701j += readInt;
        }
        if (this.f702k != i3) {
            return false;
        }
        return true;
    }

    @Override // I.a
    public final void h(int i3) {
        int i4 = this.f700i;
        SparseIntArray sparseIntArray = this.d;
        Parcel parcel = this.f696e;
        if (i4 >= 0) {
            int i5 = sparseIntArray.get(i4);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i5);
            parcel.writeInt(dataPosition - i5);
            parcel.setDataPosition(dataPosition);
        }
        this.f700i = i3;
        sparseIntArray.put(i3, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i3);
    }

    public b(Parcel parcel, int i3, int i4, String str, C0576b c0576b, C0576b c0576b2, C0576b c0576b3) {
        super(c0576b, c0576b2, c0576b3);
        this.d = new SparseIntArray();
        this.f700i = -1;
        this.f702k = -1;
        this.f696e = parcel;
        this.f697f = i3;
        this.f698g = i4;
        this.f701j = i3;
        this.f699h = str;
    }
}
