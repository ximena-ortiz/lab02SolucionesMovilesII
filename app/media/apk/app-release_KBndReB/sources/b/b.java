package B;

import C1.E;
import D1.i;
import M0.AbstractC0065o;
import M0.K;
import M1.f;
import N0.p;
import Q1.x;
import W1.B;
import W1.C0170w;
import W1.s0;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Parcelable;
import android.view.KeyEvent;
import androidx.lifecycle.z;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.p002firebaseauthapi.zzaic;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import d0.e;
import f0.InterfaceC0558b;
import java.util.ArrayList;
import x0.AbstractC0832d;
import y.V;
/* loaded from: classes.dex */
public final class b implements z {
    public static b d;

    /* renamed from: g  reason: collision with root package name */
    public static x f52g;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f53a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f54b;

    /* renamed from: c  reason: collision with root package name */
    public Object f55c;

    public /* synthetic */ b() {
        this.f53a = 2;
    }

    public static K c(Intent intent) {
        InterfaceC0558b o3;
        F.h(intent);
        Parcelable.Creator<zzaic> creator = zzaic.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("com.google.firebase.auth.internal.VERIFY_ASSERTION_REQUEST");
        if (byteArrayExtra == null) {
            o3 = null;
        } else {
            o3 = AbstractC0832d.o(byteArrayExtra, creator);
        }
        return K.k(((zzaic) o3).zzc(true));
    }

    public static void e(Context context) {
        b bVar = d;
        bVar.f54b = false;
        if (((BroadcastReceiver) bVar.f55c) != null) {
            D.c a3 = D.c.a(context);
            BroadcastReceiver broadcastReceiver = (BroadcastReceiver) d.f55c;
            synchronized (a3.f348b) {
                try {
                    ArrayList arrayList = (ArrayList) a3.f348b.remove(broadcastReceiver);
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            D.b bVar2 = (D.b) arrayList.get(size);
                            bVar2.d = true;
                            for (int i3 = 0; i3 < bVar2.f342a.countActions(); i3++) {
                                String action = bVar2.f342a.getAction(i3);
                                ArrayList arrayList2 = (ArrayList) a3.f349c.get(action);
                                if (arrayList2 != null) {
                                    for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                        D.b bVar3 = (D.b) arrayList2.get(size2);
                                        if (bVar3.f343b == broadcastReceiver) {
                                            bVar3.d = true;
                                            arrayList2.remove(size2);
                                        }
                                    }
                                    if (arrayList2.size() <= 0) {
                                        a3.f349c.remove(action);
                                    }
                                }
                            }
                        }
                    }
                } finally {
                }
            }
        }
        d.f55c = null;
    }

    public void a(boolean z3) {
        if (!this.f54b) {
            this.f54b = true;
            E e3 = (E) this.f55c;
            int i3 = e3.f246b - 1;
            e3.f246b = i3;
            boolean z4 = z3 | e3.f245a;
            e3.f245a = z4;
            if (i3 == 0 && !z4) {
                ((A1.b) e3.d).c0((KeyEvent) e3.f247c);
                return;
            }
            return;
        }
        throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
    }

    public void b(int i3) {
        String str;
        this.f54b = true;
        if (f52g != null) {
            int g3 = V.g(i3);
            if (g3 != 0) {
                if (g3 != 1) {
                    x xVar = f52g;
                    if (i3 != 1) {
                        if (i3 == 2) {
                            str = "LATEST";
                        } else {
                            throw null;
                        }
                    } else {
                        str = "LEGACY";
                    }
                    xVar.b(new C0170w(str, "Unknown renderer type", "Initialized with unknown renderer type"));
                } else {
                    f52g.a(s0.LATEST);
                }
            } else {
                f52g.a(s0.LEGACY);
            }
            f52g = null;
        }
    }

    public void d(Activity activity, BroadcastReceiver broadcastReceiver) {
        this.f55c = broadcastReceiver;
        D.c a3 = D.c.a(activity);
        IntentFilter intentFilter = new IntentFilter("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT");
        synchronized (a3.f348b) {
            try {
                D.b bVar = new D.b(intentFilter, broadcastReceiver);
                ArrayList arrayList = (ArrayList) a3.f348b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    a3.f348b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(bVar);
                for (int i3 = 0; i3 < intentFilter.countActions(); i3++) {
                    String action = intentFilter.getAction(i3);
                    ArrayList arrayList2 = (ArrayList) a3.f349c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        a3.f349c.put(action, arrayList2);
                    }
                    arrayList2.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean f(Activity activity, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, AbstractC0065o abstractC0065o) {
        if (!this.f54b) {
            d(activity, new p(this, activity, taskCompletionSource, firebaseAuth, abstractC0065o));
            this.f54b = true;
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.z
    public void m(Object obj) {
        i iVar = (i) this.f55c;
        iVar.getClass();
        Void r3 = (Void) obj;
        SignInHubActivity signInHubActivity = (SignInHubActivity) iVar.f393b;
        signInHubActivity.setResult(signInHubActivity.f3922z, signInHubActivity.f3918A);
        signInHubActivity.finish();
        this.f54b = true;
    }

    public String toString() {
        switch (this.f53a) {
            case 0:
                return ((i) this.f55c).toString();
            default:
                return super.toString();
        }
    }

    public b(Context context, f fVar) {
        this.f53a = 3;
        this.f54b = false;
        this.f55c = context;
        new A1.b((Object) fVar, (Object) "dev.flutter.pigeon.google_maps_flutter_android.MapsInitializerApi.initializeWithPreferredRenderer", (Object) B.d).i0(new R1.d(this, 9));
    }

    public b(E e3) {
        this.f53a = 1;
        this.f55c = e3;
        this.f54b = false;
    }

    public b(e eVar, i iVar) {
        this.f53a = 0;
        this.f54b = false;
        this.f55c = iVar;
    }
}
