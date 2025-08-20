package M0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzaj;
import com.google.android.gms.internal.p002firebaseauthapi.zzam;
import f0.AbstractC0557a;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class J extends AbstractC0557a {
    public static final Parcelable.Creator<J> CREATOR = new C0867G(8);

    /* renamed from: a  reason: collision with root package name */
    public final String f961a;

    /* renamed from: b  reason: collision with root package name */
    public final String f962b;

    /* renamed from: c  reason: collision with root package name */
    public final String f963c;

    public J(String str, String str2, String str3) {
        this.f961a = str;
        this.f962b = str2;
        this.f963c = str3;
    }

    public static final J h(JSONObject jSONObject) {
        return new J(jSONObject.getString("credentialId"), jSONObject.getString("name"), jSONObject.getString("displayName"));
    }

    public static zzaj i(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            zzam zzg = zzaj.zzg();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                zzg.zza(new J(jSONObject.getString("credentialId"), jSONObject.getString("name"), jSONObject.getString("displayName")));
            }
            return zzg.zza();
        }
        return zzaj.zza(new ArrayList());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f961a, false);
        AbstractC0822g.C(parcel, 2, this.f962b, false);
        AbstractC0822g.C(parcel, 3, this.f963c, false);
        AbstractC0822g.L(H2, parcel);
    }
}
