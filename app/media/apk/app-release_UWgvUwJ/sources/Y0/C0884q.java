package y0;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import o0.BinderC0690b;
import w0.AbstractC0822g;
/* renamed from: y0.q  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0884q extends AbstractC0557a {
    public static final Parcelable.Creator<C0884q> CREATOR = new C0866F(1);

    /* renamed from: a  reason: collision with root package name */
    public String f6257a;

    /* renamed from: b  reason: collision with root package name */
    public C0869b f6258b;

    /* renamed from: c  reason: collision with root package name */
    public int f6259c;
    public int d;

    public final boolean equals(Object obj) {
        String str;
        String str2;
        boolean z3 = true;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0884q)) {
            return false;
        }
        C0884q c0884q = (C0884q) obj;
        if (this.f6259c != c0884q.f6259c || (((str = this.f6257a) != (str2 = c0884q.f6257a) && (str == null || !str.equals(str2))) || this.d != c0884q.d)) {
            return false;
        }
        C0869b c0869b = c0884q.f6258b;
        C0869b c0869b2 = this.f6258b;
        if ((c0869b2 == null && c0869b != null) || (c0869b2 != null && c0869b == null)) {
            return false;
        }
        if (c0869b2 == null || c0869b == null) {
            return true;
        }
        Object b3 = BinderC0690b.b(c0869b2.f6206a);
        Object b4 = BinderC0690b.b(c0869b.f6206a);
        if (b3 != b4) {
            if (b3 != null) {
                if (!b3.equals(b4)) {
                    return false;
                }
            } else {
                z3 = false;
            }
        }
        return z3;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6257a, this.f6258b, Integer.valueOf(this.f6259c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        IBinder asBinder;
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 2, this.f6257a, false);
        C0869b c0869b = this.f6258b;
        if (c0869b == null) {
            asBinder = null;
        } else {
            asBinder = c0869b.f6206a.asBinder();
        }
        AbstractC0822g.w(parcel, 3, asBinder);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.f6259c);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.d);
        AbstractC0822g.L(H2, parcel);
    }
}
