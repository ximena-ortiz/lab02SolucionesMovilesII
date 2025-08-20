package M0;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzzp;
import org.json.JSONException;
import org.json.JSONObject;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class z extends t {
    public static final Parcelable.Creator<z> CREATOR = new C0867G(10);

    /* renamed from: a  reason: collision with root package name */
    public final String f1041a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1042b;

    /* renamed from: c  reason: collision with root package name */
    public final long f1043c;
    public final String d;

    public z(String str, String str2, long j3, String str3) {
        com.google.android.gms.common.internal.F.e(str);
        this.f1041a = str;
        this.f1042b = str2;
        this.f1043c = j3;
        com.google.android.gms.common.internal.F.e(str3);
        this.d = str3;
    }

    public static z k(JSONObject jSONObject) {
        if (jSONObject.has("enrollmentTimestamp")) {
            return new z(jSONObject.optString("uid"), jSONObject.optString("displayName"), jSONObject.optLong("enrollmentTimestamp"), jSONObject.optString("phoneNumber"));
        }
        throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a PhoneMultiFactorInfo instance.");
    }

    @Override // M0.t
    public final String c() {
        return this.f1041a;
    }

    @Override // M0.t
    public final String e() {
        return this.f1042b;
    }

    @Override // M0.t
    public final long h() {
        return this.f1043c;
    }

    @Override // M0.t
    public final String i() {
        return "phone";
    }

    @Override // M0.t
    public final JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "phone");
            jSONObject.putOpt("uid", this.f1041a);
            jSONObject.putOpt("displayName", this.f1042b);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f1043c));
            jSONObject.putOpt("phoneNumber", this.d);
            return jSONObject;
        } catch (JSONException e3) {
            Log.d("PhoneMultiFactorInfo", "Failed to jsonify this object");
            throw new zzzp(e3);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f1041a, false);
        AbstractC0822g.C(parcel, 2, this.f1042b, false);
        AbstractC0822g.N(parcel, 3, 8);
        parcel.writeLong(this.f1043c);
        AbstractC0822g.C(parcel, 4, this.d, false);
        AbstractC0822g.L(H2, parcel);
    }
}
