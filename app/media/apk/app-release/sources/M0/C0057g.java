package M0;

import N0.C0073e;
import N0.C0078j;
import N0.InterfaceC0080l;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzagw;
import com.google.firebase.auth.FirebaseAuth;
/* renamed from: M0.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0057g implements InterfaceC0080l, N0.F {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1013a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f1014b;

    public /* synthetic */ C0057g(FirebaseAuth firebaseAuth, int i3) {
        this.f1013a = i3;
        this.f1014b = firebaseAuth;
    }

    @Override // N0.F
    public final void a(zzagw zzagwVar, AbstractC0065o abstractC0065o) {
        switch (this.f1013a) {
            case 0:
                com.google.android.gms.common.internal.F.h(zzagwVar);
                com.google.android.gms.common.internal.F.h(abstractC0065o);
                ((C0073e) abstractC0065o).f1142a = zzagwVar;
                FirebaseAuth firebaseAuth = this.f1014b;
                firebaseAuth.getClass();
                FirebaseAuth.m(firebaseAuth, abstractC0065o, zzagwVar, true, true);
                return;
            default:
                FirebaseAuth firebaseAuth2 = this.f1014b;
                firebaseAuth2.getClass();
                FirebaseAuth.m(firebaseAuth2, abstractC0065o, zzagwVar, true, true);
                return;
        }
    }

    @Override // N0.InterfaceC0080l
    public final void zza(Status status) {
        switch (this.f1013a) {
            case 0:
                int i3 = status.f3932a;
                if (i3 == 17011 || i3 == 17021 || i3 == 17005 || i3 == 17091) {
                    FirebaseAuth firebaseAuth = this.f1014b;
                    firebaseAuth.q();
                    N0.y yVar = firebaseAuth.f4374x;
                    if (yVar != null) {
                        C0078j c0078j = yVar.f1198b;
                        c0078j.d.removeCallbacks(c0078j.f1170e);
                        return;
                    }
                    return;
                }
                return;
            default:
                int i4 = status.f3932a;
                if (i4 == 17011 || i4 == 17021 || i4 == 17005) {
                    FirebaseAuth firebaseAuth2 = this.f1014b;
                    firebaseAuth2.q();
                    N0.y yVar2 = firebaseAuth2.f4374x;
                    if (yVar2 != null) {
                        C0078j c0078j2 = yVar2.f1198b;
                        c0078j2.d.removeCallbacks(c0078j2.f1170e);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
