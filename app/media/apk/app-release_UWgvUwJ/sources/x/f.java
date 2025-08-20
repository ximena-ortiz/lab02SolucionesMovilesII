package X;

import W0.z;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import j0.C0585a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class f extends zzbz {
    public static final Parcelable.Creator<f> CREATOR = new C0867G(26);

    /* renamed from: j  reason: collision with root package name */
    public static final HashMap f2229j;

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f2230a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2231b;

    /* renamed from: c  reason: collision with root package name */
    public String f2232c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public byte[] f2233e;

    /* renamed from: f  reason: collision with root package name */
    public final PendingIntent f2234f;

    /* renamed from: i  reason: collision with root package name */
    public final a f2235i;

    static {
        HashMap hashMap = new HashMap();
        f2229j = hashMap;
        hashMap.put("accountType", new C0585a(7, false, 7, false, "accountType", 2, null));
        hashMap.put("status", new C0585a(0, false, 0, false, "status", 3, null));
        hashMap.put("transferBytes", new C0585a(8, false, 8, false, "transferBytes", 4, null));
    }

    public f(HashSet hashSet, int i3, String str, int i4, byte[] bArr, PendingIntent pendingIntent, a aVar) {
        this.f2230a = hashSet;
        this.f2231b = i3;
        this.f2232c = str;
        this.d = i4;
        this.f2233e = bArr;
        this.f2234f = pendingIntent;
        this.f2235i = aVar;
    }

    @Override // j0.AbstractC0586b
    public final /* synthetic */ Map getFieldMappings() {
        return f2229j;
    }

    @Override // j0.AbstractC0586b
    public final Object getFieldValue(C0585a c0585a) {
        int i3 = c0585a.f5274i;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        return this.f2233e;
                    }
                    throw new IllegalStateException("Unknown SafeParcelable id=" + c0585a.f5274i);
                }
                return Integer.valueOf(this.d);
            }
            return this.f2232c;
        }
        return Integer.valueOf(this.f2231b);
    }

    @Override // j0.AbstractC0586b
    public final boolean isFieldSet(C0585a c0585a) {
        return this.f2230a.contains(Integer.valueOf(c0585a.f5274i));
    }

    @Override // j0.AbstractC0586b
    public final void setDecodedBytesInternal(C0585a c0585a, String str, byte[] bArr) {
        int i3 = c0585a.f5274i;
        if (i3 == 4) {
            this.f2233e = bArr;
            this.f2230a.add(Integer.valueOf(i3));
            return;
        }
        throw new IllegalArgumentException(z.e("Field with id=", i3, " is not known to be an byte array."));
    }

    @Override // j0.AbstractC0586b
    public final void setIntegerInternal(C0585a c0585a, String str, int i3) {
        int i4 = c0585a.f5274i;
        if (i4 == 3) {
            this.d = i3;
            this.f2230a.add(Integer.valueOf(i4));
            return;
        }
        throw new IllegalArgumentException(z.e("Field with id=", i4, " is not known to be an int."));
    }

    @Override // j0.AbstractC0586b
    public final void setStringInternal(C0585a c0585a, String str, String str2) {
        int i3 = c0585a.f5274i;
        if (i3 == 2) {
            this.f2232c = str2;
            this.f2230a.add(Integer.valueOf(i3));
            return;
        }
        throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string.", Integer.valueOf(i3)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        HashSet hashSet = this.f2230a;
        if (hashSet.contains(1)) {
            AbstractC0822g.N(parcel, 1, 4);
            parcel.writeInt(this.f2231b);
        }
        if (hashSet.contains(2)) {
            AbstractC0822g.C(parcel, 2, this.f2232c, true);
        }
        if (hashSet.contains(3)) {
            int i4 = this.d;
            AbstractC0822g.N(parcel, 3, 4);
            parcel.writeInt(i4);
        }
        if (hashSet.contains(4)) {
            AbstractC0822g.t(parcel, 4, this.f2233e, true);
        }
        if (hashSet.contains(5)) {
            AbstractC0822g.B(parcel, 5, this.f2234f, i3, true);
        }
        if (hashSet.contains(6)) {
            AbstractC0822g.B(parcel, 6, this.f2235i, i3, true);
        }
        AbstractC0822g.L(H2, parcel);
    }
}
