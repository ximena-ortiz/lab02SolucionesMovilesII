package t0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
/* renamed from: t0.r  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0786r implements Parcelable {
    public static final Parcelable.Creator<C0786r> CREATOR = new C0760U(18);

    /* renamed from: a  reason: collision with root package name */
    public final Enum f5778a;

    public C0786r(InterfaceC0766a interfaceC0766a) {
        this.f5778a = (Enum) interfaceC0766a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0786r a(int i3) {
        EnumC0787s[] values;
        EnumC0747G enumC0747G;
        if (i3 == -262) {
            enumC0747G = EnumC0747G.RS1;
        } else {
            EnumC0747G[] values2 = EnumC0747G.values();
            int length = values2.length;
            int i4 = 0;
            while (true) {
                if (i4 < length) {
                    EnumC0747G enumC0747G2 = values2[i4];
                    if (enumC0747G2.f5712a == i3) {
                        enumC0747G = enumC0747G2;
                        break;
                    }
                    i4++;
                } else {
                    for (EnumC0787s enumC0787s : EnumC0787s.values()) {
                        if (enumC0787s.f5780a == i3) {
                            enumC0747G = enumC0787s;
                        }
                    }
                    throw new Exception(W0.z.e("Algorithm with COSE value ", i3, " not supported"));
                }
            }
        }
        return new C0786r(enumC0747G);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Enum, t0.a] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, t0.a] */
    public final boolean equals(Object obj) {
        if (!(obj instanceof C0786r) || this.f5778a.a() != ((C0786r) obj).f5778a.a()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5778a});
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Enum, t0.a] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f5778a.a());
    }
}
