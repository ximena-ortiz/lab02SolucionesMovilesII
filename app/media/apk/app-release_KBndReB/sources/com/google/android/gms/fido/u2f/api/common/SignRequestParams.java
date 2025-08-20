package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import u0.C0798c;
import u0.h;
import u0.i;
import w0.AbstractC0822g;
@Deprecated
/* loaded from: classes.dex */
public class SignRequestParams extends RequestParams {
    public static final Parcelable.Creator<SignRequestParams> CREATOR = new i(1);

    /* renamed from: a  reason: collision with root package name */
    public final Integer f4179a;

    /* renamed from: b  reason: collision with root package name */
    public final Double f4180b;

    /* renamed from: c  reason: collision with root package name */
    public final Uri f4181c;
    public final byte[] d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f4182e;

    /* renamed from: f  reason: collision with root package name */
    public final C0798c f4183f;

    /* renamed from: i  reason: collision with root package name */
    public final String f4184i;

    public SignRequestParams(Integer num, Double d, Uri uri, byte[] bArr, ArrayList arrayList, C0798c c0798c, String str) {
        boolean z3;
        boolean z4;
        this.f4179a = num;
        this.f4180b = d;
        this.f4181c = uri;
        this.d = bArr;
        boolean z5 = false;
        if (arrayList != null && !arrayList.isEmpty()) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.a("registeredKeys must not be null or empty", z3);
        this.f4182e = arrayList;
        this.f4183f = c0798c;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            if (hVar.f5826b != null || uri != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            F.a("registered key has null appId and no request appId is provided", z4);
            String str2 = hVar.f5826b;
            if (str2 != null) {
                hashSet.add(Uri.parse(str2));
            }
        }
        F.a("Display Hint cannot be longer than 80 characters", (str == null || str.length() <= 80) ? true : z5);
        this.f4184i = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SignRequestParams)) {
            return false;
        }
        SignRequestParams signRequestParams = (SignRequestParams) obj;
        if (F.k(this.f4179a, signRequestParams.f4179a) && F.k(this.f4180b, signRequestParams.f4180b) && F.k(this.f4181c, signRequestParams.f4181c) && Arrays.equals(this.d, signRequestParams.d)) {
            ArrayList arrayList = this.f4182e;
            ArrayList arrayList2 = signRequestParams.f4182e;
            if (arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList) && F.k(this.f4183f, signRequestParams.f4183f) && F.k(this.f4184i, signRequestParams.f4184i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer valueOf = Integer.valueOf(Arrays.hashCode(this.d));
        return Arrays.hashCode(new Object[]{this.f4179a, this.f4181c, this.f4180b, this.f4182e, this.f4183f, this.f4184i, valueOf});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.z(parcel, 2, this.f4179a);
        AbstractC0822g.u(parcel, 3, this.f4180b);
        AbstractC0822g.B(parcel, 4, this.f4181c, i3, false);
        AbstractC0822g.t(parcel, 5, this.d, false);
        AbstractC0822g.G(parcel, 6, this.f4182e, false);
        AbstractC0822g.B(parcel, 7, this.f4183f, i3, false);
        AbstractC0822g.C(parcel, 8, this.f4184i, false);
        AbstractC0822g.L(H2, parcel);
    }
}
