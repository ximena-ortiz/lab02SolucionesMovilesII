package D1;

import C1.AbstractActivityC0042e;
import C1.C0045h;
import N0.B;
import N0.C0083o;
import N0.G;
import android.app.Activity;
import android.content.Context;
import android.os.Trace;
import android.util.Log;
import androidx.lifecycle.t;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugin.platform.n;
import java.io.Serializable;
import java.util.HashMap;
/* loaded from: classes.dex */
public final class e implements OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public boolean f377a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f378b;

    /* renamed from: c  reason: collision with root package name */
    public final Serializable f379c;
    public final Object d;

    /* renamed from: g  reason: collision with root package name */
    public final Object f380g;

    /* renamed from: h  reason: collision with root package name */
    public Object f381h;

    /* renamed from: i  reason: collision with root package name */
    public Object f382i;

    public e(C0083o c0083o, FirebaseAuth firebaseAuth, String str, Activity activity, boolean z3, B b3, TaskCompletionSource taskCompletionSource) {
        this.f378b = firebaseAuth;
        this.f379c = str;
        this.d = activity;
        this.f377a = z3;
        this.f380g = b3;
        this.f381h = taskCompletionSource;
        this.f382i = c0083o;
    }

    public void a(I1.a aVar) {
        X1.a.d("FlutterEngineConnectionRegistry#add ".concat(aVar.getClass().getSimpleName()));
        try {
            Class<?> cls = aVar.getClass();
            HashMap hashMap = (HashMap) this.f378b;
            if (hashMap.containsKey(cls)) {
                Log.w("FlutterEngineCxnRegstry", "Attempted to register plugin (" + aVar + ") but it was already registered with this FlutterEngine (" + ((c) this.d) + ").");
                Trace.endSection();
                return;
            }
            aVar.toString();
            hashMap.put(aVar.getClass(), aVar);
            aVar.g((A1.b) this.f380g);
            if (aVar instanceof J1.a) {
                J1.a aVar2 = (J1.a) aVar;
                ((HashMap) this.f379c).put(aVar.getClass(), aVar2);
                if (e()) {
                    aVar2.c((d) this.f382i);
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void b(AbstractActivityC0042e abstractActivityC0042e, t tVar) {
        boolean z3;
        this.f382i = new d(abstractActivityC0042e, tVar);
        if (abstractActivityC0042e.getIntent() != null) {
            z3 = abstractActivityC0042e.getIntent().getBooleanExtra("enable-software-rendering", false);
        } else {
            z3 = false;
        }
        c cVar = (c) this.d;
        n nVar = cVar.f368r;
        nVar.u = z3;
        if (nVar.f5086c == null) {
            nVar.f5086c = abstractActivityC0042e;
            nVar.f5087e = cVar.f353b;
            B.d dVar = new B.d(cVar.f354c, 9);
            nVar.f5089g = dVar;
            dVar.f60c = nVar.f5103v;
            for (J1.a aVar : ((HashMap) this.f379c).values()) {
                if (this.f377a) {
                    aVar.d((d) this.f382i);
                } else {
                    aVar.c((d) this.f382i);
                }
            }
            this.f377a = false;
            return;
        }
        throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
    }

    public void c() {
        if (e()) {
            X1.a.d("FlutterEngineConnectionRegistry#detachFromActivity");
            try {
                for (J1.a aVar : ((HashMap) this.f379c).values()) {
                    aVar.e();
                }
                n nVar = ((c) this.d).f368r;
                B.d dVar = nVar.f5089g;
                if (dVar != null) {
                    dVar.f60c = null;
                }
                nVar.c();
                nVar.f5089g = null;
                nVar.f5086c = null;
                nVar.f5087e = null;
                this.f381h = null;
                this.f382i = null;
                Trace.endSection();
                return;
            } catch (Throwable th) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
    }

    public void d() {
        if (e()) {
            c();
        }
    }

    public boolean e() {
        if (((C0045h) this.f381h) != null) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        String message = exc.getMessage();
        Log.e("o", "Failed to get reCAPTCHA enterprise token: " + message + "\n\n Using fallback methods.");
        Object obj = this.f378b;
        boolean p3 = ((FirebaseAuth) obj).n().p();
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f381h;
        if (p3) {
            ((C0083o) this.f382i).c((FirebaseAuth) obj, (String) this.f379c, (Activity) this.d, this.f377a, false, (B) this.f380g, taskCompletionSource);
            return;
        }
        taskCompletionSource.setResult(new G(null, null, null));
    }

    public e(Context context, c cVar) {
        this.f378b = new HashMap();
        this.f379c = new HashMap();
        this.f377a = false;
        new HashMap();
        new HashMap();
        new HashMap();
        this.d = cVar;
        this.f380g = new A1.b(context, cVar.f354c, cVar.f368r.f5084a);
    }
}
