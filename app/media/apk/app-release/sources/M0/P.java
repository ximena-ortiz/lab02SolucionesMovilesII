package M0;

import a.AbstractC0221a;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
/* loaded from: classes.dex */
public final class P extends AbstractC0221a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f981a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f982b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0052b f983c;
    public final /* synthetic */ FirebaseAuth d;

    public /* synthetic */ P(FirebaseAuth firebaseAuth, String str, C0052b c0052b, int i3) {
        this.f981a = i3;
        this.f982b = str;
        this.f983c = c0052b;
        this.d = firebaseAuth;
    }

    @Override // a.AbstractC0221a
    public final Task L(String str) {
        switch (this.f981a) {
            case 0:
                boolean isEmpty = TextUtils.isEmpty(str);
                String str2 = this.f982b;
                if (isEmpty) {
                    Log.i("FirebaseAuth", "Password reset request " + str2 + " with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for password reset of email " + str2);
                }
                FirebaseAuth firebaseAuth = this.d;
                return firebaseAuth.f4356e.zza(firebaseAuth.f4353a, this.f982b, this.f983c, firebaseAuth.f4362k, str);
            default:
                boolean isEmpty2 = TextUtils.isEmpty(str);
                String str3 = this.f982b;
                if (isEmpty2) {
                    Log.i("FirebaseAuth", "Email link sign in for " + str3 + " with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for email link sign in for " + str3);
                }
                FirebaseAuth firebaseAuth2 = this.d;
                return firebaseAuth2.f4356e.zzb(firebaseAuth2.f4353a, this.f982b, this.f983c, firebaseAuth2.f4362k, str);
        }
    }
}
