package M0;

import a.AbstractC0221a;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
/* loaded from: classes.dex */
public final class N extends AbstractC0221a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f975a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f976b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f977c;
    public final /* synthetic */ Object d;

    public /* synthetic */ N(FirebaseAuth firebaseAuth, Object obj, Object obj2, int i3) {
        this.f975a = i3;
        this.f977c = obj;
        this.d = obj2;
        this.f976b = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [N0.z, M0.g] */
    @Override // a.AbstractC0221a
    public final Task L(String str) {
        switch (this.f975a) {
            case 0:
                if (TextUtils.isEmpty(str)) {
                    Log.i("FirebaseAuth", "Linking email account with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for linking email account");
                }
                FirebaseAuth firebaseAuth = this.f976b;
                return firebaseAuth.f4356e.zza(firebaseAuth.f4353a, (AbstractC0065o) this.f977c, (AbstractC0054d) ((C0055e) this.d), str, (N0.z) new C0057g(firebaseAuth, 0));
            default:
                boolean isEmpty = TextUtils.isEmpty(str);
                String str2 = (String) this.f977c;
                if (isEmpty) {
                    Log.i("FirebaseAuth", "Creating user with " + str2 + " with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for sign up with email " + str2);
                }
                FirebaseAuth firebaseAuth2 = this.f976b;
                return firebaseAuth2.f4356e.zza(firebaseAuth2.f4353a, (String) this.f977c, (String) this.d, firebaseAuth2.f4362k, str, new C0058h(firebaseAuth2));
        }
    }
}
