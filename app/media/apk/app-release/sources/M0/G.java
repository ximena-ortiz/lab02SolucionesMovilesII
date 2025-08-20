package M0;

import a.AbstractC0221a;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzabq;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
/* loaded from: classes.dex */
public final class G extends AbstractC0221a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f948a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AbstractC0065o f949b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0055e f950c;
    public final /* synthetic */ FirebaseAuth d;

    public G(FirebaseAuth firebaseAuth, boolean z3, AbstractC0065o abstractC0065o, C0055e c0055e) {
        this.f948a = z3;
        this.f949b = abstractC0065o;
        this.f950c = c0055e;
        this.d = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [N0.z, M0.g] */
    @Override // a.AbstractC0221a
    public final Task L(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.i("FirebaseAuth", "Email link login/reauth with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for login/reauth with email link");
        }
        C0055e c0055e = this.f950c;
        boolean z3 = this.f948a;
        FirebaseAuth firebaseAuth = this.d;
        if (z3) {
            zzabq zzabqVar = firebaseAuth.f4356e;
            AbstractC0065o abstractC0065o = this.f949b;
            com.google.android.gms.common.internal.F.h(abstractC0065o);
            return zzabqVar.zzb(firebaseAuth.f4353a, abstractC0065o, c0055e, str, (N0.z) new C0057g(firebaseAuth, 0));
        }
        return firebaseAuth.f4356e.zza(firebaseAuth.f4353a, c0055e, str, (N0.F) new C0058h(firebaseAuth));
    }
}
