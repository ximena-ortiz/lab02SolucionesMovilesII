package com.google.android.gms.auth.api.identity;

import Y.b;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public class SaveAccountLinkingTokenRequest extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<SaveAccountLinkingTokenRequest> CREATOR = new b(13);

    /* renamed from: a  reason: collision with root package name */
    public final PendingIntent f3881a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3882b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3883c;
    public final ArrayList d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3884e;

    /* renamed from: f  reason: collision with root package name */
    public final int f3885f;

    public SaveAccountLinkingTokenRequest(PendingIntent pendingIntent, String str, String str2, ArrayList arrayList, String str3, int i3) {
        this.f3881a = pendingIntent;
        this.f3882b = str;
        this.f3883c = str2;
        this.d = arrayList;
        this.f3884e = str3;
        this.f3885f = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SaveAccountLinkingTokenRequest)) {
            return false;
        }
        SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest = (SaveAccountLinkingTokenRequest) obj;
        ArrayList arrayList = this.d;
        if (arrayList.size() != saveAccountLinkingTokenRequest.d.size() || !arrayList.containsAll(saveAccountLinkingTokenRequest.d) || !F.k(this.f3881a, saveAccountLinkingTokenRequest.f3881a) || !F.k(this.f3882b, saveAccountLinkingTokenRequest.f3882b) || !F.k(this.f3883c, saveAccountLinkingTokenRequest.f3883c) || !F.k(this.f3884e, saveAccountLinkingTokenRequest.f3884e) || this.f3885f != saveAccountLinkingTokenRequest.f3885f) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3881a, this.f3882b, this.f3883c, this.d, this.f3884e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 1, this.f3881a, i3, false);
        AbstractC0822g.C(parcel, 2, this.f3882b, false);
        AbstractC0822g.C(parcel, 3, this.f3883c, false);
        AbstractC0822g.E(parcel, 4, this.d);
        AbstractC0822g.C(parcel, 5, this.f3884e, false);
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeInt(this.f3885f);
        AbstractC0822g.L(H2, parcel);
    }
}
