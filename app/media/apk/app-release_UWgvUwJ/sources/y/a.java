package Y;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class a extends AbstractC0557a {
    public static final Parcelable.Creator<a> CREATOR = new b(0);

    /* renamed from: a  reason: collision with root package name */
    public final int f2247a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2248b;

    /* renamed from: c  reason: collision with root package name */
    public final String[] f2249c;
    public final CredentialPickerConfig d;

    /* renamed from: e  reason: collision with root package name */
    public final CredentialPickerConfig f2250e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f2251f;

    /* renamed from: i  reason: collision with root package name */
    public final String f2252i;

    /* renamed from: j  reason: collision with root package name */
    public final String f2253j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f2254k;

    public a(int i3, boolean z3, String[] strArr, CredentialPickerConfig credentialPickerConfig, CredentialPickerConfig credentialPickerConfig2, boolean z4, String str, String str2, boolean z5) {
        this.f2247a = i3;
        this.f2248b = z3;
        F.h(strArr);
        this.f2249c = strArr;
        this.d = credentialPickerConfig == null ? new CredentialPickerConfig(2, false, true, false, 1) : credentialPickerConfig;
        this.f2250e = credentialPickerConfig2 == null ? new CredentialPickerConfig(2, false, true, false, 1) : credentialPickerConfig2;
        if (i3 < 3) {
            this.f2251f = true;
            this.f2252i = null;
            this.f2253j = null;
        } else {
            this.f2251f = z4;
            this.f2252i = str;
            this.f2253j = str2;
        }
        this.f2254k = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f2248b ? 1 : 0);
        AbstractC0822g.D(parcel, 2, this.f2249c, false);
        AbstractC0822g.B(parcel, 3, this.d, i3, false);
        AbstractC0822g.B(parcel, 4, this.f2250e, i3, false);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.f2251f ? 1 : 0);
        AbstractC0822g.C(parcel, 6, this.f2252i, false);
        AbstractC0822g.C(parcel, 7, this.f2253j, false);
        AbstractC0822g.N(parcel, 8, 4);
        parcel.writeInt(this.f2254k ? 1 : 0);
        AbstractC0822g.N(parcel, 1000, 4);
        parcel.writeInt(this.f2247a);
        AbstractC0822g.L(H2, parcel);
    }
}
