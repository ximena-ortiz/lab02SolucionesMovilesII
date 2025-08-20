package u0;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Arrays;
import t0.C0760U;
import w0.AbstractC0822g;
/* renamed from: u0.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0799d extends AbstractC0557a {
    public static final Parcelable.Creator<C0799d> CREATOR = new C0760U(26);

    /* renamed from: a  reason: collision with root package name */
    public final int f5816a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f5817b;

    /* renamed from: c  reason: collision with root package name */
    public final f f5818c;
    public final ArrayList d;

    public C0799d(int i3, byte[] bArr, String str, ArrayList arrayList) {
        this.f5816a = i3;
        this.f5817b = bArr;
        try {
            this.f5818c = f.a(str);
            this.d = arrayList;
        } catch (C0800e e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0799d)) {
            return false;
        }
        C0799d c0799d = (C0799d) obj;
        if (!Arrays.equals(this.f5817b, c0799d.f5817b) || !this.f5818c.equals(c0799d.f5818c)) {
            return false;
        }
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = c0799d.d;
        if (arrayList == null && arrayList2 == null) {
            return true;
        }
        if (arrayList != null && arrayList2 != null && arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f5817b)), this.f5818c, this.d});
    }

    public final String toString() {
        String obj;
        String encodeToString;
        ArrayList arrayList = this.d;
        if (arrayList == null) {
            obj = "null";
        } else {
            obj = arrayList.toString();
        }
        byte[] bArr = this.f5817b;
        if (bArr == null) {
            encodeToString = null;
        } else {
            encodeToString = Base64.encodeToString(bArr, 0);
        }
        return "{keyHandle: " + encodeToString + ", version: " + this.f5818c + ", transports: " + obj + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5816a);
        AbstractC0822g.t(parcel, 2, this.f5817b, false);
        AbstractC0822g.C(parcel, 3, this.f5818c.f5821a, false);
        AbstractC0822g.G(parcel, 4, this.d, false);
        AbstractC0822g.L(H2, parcel);
    }
}
