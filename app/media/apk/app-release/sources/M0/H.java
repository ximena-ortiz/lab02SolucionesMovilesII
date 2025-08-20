package M0;

import a.AbstractC0221a;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzabq;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
/* loaded from: classes.dex */
public final class H extends AbstractC0221a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f951a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f952b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AbstractC0065o f953c;
    public final /* synthetic */ String d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f954e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f955f;

    public H(FirebaseAuth firebaseAuth, String str, boolean z3, AbstractC0065o abstractC0065o, String str2, String str3) {
        this.f951a = str;
        this.f952b = z3;
        this.f953c = abstractC0065o;
        this.d = str2;
        this.f954e = str3;
        this.f955f = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [N0.z, M0.g] */
    @Override // a.AbstractC0221a
    public final Task L(String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        String str2 = this.f951a;
        if (isEmpty) {
            Log.i("FirebaseAuth", "Logging in as " + str2 + " with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for login with email " + str2);
        }
        boolean z3 = this.f952b;
        FirebaseAuth firebaseAuth = this.f955f;
        if (z3) {
            zzabq zzabqVar = firebaseAuth.f4356e;
            AbstractC0065o abstractC0065o = this.f953c;
            com.google.android.gms.common.internal.F.h(abstractC0065o);
            ?? c0057g = new C0057g(firebaseAuth, 0);
            return zzabqVar.zzb(firebaseAuth.f4353a, abstractC0065o, this.f951a, this.d, this.f954e, str, c0057g);
        }
        zzabq zzabqVar2 = firebaseAuth.f4356e;
        C0058h c0058h = new C0058h(firebaseAuth);
        return zzabqVar2.zzb(firebaseAuth.f4353a, this.f951a, this.d, this.f954e, str, c0058h);
    }
}
