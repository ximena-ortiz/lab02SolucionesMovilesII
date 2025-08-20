package U;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class b extends AbstractC0557a {
    public static final Parcelable.Creator<b> CREATOR = new C0867G(21);

    /* renamed from: a  reason: collision with root package name */
    public final int f1714a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1715b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1716c;
    public final Account d;

    public b(int i3, int i4, String str, Account account) {
        this.f1714a = i3;
        this.f1715b = i4;
        this.f1716c = str;
        if (account == null && !TextUtils.isEmpty(str)) {
            this.d = new Account(str, "com.google");
        } else {
            this.d = account;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f1714a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f1715b);
        AbstractC0822g.C(parcel, 3, this.f1716c, false);
        AbstractC0822g.B(parcel, 4, this.d, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
