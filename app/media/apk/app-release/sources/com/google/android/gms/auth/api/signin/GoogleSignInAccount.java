package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import c0.C0377d;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public class GoogleSignInAccount extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new C0377d(0);

    /* renamed from: a  reason: collision with root package name */
    public final int f3886a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3887b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3888c;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3889e;

    /* renamed from: f  reason: collision with root package name */
    public final Uri f3890f;

    /* renamed from: i  reason: collision with root package name */
    public String f3891i;

    /* renamed from: j  reason: collision with root package name */
    public final long f3892j;

    /* renamed from: k  reason: collision with root package name */
    public final String f3893k;

    /* renamed from: l  reason: collision with root package name */
    public final ArrayList f3894l;

    /* renamed from: m  reason: collision with root package name */
    public final String f3895m;

    /* renamed from: n  reason: collision with root package name */
    public final String f3896n;

    /* renamed from: o  reason: collision with root package name */
    public final HashSet f3897o = new HashSet();

    public GoogleSignInAccount(int i3, String str, String str2, String str3, String str4, Uri uri, String str5, long j3, String str6, ArrayList arrayList, String str7, String str8) {
        this.f3886a = i3;
        this.f3887b = str;
        this.f3888c = str2;
        this.d = str3;
        this.f3889e = str4;
        this.f3890f = uri;
        this.f3891i = str5;
        this.f3892j = j3;
        this.f3893k = str6;
        this.f3894l = arrayList;
        this.f3895m = str7;
        this.f3896n = str8;
    }

    public static GoogleSignInAccount h(String str) {
        Uri uri;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl");
        if (!TextUtils.isEmpty(optString)) {
            uri = Uri.parse(optString);
        } else {
            uri = null;
        }
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            hashSet.add(new Scope(1, jSONArray.getString(i3)));
        }
        String optString2 = jSONObject.optString("id");
        if (jSONObject.has("tokenId")) {
            str2 = jSONObject.optString("tokenId");
        } else {
            str2 = null;
        }
        if (jSONObject.has("email")) {
            str3 = jSONObject.optString("email");
        } else {
            str3 = null;
        }
        if (jSONObject.has("displayName")) {
            str4 = jSONObject.optString("displayName");
        } else {
            str4 = null;
        }
        if (jSONObject.has("givenName")) {
            str5 = jSONObject.optString("givenName");
        } else {
            str5 = null;
        }
        if (jSONObject.has("familyName")) {
            str6 = jSONObject.optString("familyName");
        } else {
            str6 = null;
        }
        String string = jSONObject.getString("obfuscatedIdentifier");
        F.e(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, optString2, str2, str3, str4, uri, null, parseLong, string, new ArrayList(hashSet), str5, str6);
        if (jSONObject.has("serverAuthCode")) {
            str7 = jSONObject.optString("serverAuthCode");
        }
        googleSignInAccount.f3891i = str7;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (googleSignInAccount.f3893k.equals(this.f3893k)) {
            HashSet hashSet = new HashSet(googleSignInAccount.f3894l);
            hashSet.addAll(googleSignInAccount.f3897o);
            HashSet hashSet2 = new HashSet(this.f3894l);
            hashSet2.addAll(this.f3897o);
            if (hashSet.equals(hashSet2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        HashSet hashSet = new HashSet(this.f3894l);
        hashSet.addAll(this.f3897o);
        return hashSet.hashCode() + ((this.f3893k.hashCode() + 527) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f3886a);
        AbstractC0822g.C(parcel, 2, this.f3887b, false);
        AbstractC0822g.C(parcel, 3, this.f3888c, false);
        AbstractC0822g.C(parcel, 4, this.d, false);
        AbstractC0822g.C(parcel, 5, this.f3889e, false);
        AbstractC0822g.B(parcel, 6, this.f3890f, i3, false);
        AbstractC0822g.C(parcel, 7, this.f3891i, false);
        AbstractC0822g.N(parcel, 8, 8);
        parcel.writeLong(this.f3892j);
        AbstractC0822g.C(parcel, 9, this.f3893k, false);
        AbstractC0822g.G(parcel, 10, this.f3894l, false);
        AbstractC0822g.C(parcel, 11, this.f3895m, false);
        AbstractC0822g.C(parcel, 12, this.f3896n, false);
        AbstractC0822g.L(H2, parcel);
    }
}
