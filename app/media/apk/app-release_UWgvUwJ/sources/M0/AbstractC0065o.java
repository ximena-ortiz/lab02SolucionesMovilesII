package M0;

import N0.C0073e;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import f0.AbstractC0557a;
import java.util.ArrayList;
/* renamed from: M0.o  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0065o extends AbstractC0557a implements E {
    public abstract String h();

    public abstract boolean i();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [N0.z, M0.g] */
    public final Task j() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(J0.h.e(((C0073e) this).f1144c));
        firebaseAuth.getClass();
        return firebaseAuth.f4356e.zza(firebaseAuth.f4353a, this, (N0.z) new C0057g(firebaseAuth, 0));
    }

    public abstract C0073e k(ArrayList arrayList);

    public abstract void l(ArrayList arrayList);
}
