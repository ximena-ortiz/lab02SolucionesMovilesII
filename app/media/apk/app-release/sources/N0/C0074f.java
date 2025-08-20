package N0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.InterfaceC0558b;
import org.json.JSONException;
import org.json.JSONObject;
import w0.AbstractC0822g;
/* renamed from: N0.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0074f implements InterfaceC0558b {
    public static final Parcelable.Creator<C0074f> CREATOR = new C0070b(2);

    /* renamed from: a  reason: collision with root package name */
    public final long f1154a;

    /* renamed from: b  reason: collision with root package name */
    public final long f1155b;

    public C0074f(long j3, long j4) {
        this.f1154a = j3;
        this.f1155b = j4;
    }

    public static C0074f a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new C0074f(jSONObject.getLong("lastSignInTimestamp"), jSONObject.getLong("creationTimestamp"));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 8);
        parcel.writeLong(this.f1154a);
        AbstractC0822g.N(parcel, 2, 8);
        parcel.writeLong(this.f1155b);
        AbstractC0822g.L(H2, parcel);
    }
}
