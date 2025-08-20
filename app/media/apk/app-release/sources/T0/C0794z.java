package t0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzbc;
import com.google.android.gms.internal.fido.zzh;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.z  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0794z extends AbstractC0557a {
    public static final Parcelable.Creator<C0794z> CREATOR;

    /* renamed from: a  reason: collision with root package name */
    public final EnumC0745E f5802a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f5803b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f5804c;

    static {
        zzbc.zzk(zzh.zza, zzh.zzb);
        CREATOR = new d0.c(23);
    }

    public C0794z(String str, byte[] bArr, ArrayList arrayList) {
        com.google.android.gms.common.internal.F.h(str);
        try {
            this.f5802a = EnumC0745E.a(str);
            com.google.android.gms.common.internal.F.h(bArr);
            this.f5803b = bArr;
            this.f5804c = arrayList;
        } catch (C0744D e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0794z)) {
            return false;
        }
        C0794z c0794z = (C0794z) obj;
        if (!this.f5802a.equals(c0794z.f5802a) || !Arrays.equals(this.f5803b, c0794z.f5803b)) {
            return false;
        }
        ArrayList arrayList = this.f5804c;
        ArrayList arrayList2 = c0794z.f5804c;
        if (arrayList == null && arrayList2 == null) {
            return true;
        }
        if (arrayList == null || arrayList2 == null || !arrayList.containsAll(arrayList2) || !arrayList2.containsAll(arrayList)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5802a, Integer.valueOf(Arrays.hashCode(this.f5803b)), this.f5804c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        this.f5802a.getClass();
        AbstractC0822g.C(parcel, 2, "public-key", false);
        AbstractC0822g.t(parcel, 3, this.f5803b, false);
        AbstractC0822g.G(parcel, 4, this.f5804c, false);
        AbstractC0822g.L(H2, parcel);
    }
}
