package M0;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzadr;
import com.google.firebase.auth.FirebaseAuth;
/* loaded from: classes.dex */
public final class O extends x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f978a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ N0.G f979b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ x f980c;
    public final /* synthetic */ FirebaseAuth d;

    public O(FirebaseAuth firebaseAuth, v vVar, N0.G g3, x xVar) {
        this.f978a = vVar;
        this.f979b = g3;
        this.f980c = xVar;
        this.d = firebaseAuth;
    }

    @Override // M0.x
    public final void onCodeAutoRetrievalTimeOut(String str) {
        this.f980c.onCodeAutoRetrievalTimeOut(str);
    }

    @Override // M0.x
    public final void onCodeSent(String str, w wVar) {
        this.f980c.onCodeSent(str, wVar);
    }

    @Override // M0.x
    public final void onVerificationCompleted(u uVar) {
        this.f980c.onVerificationCompleted(uVar);
    }

    @Override // M0.x
    public final void onVerificationFailed(J0.j jVar) {
        boolean zza = zzadr.zza(jVar);
        v vVar = this.f978a;
        if (zza) {
            vVar.f1038j = true;
            String str = vVar.f1033e;
            Log.d("FirebaseAuth", "Re-triggering phone verification with Recaptcha flow forced for phone number " + str);
            FirebaseAuth.k(vVar);
            return;
        }
        N0.G g3 = this.f979b;
        boolean isEmpty = TextUtils.isEmpty(g3.f1115c);
        x xVar = this.f980c;
        if (!isEmpty) {
            if (zzadr.zzb(jVar) && this.d.n().p() && TextUtils.isEmpty(g3.f1114b)) {
                vVar.f1039k = true;
                String str2 = vVar.f1033e;
                Log.d("FirebaseAuth", "Re-triggering phone verification with non-reCAPTCHA Enterprise flow for phone number " + str2);
                FirebaseAuth.k(vVar);
                return;
            }
            String str3 = vVar.f1033e;
            String message = jVar.getMessage();
            Log.d("FirebaseAuth", "Invoking original failure callbacks after reCAPTCHA Enterprise + phone verification failure for " + str3 + ", error - " + message);
            xVar.onVerificationFailed(jVar);
            return;
        }
        String str4 = vVar.f1033e;
        String message2 = jVar.getMessage();
        Log.d("FirebaseAuth", "Invoking original failure callbacks after phone verification failure for " + str4 + ", error - " + message2);
        xVar.onVerificationFailed(jVar);
    }
}
