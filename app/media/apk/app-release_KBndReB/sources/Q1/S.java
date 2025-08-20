package Q1;

import java.util.HashMap;
import java.util.Locale;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class S extends M0.x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ T f1390a;

    public S(T t2) {
        this.f1390a = t2;
    }

    @Override // M0.x
    public final void onCodeAutoRetrievalTimeOut(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("verificationId", str);
        hashMap.put("name", "Auth#phoneCodeAutoRetrievalTimeout");
        M1.g gVar = this.f1390a.f1400j;
        if (gVar != null) {
            gVar.c(hashMap);
        }
    }

    @Override // M0.x
    public final void onCodeSent(String str, M0.w wVar) {
        int hashCode = wVar.hashCode();
        T.f1391k.put(Integer.valueOf(hashCode), wVar);
        HashMap hashMap = new HashMap();
        hashMap.put("verificationId", str);
        hashMap.put("forceResendingToken", Integer.valueOf(hashCode));
        hashMap.put("name", "Auth#phoneCodeSent");
        M1.g gVar = this.f1390a.f1400j;
        if (gVar != null) {
            gVar.c(hashMap);
        }
    }

    @Override // M0.x
    public final void onVerificationCompleted(M0.u uVar) {
        int hashCode = uVar.hashCode();
        T t2 = this.f1390a;
        t2.f1396f.getClass();
        HashMap hashMap = C0087d.f1409i;
        C0087d.f1409i.put(Integer.valueOf(uVar.hashCode()), uVar);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("token", Integer.valueOf(hashCode));
        String str = uVar.f1027b;
        if (str != null) {
            hashMap2.put("smsCode", str);
        }
        hashMap2.put("name", "Auth#phoneVerificationCompleted");
        M1.g gVar = t2.f1400j;
        if (gVar != null) {
            gVar.c(hashMap2);
        }
    }

    @Override // M0.x
    public final void onVerificationFailed(J0.j jVar) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        r q3 = AbstractC0822g.q(jVar);
        hashMap2.put("code", q3.f1452a.replaceAll("ERROR_", "").toLowerCase(Locale.ROOT).replaceAll("_", "-"));
        hashMap2.put("message", q3.getMessage());
        hashMap2.put("details", q3.f1453b);
        hashMap.put("error", hashMap2);
        hashMap.put("name", "Auth#phoneVerificationFailed");
        M1.g gVar = this.f1390a.f1400j;
        if (gVar != null) {
            gVar.c(hashMap);
        }
    }
}
