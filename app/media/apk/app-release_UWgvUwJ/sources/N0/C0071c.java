package N0;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzzp;
import f0.AbstractC0557a;
import org.json.JSONException;
import org.json.JSONObject;
import w0.AbstractC0822g;
/* renamed from: N0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0071c extends AbstractC0557a implements M0.E {
    public static final Parcelable.Creator<C0071c> CREATOR = new C0070b(0);

    /* renamed from: a  reason: collision with root package name */
    public String f1134a;

    /* renamed from: b  reason: collision with root package name */
    public String f1135b;

    /* renamed from: c  reason: collision with root package name */
    public String f1136c;
    public String d;

    /* renamed from: e  reason: collision with root package name */
    public Uri f1137e;

    /* renamed from: f  reason: collision with root package name */
    public String f1138f;

    /* renamed from: i  reason: collision with root package name */
    public String f1139i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f1140j;

    /* renamed from: k  reason: collision with root package name */
    public String f1141k;

    public C0071c(String str, String str2, String str3, String str4, String str5, String str6, boolean z3, String str7) {
        this.f1134a = str;
        this.f1135b = str2;
        this.f1138f = str3;
        this.f1139i = str4;
        this.f1136c = str5;
        this.d = str6;
        if (!TextUtils.isEmpty(str6)) {
            this.f1137e = Uri.parse(str6);
        }
        this.f1140j = z3;
        this.f1141k = str7;
    }

    public static C0071c h(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new C0071c(jSONObject.optString("userId"), jSONObject.optString("providerId"), jSONObject.optString("email"), jSONObject.optString("phoneNumber"), jSONObject.optString("displayName"), jSONObject.optString("photoUrl"), jSONObject.optBoolean("isEmailVerified"), jSONObject.optString("rawUserInfo"));
        } catch (JSONException e3) {
            Log.d("DefaultAuthUserInfo", "Failed to unpack UserInfo from JSON");
            throw new zzzp(e3);
        }
    }

    @Override // M0.E
    public final Uri a() {
        String str = this.d;
        if (!TextUtils.isEmpty(str) && this.f1137e == null) {
            this.f1137e = Uri.parse(str);
        }
        return this.f1137e;
    }

    @Override // M0.E
    public final String b() {
        return this.f1138f;
    }

    @Override // M0.E
    public final String c() {
        return this.f1134a;
    }

    @Override // M0.E
    public final boolean d() {
        return this.f1140j;
    }

    @Override // M0.E
    public final String e() {
        return this.f1136c;
    }

    @Override // M0.E
    public final String f() {
        return this.f1139i;
    }

    @Override // M0.E
    public final String g() {
        return this.f1135b;
    }

    public final String i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("userId", this.f1134a);
            jSONObject.putOpt("providerId", this.f1135b);
            jSONObject.putOpt("displayName", this.f1136c);
            jSONObject.putOpt("photoUrl", this.d);
            jSONObject.putOpt("email", this.f1138f);
            jSONObject.putOpt("phoneNumber", this.f1139i);
            jSONObject.putOpt("isEmailVerified", Boolean.valueOf(this.f1140j));
            jSONObject.putOpt("rawUserInfo", this.f1141k);
            return jSONObject.toString();
        } catch (JSONException e3) {
            Log.d("DefaultAuthUserInfo", "Failed to jsonify this object");
            throw new zzzp(e3);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f1134a, false);
        AbstractC0822g.C(parcel, 2, this.f1135b, false);
        AbstractC0822g.C(parcel, 3, this.f1136c, false);
        AbstractC0822g.C(parcel, 4, this.d, false);
        AbstractC0822g.C(parcel, 5, this.f1138f, false);
        AbstractC0822g.C(parcel, 6, this.f1139i, false);
        AbstractC0822g.N(parcel, 7, 4);
        parcel.writeInt(this.f1140j ? 1 : 0);
        AbstractC0822g.C(parcel, 8, this.f1141k, false);
        AbstractC0822g.L(H2, parcel);
    }
}
