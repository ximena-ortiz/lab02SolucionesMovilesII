package com.google.android.gms.auth.api.credentials;

import Y.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
@Deprecated
/* loaded from: classes.dex */
public final class HintRequest extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<HintRequest> CREATOR = new b(1);

    /* renamed from: a  reason: collision with root package name */
    public final int f3865a;

    /* renamed from: b  reason: collision with root package name */
    public final CredentialPickerConfig f3866b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f3867c;
    public final boolean d;

    /* renamed from: e  reason: collision with root package name */
    public final String[] f3868e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f3869f;

    /* renamed from: i  reason: collision with root package name */
    public final String f3870i;

    /* renamed from: j  reason: collision with root package name */
    public final String f3871j;

    public HintRequest(int i3, CredentialPickerConfig credentialPickerConfig, boolean z3, boolean z4, String[] strArr, boolean z5, String str, String str2) {
        this.f3865a = i3;
        F.h(credentialPickerConfig);
        this.f3866b = credentialPickerConfig;
        this.f3867c = z3;
        this.d = z4;
        F.h(strArr);
        this.f3868e = strArr;
        if (i3 < 2) {
            this.f3869f = true;
            this.f3870i = null;
            this.f3871j = null;
            return;
        }
        this.f3869f = z5;
        this.f3870i = str;
        this.f3871j = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 1, this.f3866b, i3, false);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f3867c ? 1 : 0);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.d ? 1 : 0);
        AbstractC0822g.D(parcel, 4, this.f3868e, false);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.f3869f ? 1 : 0);
        AbstractC0822g.C(parcel, 6, this.f3870i, false);
        AbstractC0822g.C(parcel, 7, this.f3871j, false);
        AbstractC0822g.N(parcel, 1000, 4);
        parcel.writeInt(this.f3865a);
        AbstractC0822g.L(H2, parcel);
    }
}
