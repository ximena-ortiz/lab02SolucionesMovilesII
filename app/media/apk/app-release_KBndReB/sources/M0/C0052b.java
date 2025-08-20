package M0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
import y0.C0867G;
/* renamed from: M0.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0052b extends AbstractC0557a {
    public static final Parcelable.Creator<C0052b> CREATOR = new C0867G(15);

    /* renamed from: a  reason: collision with root package name */
    public final String f995a;

    /* renamed from: b  reason: collision with root package name */
    public final String f996b;

    /* renamed from: c  reason: collision with root package name */
    public final String f997c;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f998e;

    /* renamed from: f  reason: collision with root package name */
    public final String f999f;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f1000i;

    /* renamed from: j  reason: collision with root package name */
    public String f1001j;

    /* renamed from: k  reason: collision with root package name */
    public int f1002k;

    /* renamed from: l  reason: collision with root package name */
    public final String f1003l;

    /* renamed from: m  reason: collision with root package name */
    public final String f1004m;

    public C0052b(C0051a c0051a) {
        this.f995a = c0051a.f988a;
        this.f996b = c0051a.f989b;
        this.f997c = null;
        this.d = c0051a.f990c;
        this.f998e = c0051a.d;
        this.f999f = c0051a.f991e;
        this.f1000i = c0051a.f992f;
        this.f1003l = c0051a.f993g;
        this.f1004m = c0051a.f994h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f995a, false);
        AbstractC0822g.C(parcel, 2, this.f996b, false);
        AbstractC0822g.C(parcel, 3, this.f997c, false);
        AbstractC0822g.C(parcel, 4, this.d, false);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.f998e ? 1 : 0);
        AbstractC0822g.C(parcel, 6, this.f999f, false);
        AbstractC0822g.N(parcel, 7, 4);
        parcel.writeInt(this.f1000i ? 1 : 0);
        AbstractC0822g.C(parcel, 8, this.f1001j, false);
        int i4 = this.f1002k;
        AbstractC0822g.N(parcel, 9, 4);
        parcel.writeInt(i4);
        AbstractC0822g.C(parcel, 10, this.f1003l, false);
        AbstractC0822g.C(parcel, 11, this.f1004m, false);
        AbstractC0822g.L(H2, parcel);
    }

    public C0052b(String str, String str2, String str3, String str4, boolean z3, String str5, boolean z4, String str6, int i3, String str7, String str8) {
        this.f995a = str;
        this.f996b = str2;
        this.f997c = str3;
        this.d = str4;
        this.f998e = z3;
        this.f999f = str5;
        this.f1000i = z4;
        this.f1001j = str6;
        this.f1002k = i3;
        this.f1003l = str7;
        this.f1004m = str8;
    }
}
