package N0;

import B2.x0;
import M0.C0060j;
import M0.C0063m;
import M0.C0066p;
import a.AbstractC0221a;
import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzadr;
import com.google.android.gms.internal.p002firebaseauthapi.zzafa;
import com.google.android.gms.internal.p002firebaseauthapi.zzafm;
import com.google.android.gms.internal.p002firebaseauthapi.zzags;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.auth.FirebaseAuth;
import h0.C0573a;
/* renamed from: N0.o  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0083o implements Continuation, OnFailureListener {

    /* renamed from: c  reason: collision with root package name */
    public static final C0083o f1175c = new C0083o(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1176a;

    /* renamed from: b  reason: collision with root package name */
    public Object f1177b;

    public /* synthetic */ C0083o(int i3) {
        this.f1176a = i3;
    }

    public static void b(FirebaseAuth firebaseAuth, Activity activity, TaskCompletionSource taskCompletionSource) {
        Task forException;
        if (activity == null) {
            taskCompletionSource.setException(new C0060j("ERROR_MISSING_ACTIVITY", "App verification failed - a valid Activity is required to complete the Recaptcha flow"));
            return;
        }
        J0.h hVar = firebaseAuth.f4353a;
        hVar.a();
        u.b(hVar.f762a, firebaseAuth);
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        if (B.b.d == null) {
            B.b bVar = new B.b();
            bVar.f54b = false;
            B.b.d = bVar;
        }
        B.b bVar2 = B.b.d;
        if (!bVar2.f54b) {
            bVar2.d(activity, new q(bVar2, activity, taskCompletionSource2));
            bVar2.f54b = true;
            new zzafa(firebaseAuth, activity).zza();
            forException = taskCompletionSource2.getTask();
        } else {
            forException = Tasks.forException(zzadr.zza(new Status(17057, "reCAPTCHA flow already in progress", null, null)));
        }
        forException.addOnSuccessListener(new E(1, taskCompletionSource)).addOnFailureListener(new E(2, taskCompletionSource));
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [E.b, java.lang.Object, com.google.android.gms.tasks.OnCompleteListener] */
    public Task a(FirebaseAuth firebaseAuth, String str, Activity activity, boolean z3, boolean z4, boolean z5, RecaptchaAction recaptchaAction) {
        boolean z6;
        Task task;
        F.e eVar = firebaseAuth.f4358g;
        B b3 = B.f1104c;
        J0.h hVar = firebaseAuth.f4353a;
        if (!zzafm.zza(hVar) && !eVar.f553a) {
            Log.i("o", "ForceRecaptchaV2Flow from phoneAuthOptions = " + z4 + ", ForceRecaptchav2Flow from firebaseSettings = " + eVar.f554b);
            if (!z4 && !eVar.f554b) {
                z6 = false;
            } else {
                z6 = true;
            }
            boolean z7 = z6;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            u uVar = b3.f1105a;
            uVar.getClass();
            if (System.currentTimeMillis() - uVar.f1190b < 3600000) {
                task = uVar.f1189a;
            } else {
                task = null;
            }
            if (task != null) {
                if (task.isSuccessful()) {
                    return Tasks.forResult(new G((String) task.getResult(), null, null));
                }
                Log.e("o", "Error in previous reCAPTCHAV2 flow: " + task.getException().getMessage());
                Log.e("o", "Continuing with application verification as normal");
            }
            if (!z7 && !z5) {
                if (firebaseAuth.f4363l == null) {
                    firebaseAuth.f4363l = new w(hVar, firebaseAuth);
                }
                Task continueWithTask = firebaseAuth.f4363l.n(firebaseAuth.f4362k, Boolean.FALSE).continueWithTask(new Object());
                ?? obj = new Object();
                obj.f446c = this;
                obj.d = taskCompletionSource;
                obj.f447g = firebaseAuth;
                obj.f448h = recaptchaAction;
                obj.f444a = str;
                obj.f449i = activity;
                obj.f445b = z3;
                obj.f450j = b3;
                continueWithTask.addOnCompleteListener(obj);
            } else {
                c(firebaseAuth, str, activity, z3, z7, b3, taskCompletionSource);
            }
            return taskCompletionSource.getTask();
        }
        return Tasks.forResult(new G(null, null, null));
    }

    public void c(FirebaseAuth firebaseAuth, String str, Activity activity, boolean z3, boolean z4, B b3, TaskCompletionSource taskCompletionSource) {
        Task<zzags> zza;
        if (z3 && !z4) {
            J0.h hVar = firebaseAuth.f4353a;
            hVar.a();
            IntegrityManager create = IntegrityManagerFactory.create(hVar.f762a);
            if (!TextUtils.isEmpty((String) this.f1177b)) {
                zza = Tasks.forResult(new zzags((String) this.f1177b));
            } else {
                zza = firebaseAuth.f4356e.zza();
            }
            Task<TContinuationResult> continueWithTask = zza.continueWithTask(firebaseAuth.f4376z, new D(this, str, create));
            L1.m mVar = new L1.m(3, false);
            mVar.f881b = this;
            mVar.f882c = taskCompletionSource;
            mVar.d = firebaseAuth;
            mVar.f883g = activity;
            continueWithTask.addOnCompleteListener(mVar);
            return;
        }
        b(firebaseAuth, activity, taskCompletionSource);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        long j3;
        if (exc instanceof J0.k) {
            C0573a c0573a = C0078j.f1166f;
            c0573a.e("Failure to refresh token; scheduling refresh after failure", new Object[0]);
            C0078j c0078j = (C0078j) ((x0) this.f1177b).f180b;
            int i3 = (int) c0078j.f1168b;
            if (i3 != 30 && i3 != 60 && i3 != 120 && i3 != 240 && i3 != 480) {
                if (i3 != 960) {
                    j3 = 30;
                } else {
                    j3 = 960;
                }
            } else {
                j3 = 2 * c0078j.f1168b;
            }
            c0078j.f1168b = j3;
            c0078j.f1167a = (c0078j.f1168b * 1000) + System.currentTimeMillis();
            long j4 = c0078j.f1167a;
            c0573a.e("Scheduling refresh for " + j4, new Object[0]);
            c0078j.d.postDelayed(c0078j.f1170e, c0078j.f1168b * 1000);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [N0.i, java.lang.Object] */
    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f1176a) {
            case 1:
                if (!task.isSuccessful()) {
                    return Tasks.forException(task.getException());
                }
                String str = ((C0066p) task.getResult()).f1021a;
                com.google.android.gms.common.internal.F.e(str);
                ?? obj = new Object();
                obj.f1162a = str;
                obj.f1165e = ((C0075g) this.f1177b).f1156a;
                return Tasks.forResult(obj);
            case 2:
                C0076h c0076h = (C0076h) this.f1177b;
                if (c0076h.d != null) {
                    if (task.isSuccessful()) {
                        O o3 = (O) task.getResult();
                        return Tasks.forResult(new O(o3.f1130a, o3.f1131b, c0076h.d));
                    }
                    Exception exception = task.getException();
                    if (exception instanceof C0063m) {
                        ((C0063m) exception).f1018b = c0076h.d;
                    }
                    return Tasks.forException(exception);
                }
                return task;
            case 3:
            default:
                if (task.isSuccessful()) {
                    return ((RecaptchaTasksClient) task.getResult()).executeTask((RecaptchaAction) this.f1177b);
                }
                Exception exception2 = task.getException();
                com.google.android.gms.common.internal.F.h(exception2);
                if (exception2 instanceof v) {
                    if (Log.isLoggable("RecaptchaHandler", 4)) {
                        String message = exception2.getMessage();
                        Log.i("RecaptchaHandler", "Ignoring error related to fetching recaptcha config - " + message);
                    }
                    return Tasks.forResult("");
                }
                return Tasks.forException(exception2);
            case 4:
                boolean isSuccessful = task.isSuccessful();
                AbstractC0221a abstractC0221a = (AbstractC0221a) this.f1177b;
                if (!isSuccessful) {
                    Exception exception3 = task.getException();
                    com.google.android.gms.common.internal.F.h(exception3);
                    String message2 = exception3.getMessage();
                    Log.e("RecaptchaCallWrapper", "Failed to get Recaptcha token, error - " + message2 + "\n\n Failing open with a fake token.");
                    return abstractC0221a.L("NO_RECAPTCHA");
                }
                return abstractC0221a.L((String) task.getResult());
        }
    }

    public /* synthetic */ C0083o(Object obj, int i3) {
        this.f1176a = i3;
        this.f1177b = obj;
    }
}
