package M0;

import com.google.firebase.auth.FirebaseAuth;
/* loaded from: classes.dex */
public final class M extends x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Q1.S f973a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f974b;

    public M(FirebaseAuth firebaseAuth, Q1.S s2) {
        this.f973a = s2;
        this.f974b = firebaseAuth;
    }

    @Override // M0.x
    public final void onCodeSent(String str, w wVar) {
        String str2 = (String) this.f974b.f4358g.d;
        com.google.android.gms.common.internal.F.h(str2);
        this.f973a.onVerificationCompleted(u.k(str, str2));
    }

    @Override // M0.x
    public final void onVerificationCompleted(u uVar) {
        this.f973a.onVerificationCompleted(uVar);
    }

    @Override // M0.x
    public final void onVerificationFailed(J0.j jVar) {
        this.f973a.onVerificationFailed(jVar);
    }

    @Override // M0.x
    public final void onCodeAutoRetrievalTimeOut(String str) {
    }
}
