package N0;

import M0.AbstractC0068s;
import M0.C0058h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzadr;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
/* renamed from: N0.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0075g {

    /* renamed from: a  reason: collision with root package name */
    public final C0073e f1156a;

    public C0075g(C0073e c0073e) {
        this.f1156a = c0073e;
    }

    public final Task a(AbstractC0068s abstractC0068s, String str) {
        com.google.android.gms.common.internal.F.h(abstractC0068s);
        C0073e c0073e = this.f1156a;
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(J0.h.e(c0073e.f1144c));
        firebaseAuth.getClass();
        if (abstractC0068s instanceof M0.y) {
            return firebaseAuth.f4356e.zza(firebaseAuth.f4353a, (M0.y) abstractC0068s, c0073e, str, new C0058h(firebaseAuth));
        } else if (abstractC0068s instanceof M0.B) {
            return firebaseAuth.f4356e.zza(firebaseAuth.f4353a, (M0.B) abstractC0068s, c0073e, str, firebaseAuth.f4362k, new C0058h(firebaseAuth));
        } else {
            return Tasks.forException(zzadr.zza(new Status(17499, null, null, null)));
        }
    }
}
