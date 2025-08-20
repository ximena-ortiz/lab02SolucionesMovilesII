package J0;

import W1.C0173z;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.F;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final String f772a;

    /* renamed from: b  reason: collision with root package name */
    public final String f773b;

    /* renamed from: c  reason: collision with root package name */
    public final String f774c;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public final String f775e;

    /* renamed from: f  reason: collision with root package name */
    public final String f776f;

    /* renamed from: g  reason: collision with root package name */
    public final String f777g;

    public l(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        boolean z3;
        int i3 = l0.c.f5404a;
        if (str != null && !str.trim().isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        F.j("ApplicationId must be set.", true ^ z3);
        this.f773b = str;
        this.f772a = str2;
        this.f774c = str3;
        this.d = str4;
        this.f775e = str5;
        this.f776f = str6;
        this.f777g = str7;
    }

    public static l a(Context context) {
        C0173z c0173z = new C0173z(context);
        String T2 = c0173z.T("google_app_id");
        if (TextUtils.isEmpty(T2)) {
            return null;
        }
        return new l(T2, c0173z.T("google_api_key"), c0173z.T("firebase_database_url"), c0173z.T("ga_trackingId"), c0173z.T("gcm_defaultSenderId"), c0173z.T("google_storage_bucket"), c0173z.T("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (!F.k(this.f773b, lVar.f773b) || !F.k(this.f772a, lVar.f772a) || !F.k(this.f774c, lVar.f774c) || !F.k(this.d, lVar.d) || !F.k(this.f775e, lVar.f775e) || !F.k(this.f776f, lVar.f776f) || !F.k(this.f777g, lVar.f777g)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f773b, this.f772a, this.f774c, this.d, this.f775e, this.f776f, this.f777g});
    }

    public final String toString() {
        C0173z c0173z = new C0173z(this);
        c0173z.g(this.f773b, "applicationId");
        c0173z.g(this.f772a, "apiKey");
        c0173z.g(this.f774c, "databaseUrl");
        c0173z.g(this.f775e, "gcmSenderId");
        c0173z.g(this.f776f, "storageBucket");
        c0173z.g(this.f777g, "projectId");
        return c0173z.toString();
    }
}
