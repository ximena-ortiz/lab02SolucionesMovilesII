package y;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
/* renamed from: y.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0839b implements Parcelable {
    public static final Parcelable.Creator<C0839b> CREATOR = new u0.i(18);

    /* renamed from: a  reason: collision with root package name */
    public final int[] f6074a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f6075b;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f6076c;
    public final int[] d;

    /* renamed from: e  reason: collision with root package name */
    public final int f6077e;

    /* renamed from: f  reason: collision with root package name */
    public final String f6078f;

    /* renamed from: i  reason: collision with root package name */
    public final int f6079i;

    /* renamed from: j  reason: collision with root package name */
    public final int f6080j;

    /* renamed from: k  reason: collision with root package name */
    public final CharSequence f6081k;

    /* renamed from: l  reason: collision with root package name */
    public final int f6082l;

    /* renamed from: m  reason: collision with root package name */
    public final CharSequence f6083m;

    /* renamed from: n  reason: collision with root package name */
    public final ArrayList f6084n;

    /* renamed from: o  reason: collision with root package name */
    public final ArrayList f6085o;

    /* renamed from: p  reason: collision with root package name */
    public final boolean f6086p;

    public C0839b(C0838a c0838a) {
        int size = c0838a.f6057a.size();
        this.f6074a = new int[size * 6];
        if (c0838a.f6062g) {
            this.f6075b = new ArrayList(size);
            this.f6076c = new int[size];
            this.d = new int[size];
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                P p3 = (P) c0838a.f6057a.get(i4);
                int i5 = i3 + 1;
                this.f6074a[i3] = p3.f6042a;
                ArrayList arrayList = this.f6075b;
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = p3.f6043b;
                arrayList.add(abstractComponentCallbacksC0856t != null ? abstractComponentCallbacksC0856t.f6154e : null);
                int[] iArr = this.f6074a;
                iArr[i5] = p3.f6044c ? 1 : 0;
                iArr[i3 + 2] = p3.d;
                iArr[i3 + 3] = p3.f6045e;
                int i6 = i3 + 5;
                iArr[i3 + 4] = p3.f6046f;
                i3 += 6;
                iArr[i6] = p3.f6047g;
                this.f6076c[i4] = p3.f6048h.ordinal();
                this.d[i4] = p3.f6049i.ordinal();
            }
            this.f6077e = c0838a.f6061f;
            this.f6078f = c0838a.f6063h;
            this.f6079i = c0838a.f6073r;
            this.f6080j = c0838a.f6064i;
            this.f6081k = c0838a.f6065j;
            this.f6082l = c0838a.f6066k;
            this.f6083m = c0838a.f6067l;
            this.f6084n = c0838a.f6068m;
            this.f6085o = c0838a.f6069n;
            this.f6086p = c0838a.f6070o;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeIntArray(this.f6074a);
        parcel.writeStringList(this.f6075b);
        parcel.writeIntArray(this.f6076c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.f6077e);
        parcel.writeString(this.f6078f);
        parcel.writeInt(this.f6079i);
        parcel.writeInt(this.f6080j);
        TextUtils.writeToParcel(this.f6081k, parcel, 0);
        parcel.writeInt(this.f6082l);
        TextUtils.writeToParcel(this.f6083m, parcel, 0);
        parcel.writeStringList(this.f6084n);
        parcel.writeStringList(this.f6085o);
        parcel.writeInt(this.f6086p ? 1 : 0);
    }

    public C0839b(Parcel parcel) {
        this.f6074a = parcel.createIntArray();
        this.f6075b = parcel.createStringArrayList();
        this.f6076c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.f6077e = parcel.readInt();
        this.f6078f = parcel.readString();
        this.f6079i = parcel.readInt();
        this.f6080j = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f6081k = (CharSequence) creator.createFromParcel(parcel);
        this.f6082l = parcel.readInt();
        this.f6083m = (CharSequence) creator.createFromParcel(parcel);
        this.f6084n = parcel.createStringArrayList();
        this.f6085o = parcel.createStringArrayList();
        this.f6086p = parcel.readInt() != 0;
    }
}
