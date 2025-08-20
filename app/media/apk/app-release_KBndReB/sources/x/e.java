package X;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import j0.AbstractC0586b;
import j0.C0585a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class e extends zzbz {
    public static final Parcelable.Creator<e> CREATOR = new C0867G(25);

    /* renamed from: i  reason: collision with root package name */
    public static final HashMap f2223i;

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f2224a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2225b;

    /* renamed from: c  reason: collision with root package name */
    public f f2226c;
    public String d;

    /* renamed from: e  reason: collision with root package name */
    public String f2227e;

    /* renamed from: f  reason: collision with root package name */
    public final String f2228f;

    static {
        HashMap hashMap = new HashMap();
        f2223i = hashMap;
        hashMap.put("authenticatorInfo", new C0585a(11, false, 11, false, "authenticatorInfo", 2, f.class));
        hashMap.put("signature", new C0585a(7, false, 7, false, "signature", 3, null));
        hashMap.put("package", new C0585a(7, false, 7, false, "package", 4, null));
    }

    public e(HashSet hashSet, int i3, f fVar, String str, String str2, String str3) {
        this.f2224a = hashSet;
        this.f2225b = i3;
        this.f2226c = fVar;
        this.d = str;
        this.f2227e = str2;
        this.f2228f = str3;
    }

    @Override // j0.AbstractC0586b
    public final void addConcreteTypeInternal(C0585a c0585a, String str, AbstractC0586b abstractC0586b) {
        int i3 = c0585a.f5274i;
        if (i3 == 2) {
            this.f2226c = (f) abstractC0586b;
            this.f2224a.add(Integer.valueOf(i3));
            return;
        }
        throw new IllegalArgumentException(String.format("Field with id=%d is not a known custom type. Found %s", Integer.valueOf(i3), abstractC0586b.getClass().getCanonicalName()));
    }

    @Override // j0.AbstractC0586b
    public final /* synthetic */ Map getFieldMappings() {
        return f2223i;
    }

    @Override // j0.AbstractC0586b
    public final Object getFieldValue(C0585a c0585a) {
        int i3 = c0585a.f5274i;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        return this.f2227e;
                    }
                    throw new IllegalStateException("Unknown SafeParcelable id=" + c0585a.f5274i);
                }
                return this.d;
            }
            return this.f2226c;
        }
        return Integer.valueOf(this.f2225b);
    }

    @Override // j0.AbstractC0586b
    public final boolean isFieldSet(C0585a c0585a) {
        return this.f2224a.contains(Integer.valueOf(c0585a.f5274i));
    }

    @Override // j0.AbstractC0586b
    public final void setStringInternal(C0585a c0585a, String str, String str2) {
        int i3 = c0585a.f5274i;
        if (i3 != 3) {
            if (i3 == 4) {
                this.f2227e = str2;
            } else {
                throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string.", Integer.valueOf(i3)));
            }
        } else {
            this.d = str2;
        }
        this.f2224a.add(Integer.valueOf(i3));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        HashSet hashSet = this.f2224a;
        if (hashSet.contains(1)) {
            AbstractC0822g.N(parcel, 1, 4);
            parcel.writeInt(this.f2225b);
        }
        if (hashSet.contains(2)) {
            AbstractC0822g.B(parcel, 2, this.f2226c, i3, true);
        }
        if (hashSet.contains(3)) {
            AbstractC0822g.C(parcel, 3, this.d, true);
        }
        if (hashSet.contains(4)) {
            AbstractC0822g.C(parcel, 4, this.f2227e, true);
        }
        if (hashSet.contains(5)) {
            AbstractC0822g.C(parcel, 5, this.f2228f, true);
        }
        AbstractC0822g.L(H2, parcel);
    }
}
