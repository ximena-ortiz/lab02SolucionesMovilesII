package M0;

import android.net.Uri;
import com.google.android.gms.internal.p002firebaseauthapi.zzan;
import java.util.HashMap;
import java.util.Set;
/* renamed from: M0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0053c {
    public static final zzan d;

    /* renamed from: a  reason: collision with root package name */
    public final String f1005a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1006b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1007c;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("recoverEmail", 2);
        hashMap.put("resetPassword", 0);
        hashMap.put("signIn", 4);
        hashMap.put("verifyEmail", 1);
        hashMap.put("verifyBeforeChangeEmail", 5);
        hashMap.put("revertSecondFactorAddition", 6);
        d = zzan.zza(hashMap);
    }

    public C0053c(String str) {
        String a3 = a(str, "apiKey");
        String a4 = a(str, "oobCode");
        String a5 = a(str, "mode");
        if (a3 != null && a4 != null && a5 != null) {
            com.google.android.gms.common.internal.F.e(a3);
            com.google.android.gms.common.internal.F.e(a4);
            this.f1005a = a4;
            com.google.android.gms.common.internal.F.e(a5);
            this.f1006b = a5;
            a(str, "continueUrl");
            a(str, "languageCode");
            this.f1007c = a(str, "tenantId");
            return;
        }
        throw new IllegalArgumentException("apiKey, oobCode and mode are required in a valid action code URL");
    }

    public static String a(String str, String str2) {
        Uri parse = Uri.parse(str);
        try {
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            if (queryParameterNames.contains(str2)) {
                return parse.getQueryParameter(str2);
            }
            if (queryParameterNames.contains("link")) {
                String queryParameter = parse.getQueryParameter("link");
                com.google.android.gms.common.internal.F.e(queryParameter);
                return Uri.parse(queryParameter).getQueryParameter(str2);
            }
            return null;
        } catch (NullPointerException | UnsupportedOperationException unused) {
            return null;
        }
    }
}
