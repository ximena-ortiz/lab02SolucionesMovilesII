package u0;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class h extends AbstractC0557a {
    public static final Parcelable.Creator<h> CREATOR = new i(0);

    /* renamed from: a  reason: collision with root package name */
    public final C0799d f5825a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5826b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5827c;

    public h(C0799d c0799d, String str, String str2) {
        F.h(c0799d);
        this.f5825a = c0799d;
        this.f5827c = str;
        this.f5826b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        String str = this.f5827c;
        if (str == null) {
            if (hVar.f5827c != null) {
                return false;
            }
        } else if (!str.equals(hVar.f5827c)) {
            return false;
        }
        if (!this.f5825a.equals(hVar.f5825a)) {
            return false;
        }
        String str2 = hVar.f5826b;
        String str3 = this.f5826b;
        if (str3 == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str3.equals(str2)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int i3 = 0;
        String str = this.f5827c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode2 = this.f5825a.hashCode() + ((hashCode + 31) * 31);
        String str2 = this.f5826b;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        return (hashCode2 * 31) + i3;
    }

    public final String toString() {
        C0799d c0799d = this.f5825a;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("keyHandle", Base64.encodeToString(c0799d.f5817b, 11));
            f fVar = c0799d.f5818c;
            if (fVar != f.UNKNOWN) {
                jSONObject.put("version", fVar.f5821a);
            }
            ArrayList arrayList = c0799d.d;
            if (arrayList != null) {
                jSONObject.put("transports", arrayList.toString());
            }
            String str = this.f5827c;
            if (str != null) {
                jSONObject.put("challenge", str);
            }
            String str2 = this.f5826b;
            if (str2 != null) {
                jSONObject.put("appId", str2);
            }
            return jSONObject.toString();
        } catch (JSONException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 2, this.f5825a, i3, false);
        AbstractC0822g.C(parcel, 3, this.f5827c, false);
        AbstractC0822g.C(parcel, 4, this.f5826b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
