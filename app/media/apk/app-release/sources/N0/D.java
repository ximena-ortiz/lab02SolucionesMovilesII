package N0;

import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzags;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import java.security.MessageDigest;
/* loaded from: classes.dex */
public final class D implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f1108a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IntegrityManager f1109b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0083o f1110c;

    public D(C0083o c0083o, String str, IntegrityManager integrityManager) {
        this.f1108a = str;
        this.f1109b = integrityManager;
        this.f1110c = c0083o;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) {
        if (task.isSuccessful()) {
            this.f1110c.f1177b = ((zzags) task.getResult()).zza();
            return this.f1109b.requestIntegrityToken(IntegrityTokenRequest.builder().setCloudProjectNumber(Long.parseLong(((zzags) task.getResult()).zza())).setNonce(new String(Base64.encode(MessageDigest.getInstance("SHA-256").digest(this.f1108a.getBytes("UTF-8")), 11))).build());
        }
        String message = task.getException().getMessage();
        Log.e("o", "Problem retrieving Play Integrity producer project:  " + message);
        return Tasks.forException(task.getException());
    }
}
