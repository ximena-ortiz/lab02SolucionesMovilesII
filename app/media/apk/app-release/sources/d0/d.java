package d0;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.C0436x;
import com.google.android.gms.common.internal.F;
import h0.C0573a;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public static final C0573a f4608c = new C0573a("RevokeAccessOperation", new String[0]);

    /* renamed from: a  reason: collision with root package name */
    public final String f4609a;

    /* renamed from: b  reason: collision with root package name */
    public final C0436x f4610b;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.internal.x] */
    public d(String str) {
        F.e(str);
        this.f4609a = str;
        this.f4610b = new BasePendingResult(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0573a c0573a = f4608c;
        Status status = Status.f3929i;
        try {
            String str = this.f4609a;
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + str).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f3927e;
            } else {
                c0573a.c("Unable to revoke access!", new Object[0]);
            }
            c0573a.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e3) {
            c0573a.c("IOException when revoking access: ".concat(String.valueOf(e3.toString())), new Object[0]);
        } catch (Exception e4) {
            c0573a.c("Exception when revoking access: ".concat(String.valueOf(e4.toString())), new Object[0]);
        }
        this.f4610b.setResult((C0436x) status);
    }
}
