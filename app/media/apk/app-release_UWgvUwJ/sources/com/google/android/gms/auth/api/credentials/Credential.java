package com.google.android.gms.auth.api.credentials;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import w0.AbstractC0822g;
import y0.C0867G;
@Deprecated
/* loaded from: classes.dex */
public class Credential extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<Credential> CREATOR = new C0867G(28);

    /* renamed from: a  reason: collision with root package name */
    public final String f3855a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3856b;

    /* renamed from: c  reason: collision with root package name */
    public final Uri f3857c;
    public final List d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3858e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3859f;

    /* renamed from: i  reason: collision with root package name */
    public final String f3860i;

    /* renamed from: j  reason: collision with root package name */
    public final String f3861j;

    public Credential(String str, String str2, Uri uri, ArrayList arrayList, String str3, String str4, String str5, String str6) {
        List unmodifiableList;
        Boolean bool;
        F.i(str, "credential identifier cannot be null");
        String trim = str.trim();
        F.f(trim, "credential identifier cannot be empty");
        if (str3 != null && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Password must not be empty if set");
        }
        if (str4 != null) {
            if (TextUtils.isEmpty(str4)) {
                bool = Boolean.FALSE;
            } else {
                Uri parse = Uri.parse(str4);
                if (parse.isAbsolute() && parse.isHierarchical() && !TextUtils.isEmpty(parse.getScheme()) && !TextUtils.isEmpty(parse.getAuthority())) {
                    boolean z3 = true;
                    if (!"http".equalsIgnoreCase(parse.getScheme()) && !"https".equalsIgnoreCase(parse.getScheme())) {
                        z3 = false;
                    }
                    bool = Boolean.valueOf(z3);
                } else {
                    bool = Boolean.FALSE;
                }
            }
            if (!bool.booleanValue()) {
                throw new IllegalArgumentException("Account type must be a valid Http/Https URI");
            }
        }
        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Password and AccountType are mutually exclusive");
        }
        if (str2 != null && TextUtils.isEmpty(str2.trim())) {
            str2 = null;
        }
        this.f3856b = str2;
        this.f3857c = uri;
        if (arrayList == null) {
            unmodifiableList = Collections.emptyList();
        } else {
            unmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.d = unmodifiableList;
        this.f3855a = trim;
        this.f3858e = str3;
        this.f3859f = str4;
        this.f3860i = str5;
        this.f3861j = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Credential)) {
            return false;
        }
        Credential credential = (Credential) obj;
        if (TextUtils.equals(this.f3855a, credential.f3855a) && TextUtils.equals(this.f3856b, credential.f3856b) && F.k(this.f3857c, credential.f3857c) && TextUtils.equals(this.f3858e, credential.f3858e) && TextUtils.equals(this.f3859f, credential.f3859f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3855a, this.f3856b, this.f3857c, this.f3858e, this.f3859f});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f3855a, false);
        AbstractC0822g.C(parcel, 2, this.f3856b, false);
        AbstractC0822g.B(parcel, 3, this.f3857c, i3, false);
        AbstractC0822g.G(parcel, 4, this.d, false);
        AbstractC0822g.C(parcel, 5, this.f3858e, false);
        AbstractC0822g.C(parcel, 6, this.f3859f, false);
        AbstractC0822g.C(parcel, 9, this.f3860i, false);
        AbstractC0822g.C(parcel, 10, this.f3861j, false);
        AbstractC0822g.L(H2, parcel);
    }
}
