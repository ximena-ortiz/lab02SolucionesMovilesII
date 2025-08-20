package M0;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzaia;
import com.google.android.gms.internal.p002firebaseauthapi.zzzp;
import org.json.JSONException;
import org.json.JSONObject;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class C extends t {
    public static final Parcelable.Creator<C> CREATOR = new C0867G(12);

    /* renamed from: a  reason: collision with root package name */
    public final String f939a;

    /* renamed from: b  reason: collision with root package name */
    public final String f940b;

    /* renamed from: c  reason: collision with root package name */
    public final long f941c;
    public final zzaia d;

    public C(String str, String str2, long j3, zzaia zzaiaVar) {
        com.google.android.gms.common.internal.F.e(str);
        this.f939a = str;
        this.f940b = str2;
        this.f941c = j3;
        com.google.android.gms.common.internal.F.i(zzaiaVar, "totpInfo cannot be null.");
        this.d = zzaiaVar;
    }

    public static C k(JSONObject jSONObject) {
        if (jSONObject.has("enrollmentTimestamp")) {
            long optLong = jSONObject.optLong("enrollmentTimestamp");
            if (jSONObject.opt("totpInfo") != null) {
                return new C(jSONObject.optString("uid"), jSONObject.optString("displayName"), optLong, new zzaia());
            }
            throw new IllegalArgumentException("A totpInfo is required to build a TotpMultiFactorInfo instance.");
        }
        throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a TotpMultiFactorInfo instance.");
    }

    @Override // M0.t
    public final String c() {
        return this.f939a;
    }

    @Override // M0.t
    public final String e() {
        return this.f940b;
    }

    @Override // M0.t
    public final long h() {
        return this.f941c;
    }

    @Override // M0.t
    public final String i() {
        return "totp";
    }

    @Override // M0.t
    public final JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "totp");
            jSONObject.putOpt("uid", this.f939a);
            jSONObject.putOpt("displayName", this.f940b);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f941c));
            jSONObject.putOpt("totpInfo", this.d);
            return jSONObject;
        } catch (JSONException e3) {
            Log.d("TotpMultiFactorInfo", "Failed to jsonify this object");
            throw new zzzp(e3);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f939a, false);
        AbstractC0822g.C(parcel, 2, this.f940b, false);
        AbstractC0822g.N(parcel, 3, 8);
        parcel.writeLong(this.f941c);
        AbstractC0822g.B(parcel, 4, this.d, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
