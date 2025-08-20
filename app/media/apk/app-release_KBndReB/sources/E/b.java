package E;

import N0.B;
import N0.C0083o;
import N0.E;
import N0.w;
import android.app.Activity;
import android.content.res.AssetManager;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzagt;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class b implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public String f444a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f445b;

    /* renamed from: c  reason: collision with root package name */
    public Object f446c;
    public Object d;

    /* renamed from: g  reason: collision with root package name */
    public Object f447g;

    /* renamed from: h  reason: collision with root package name */
    public Object f448h;

    /* renamed from: i  reason: collision with root package name */
    public Object f449i;

    /* renamed from: j  reason: collision with root package name */
    public Object f450j;

    public FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e3) {
            String message = e3.getMessage();
            if (message != null && message.contains("compressed")) {
                ((e) this.d).d();
            }
            return null;
        }
    }

    public void b(int i3, Serializable serializable) {
        ((Executor) this.f446c).execute(new a(this, i3, 0, serializable));
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        boolean z3;
        if (!task.isSuccessful()) {
            Log.e("o", "Failed to initialize reCAPTCHA config: " + task.getException().getMessage());
        }
        FirebaseAuth firebaseAuth = (FirebaseAuth) this.f447g;
        w n3 = firebaseAuth.n();
        C0083o c0083o = (C0083o) this.f446c;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
        String str = this.f444a;
        Activity activity = (Activity) this.f449i;
        boolean z4 = this.f445b;
        B b3 = (B) this.f450j;
        if (n3 != null) {
            w n4 = firebaseAuth.n();
            synchronized (n4.f1191a) {
                try {
                    zzagt zzagtVar = (zzagt) n4.f1193c;
                    if (zzagtVar != null && zzagtVar.zzc("PHONE_PROVIDER")) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z3) {
                firebaseAuth.n().o(firebaseAuth.b(), Boolean.FALSE, (RecaptchaAction) this.f448h).addOnSuccessListener(new E(0, taskCompletionSource)).addOnFailureListener(new D1.e(c0083o, firebaseAuth, str, activity, z4, b3, taskCompletionSource));
                return;
            }
        }
        c0083o.c(firebaseAuth, str, activity, z4, false, b3, taskCompletionSource);
    }
}
