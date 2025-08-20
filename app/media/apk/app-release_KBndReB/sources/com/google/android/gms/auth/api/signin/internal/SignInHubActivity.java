package com.google.android.gms.auth.api.signin.internal;

import B.a;
import B.b;
import B.c;
import B.d;
import D1.i;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.o;
import d0.e;
import d0.j;
import i.l;
import java.lang.reflect.Modifier;
import java.util.Set;
import y.AbstractActivityC0859w;
/* loaded from: classes.dex */
public class SignInHubActivity extends AbstractActivityC0859w {

    /* renamed from: B  reason: collision with root package name */
    public static boolean f3917B = false;

    /* renamed from: A  reason: collision with root package name */
    public Intent f3918A;

    /* renamed from: w  reason: collision with root package name */
    public boolean f3919w = false;

    /* renamed from: x  reason: collision with root package name */
    public SignInConfiguration f3920x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f3921y;

    /* renamed from: z  reason: collision with root package name */
    public int f3922z;

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    public final void l() {
        d dVar = new d(this, g());
        i iVar = new i(this, 18);
        c cVar = (c) dVar.f60c;
        if (!cVar.d) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                l lVar = cVar.f56c;
                int a3 = i.d.a(lVar.f4935a, lVar.f4937c, 0);
                a aVar = (a3 < 0 || (r2 = lVar.f4936b[a3]) == l.d) ? null : null;
                if (aVar == null) {
                    try {
                        cVar.d = true;
                        Set set = o.f4056a;
                        synchronized (set) {
                        }
                        e eVar = new e(this, set);
                        if (e.class.isMemberClass() && !Modifier.isStatic(e.class.getModifiers())) {
                            throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + eVar);
                        }
                        a aVar2 = new a(eVar);
                        cVar.b(aVar2);
                        cVar.d = false;
                        b bVar = new b(aVar2.f49l, iVar);
                        aVar2.d(this, bVar);
                        b bVar2 = aVar2.f51n;
                        if (bVar2 != null) {
                            aVar2.g(bVar2);
                        }
                        aVar2.f50m = this;
                        aVar2.f51n = bVar;
                    } catch (Throwable th) {
                        cVar.d = false;
                        throw th;
                    }
                } else {
                    b bVar3 = new b(aVar.f49l, iVar);
                    aVar.d(this, bVar3);
                    b bVar4 = aVar.f51n;
                    if (bVar4 != null) {
                        aVar.g(bVar4);
                    }
                    aVar.f50m = this;
                    aVar.f51n = bVar3;
                }
                f3917B = false;
                return;
            }
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    public final void m(int i3) {
        Status status = new Status(i3, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        f3917B = false;
    }

    @Override // y.AbstractActivityC0859w, c.n, android.app.Activity
    public final void onActivityResult(int i3, int i4, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.f3919w) {
            return;
        }
        setResult(0);
        if (i3 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && (googleSignInAccount = signInAccount.f3913b) != null) {
                j A3 = j.A(this);
                GoogleSignInOptions googleSignInOptions = this.f3920x.f3916b;
                synchronized (A3) {
                    ((d0.b) A3.f4627b).d(googleSignInAccount, googleSignInOptions);
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.f3921y = true;
                this.f3922z = i4;
                this.f3918A = intent;
                l();
                return;
            } else if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                m(intExtra);
                return;
            }
        }
        m(8);
    }

    @Override // y.AbstractActivityC0859w, c.n, l.i, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        action.getClass();
        if ("com.google.android.gms.auth.NO_IMPL".equals(action)) {
            m(12500);
        } else if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
        } else {
            Bundle bundleExtra = intent.getBundleExtra("config");
            bundleExtra.getClass();
            SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
            if (signInConfiguration == null) {
                Log.e("AuthSignInClient", "Activity started with invalid configuration.");
                setResult(0);
                finish();
                return;
            }
            this.f3920x = signInConfiguration;
            if (bundle == null) {
                if (f3917B) {
                    setResult(0);
                    m(12502);
                    return;
                }
                f3917B = true;
                Intent intent2 = new Intent(action);
                if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
                    intent2.setPackage("com.google.android.gms");
                } else {
                    intent2.setPackage(getPackageName());
                }
                intent2.putExtra("config", this.f3920x);
                try {
                    startActivityForResult(intent2, 40962);
                    return;
                } catch (ActivityNotFoundException unused) {
                    this.f3919w = true;
                    Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
                    m(17);
                    return;
                }
            }
            boolean z3 = bundle.getBoolean("signingInGoogleApiClients");
            this.f3921y = z3;
            if (z3) {
                this.f3922z = bundle.getInt("signInResultCode");
                Intent intent3 = (Intent) bundle.getParcelable("signInResultData");
                intent3.getClass();
                this.f3918A = intent3;
                l();
            }
        }
    }

    @Override // y.AbstractActivityC0859w, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f3917B = false;
    }

    @Override // c.n, l.i, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f3921y);
        if (this.f3921y) {
            bundle.putInt("signInResultCode", this.f3922z);
            bundle.putParcelable("signInResultData", this.f3918A);
        }
    }
}
