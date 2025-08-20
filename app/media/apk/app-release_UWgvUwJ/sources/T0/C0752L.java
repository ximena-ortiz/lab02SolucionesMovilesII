package t0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzao;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.L  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0752L extends AbstractC0557a {
    public static final Parcelable.Creator<C0752L> CREATOR = new C0760U(1);

    /* renamed from: a  reason: collision with root package name */
    public final EnumC0750J f5718a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5719b;

    static {
        new C0752L("supported", null);
        new C0752L("not-supported", null);
    }

    public C0752L(String str, String str2) {
        com.google.android.gms.common.internal.F.h(str);
        try {
            this.f5718a = EnumC0750J.a(str);
            this.f5719b = str2;
        } catch (C0751K e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0752L)) {
            return false;
        }
        C0752L c0752l = (C0752L) obj;
        if (!zzao.zza(this.f5718a, c0752l.f5718a) || !zzao.zza(this.f5719b, c0752l.f5719b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5718a, this.f5719b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 2, this.f5718a.f5717a, false);
        AbstractC0822g.C(parcel, 3, this.f5719b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
