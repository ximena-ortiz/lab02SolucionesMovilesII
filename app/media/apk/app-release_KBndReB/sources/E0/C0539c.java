package e0;

import W1.C0173z;
import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: e0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0539c extends AbstractC0557a {
    public static final Parcelable.Creator<C0539c> CREATOR = new d0.c(5);

    /* renamed from: a  reason: collision with root package name */
    public final String f4746a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4747b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4748c;

    public C0539c(long j3, String str, int i3) {
        this.f4746a = str;
        this.f4747b = i3;
        this.f4748c = j3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0539c) {
            C0539c c0539c = (C0539c) obj;
            String str = this.f4746a;
            if (((str != null && str.equals(c0539c.f4746a)) || (str == null && c0539c.f4746a == null)) && h() == c0539c.h()) {
                return true;
            }
        }
        return false;
    }

    public final long h() {
        long j3 = this.f4748c;
        if (j3 == -1) {
            return this.f4747b;
        }
        return j3;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4746a, Long.valueOf(h())});
    }

    public final String toString() {
        C0173z c0173z = new C0173z(this);
        c0173z.g(this.f4746a, "name");
        c0173z.g(Long.valueOf(h()), "version");
        return c0173z.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f4746a, false);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f4747b);
        long h3 = h();
        AbstractC0822g.N(parcel, 3, 8);
        parcel.writeLong(h3);
        AbstractC0822g.L(H2, parcel);
    }

    public C0539c(String str, long j3) {
        this.f4746a = str;
        this.f4748c = j3;
        this.f4747b = -1;
    }
}
