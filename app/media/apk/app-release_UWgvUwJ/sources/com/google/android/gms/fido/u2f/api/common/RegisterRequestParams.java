package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import t0.C0760U;
import u0.C0798c;
import u0.g;
import u0.h;
import w0.AbstractC0822g;
@Deprecated
/* loaded from: classes.dex */
public class RegisterRequestParams extends RequestParams {
    public static final Parcelable.Creator<RegisterRequestParams> CREATOR = new C0760U(29);

    /* renamed from: a  reason: collision with root package name */
    public final Integer f4173a;

    /* renamed from: b  reason: collision with root package name */
    public final Double f4174b;

    /* renamed from: c  reason: collision with root package name */
    public final Uri f4175c;
    public final ArrayList d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f4176e;

    /* renamed from: f  reason: collision with root package name */
    public final C0798c f4177f;

    /* renamed from: i  reason: collision with root package name */
    public final String f4178i;

    public RegisterRequestParams(Integer num, Double d, Uri uri, ArrayList arrayList, ArrayList arrayList2, C0798c c0798c, String str) {
        boolean z3;
        boolean z4;
        boolean z5;
        this.f4173a = num;
        this.f4174b = d;
        this.f4175c = uri;
        boolean z6 = false;
        if (arrayList != null && !arrayList.isEmpty()) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.a("empty list of register requests is provided", z3);
        this.d = arrayList;
        this.f4176e = arrayList2;
        this.f4177f = c0798c;
        HashSet hashSet = new HashSet();
        if (uri != null) {
            hashSet.add(uri);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            if (uri != null || gVar.d != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            F.a("register request has null appId and no request appId is provided", z5);
            String str2 = gVar.d;
            if (str2 != null) {
                hashSet.add(Uri.parse(str2));
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            h hVar = (h) it2.next();
            if (uri != null || hVar.f5826b != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            F.a("registered key has null appId and no request appId is provided", z4);
            String str3 = hVar.f5826b;
            if (str3 != null) {
                hashSet.add(Uri.parse(str3));
            }
        }
        F.a("Display Hint cannot be longer than 80 characters", (str == null || str.length() <= 80) ? true : z6);
        this.f4178i = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequestParams)) {
            return false;
        }
        RegisterRequestParams registerRequestParams = (RegisterRequestParams) obj;
        if (F.k(this.f4173a, registerRequestParams.f4173a) && F.k(this.f4174b, registerRequestParams.f4174b) && F.k(this.f4175c, registerRequestParams.f4175c) && F.k(this.d, registerRequestParams.d)) {
            ArrayList arrayList = this.f4176e;
            ArrayList arrayList2 = registerRequestParams.f4176e;
            if (((arrayList == null && arrayList2 == null) || (arrayList != null && arrayList2 != null && arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList))) && F.k(this.f4177f, registerRequestParams.f4177f) && F.k(this.f4178i, registerRequestParams.f4178i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4173a, this.f4175c, this.f4174b, this.d, this.f4176e, this.f4177f, this.f4178i});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.z(parcel, 2, this.f4173a);
        AbstractC0822g.u(parcel, 3, this.f4174b);
        AbstractC0822g.B(parcel, 4, this.f4175c, i3, false);
        AbstractC0822g.G(parcel, 5, this.d, false);
        AbstractC0822g.G(parcel, 6, this.f4176e, false);
        AbstractC0822g.B(parcel, 7, this.f4177f, i3, false);
        AbstractC0822g.C(parcel, 8, this.f4178i, false);
        AbstractC0822g.L(H2, parcel);
    }
}
