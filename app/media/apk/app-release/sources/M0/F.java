package M0;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class F extends AbstractC0557a {
    public static final Parcelable.Creator<F> CREATOR = new C0867G(14);

    /* renamed from: a  reason: collision with root package name */
    public final String f944a;

    /* renamed from: b  reason: collision with root package name */
    public final String f945b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f946c;
    public final boolean d;

    /* renamed from: e  reason: collision with root package name */
    public final Uri f947e;

    public F(String str, String str2, boolean z3, boolean z4) {
        Uri parse;
        this.f944a = str;
        this.f945b = str2;
        this.f946c = z3;
        this.d = z4;
        if (TextUtils.isEmpty(str2)) {
            parse = null;
        } else {
            parse = Uri.parse(str2);
        }
        this.f947e = parse;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 2, this.f944a, false);
        AbstractC0822g.C(parcel, 3, this.f945b, false);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.f946c ? 1 : 0);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
