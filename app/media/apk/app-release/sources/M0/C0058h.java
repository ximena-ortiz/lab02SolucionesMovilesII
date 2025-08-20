package M0;

import N0.C0073e;
import com.google.android.gms.internal.p002firebaseauthapi.zzagw;
import com.google.firebase.auth.FirebaseAuth;
/* renamed from: M0.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0058h implements N0.F {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f1015a;

    public C0058h(FirebaseAuth firebaseAuth) {
        this.f1015a = firebaseAuth;
    }

    @Override // N0.F
    public final void a(zzagw zzagwVar, AbstractC0065o abstractC0065o) {
        com.google.android.gms.common.internal.F.h(zzagwVar);
        com.google.android.gms.common.internal.F.h(abstractC0065o);
        ((C0073e) abstractC0065o).f1142a = zzagwVar;
        FirebaseAuth firebaseAuth = this.f1015a;
        firebaseAuth.getClass();
        FirebaseAuth.m(firebaseAuth, abstractC0065o, zzagwVar, true, false);
    }
}
