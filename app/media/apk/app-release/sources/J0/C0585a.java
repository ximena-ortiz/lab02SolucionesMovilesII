package j0;

import W1.C0173z;
import android.os.Parcel;
import f0.AbstractC0557a;
import i0.C0578a;
import i0.C0579b;
import w0.AbstractC0822g;
/* renamed from: j0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0585a extends AbstractC0557a {
    public static final C0589e CREATOR = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final int f5269a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5270b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5271c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f5272e;

    /* renamed from: f  reason: collision with root package name */
    public final String f5273f;

    /* renamed from: i  reason: collision with root package name */
    public final int f5274i;

    /* renamed from: j  reason: collision with root package name */
    public final Class f5275j;

    /* renamed from: k  reason: collision with root package name */
    public final String f5276k;

    /* renamed from: l  reason: collision with root package name */
    public C0592h f5277l;

    /* renamed from: m  reason: collision with root package name */
    public final C0578a f5278m;

    public C0585a(int i3, int i4, boolean z3, int i5, boolean z4, String str, int i6, String str2, C0579b c0579b) {
        this.f5269a = i3;
        this.f5270b = i4;
        this.f5271c = z3;
        this.d = i5;
        this.f5272e = z4;
        this.f5273f = str;
        this.f5274i = i6;
        if (str2 == null) {
            this.f5275j = null;
            this.f5276k = null;
        } else {
            this.f5275j = C0588d.class;
            this.f5276k = str2;
        }
        if (c0579b == null) {
            this.f5278m = null;
            return;
        }
        C0578a c0578a = c0579b.f4942b;
        if (c0578a != null) {
            this.f5278m = c0578a;
            return;
        }
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }

    public static C0585a h(int i3, String str) {
        return new C0585a(7, true, 7, true, str, i3, null);
    }

    public final String toString() {
        C0173z c0173z = new C0173z(this);
        c0173z.g(Integer.valueOf(this.f5269a), "versionCode");
        c0173z.g(Integer.valueOf(this.f5270b), "typeIn");
        c0173z.g(Boolean.valueOf(this.f5271c), "typeInArray");
        c0173z.g(Integer.valueOf(this.d), "typeOut");
        c0173z.g(Boolean.valueOf(this.f5272e), "typeOutArray");
        c0173z.g(this.f5273f, "outputFieldName");
        c0173z.g(Integer.valueOf(this.f5274i), "safeParcelFieldId");
        String str = this.f5276k;
        if (str == null) {
            str = null;
        }
        c0173z.g(str, "concreteTypeName");
        Class cls = this.f5275j;
        if (cls != null) {
            c0173z.g(cls.getCanonicalName(), "concreteType.class");
        }
        C0578a c0578a = this.f5278m;
        if (c0578a != null) {
            c0173z.g(c0578a.getClass().getCanonicalName(), "converterName");
        }
        return c0173z.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5269a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f5270b);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f5271c ? 1 : 0);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.d);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.f5272e ? 1 : 0);
        AbstractC0822g.C(parcel, 6, this.f5273f, false);
        AbstractC0822g.N(parcel, 7, 4);
        parcel.writeInt(this.f5274i);
        C0579b c0579b = null;
        String str = this.f5276k;
        if (str == null) {
            str = null;
        }
        AbstractC0822g.C(parcel, 8, str, false);
        C0578a c0578a = this.f5278m;
        if (c0578a != null) {
            if (c0578a instanceof C0578a) {
                c0579b = new C0579b(c0578a);
            } else {
                throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
            }
        }
        AbstractC0822g.B(parcel, 9, c0579b, i3, false);
        AbstractC0822g.L(H2, parcel);
    }

    public C0585a(int i3, boolean z3, int i4, boolean z4, String str, int i5, Class cls) {
        this.f5269a = 1;
        this.f5270b = i3;
        this.f5271c = z3;
        this.d = i4;
        this.f5272e = z4;
        this.f5273f = str;
        this.f5274i = i5;
        this.f5275j = cls;
        if (cls == null) {
            this.f5276k = null;
        } else {
            this.f5276k = cls.getCanonicalName();
        }
        this.f5278m = null;
    }
}
