package M0;

import Q1.C0084a;
import com.google.firebase.auth.FirebaseAuth;
import g1.C0569b;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class S implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f986a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f987b;

    public S(FirebaseAuth firebaseAuth) {
        this.f987b = firebaseAuth;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f986a) {
            case 0:
                FirebaseAuth firebaseAuth = this.f987b;
                Iterator it = firebaseAuth.d.iterator();
                while (it.hasNext()) {
                    ((C0084a) it.next()).a(firebaseAuth);
                }
                return;
            default:
                FirebaseAuth firebaseAuth2 = this.f987b;
                Iterator it2 = firebaseAuth2.f4355c.iterator();
                while (it2.hasNext()) {
                    ((U0.b) it2.next()).f1722a.S();
                }
                Iterator it3 = firebaseAuth2.f4354b.iterator();
                while (it3.hasNext()) {
                    ((Q1.Q) it3.next()).a(firebaseAuth2);
                }
                return;
        }
    }

    public S(FirebaseAuth firebaseAuth, C0569b c0569b) {
        this.f987b = firebaseAuth;
    }
}
