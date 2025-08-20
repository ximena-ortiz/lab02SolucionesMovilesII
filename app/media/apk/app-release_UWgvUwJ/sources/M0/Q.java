package M0;

import N0.C0078j;
import N0.InterfaceC0081m;
import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.FirebaseAuth;
/* loaded from: classes.dex */
public final class Q implements InterfaceC0081m {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractC0065o f984a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f985b;

    public Q(FirebaseAuth firebaseAuth, AbstractC0065o abstractC0065o) {
        this.f984a = abstractC0065o;
        this.f985b = firebaseAuth;
    }

    @Override // N0.InterfaceC0080l
    public final void zza(Status status) {
        int i3 = status.f3932a;
        if (i3 == 17011 || i3 == 17021 || i3 == 17005) {
            FirebaseAuth firebaseAuth = this.f985b;
            firebaseAuth.q();
            N0.y yVar = firebaseAuth.f4374x;
            if (yVar != null) {
                C0078j c0078j = yVar.f1198b;
                c0078j.d.removeCallbacks(c0078j.f1170e);
            }
        }
    }
}
