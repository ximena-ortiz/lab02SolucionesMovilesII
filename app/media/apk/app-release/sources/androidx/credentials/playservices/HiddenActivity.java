package androidx.credentials.playservices;

import C1.E;
import R1.d;
import Z.r;
import Z.s;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.f;
import com.google.android.gms.common.api.internal.AbstractC0437y;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.p001authapi.zbaw;
import com.google.android.gms.internal.p001authapi.zbbg;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.internal.i;
import q0.AbstractC0721a;
import s0.C0737a;
import t0.C0793y;
import v.C0803c;
import w.AbstractC0815a;
/* loaded from: classes.dex */
public class HiddenActivity extends Activity {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f3361c = 0;

    /* renamed from: a  reason: collision with root package name */
    public ResultReceiver f3362a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3363b;

    public final void a(ResultReceiver resultReceiver, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", true);
        bundle.putString("EXCEPTION_TYPE", str);
        bundle.putString("EXCEPTION_MESSAGE", str2);
        resultReceiver.send(f.API_PRIORITY_OTHER, bundle);
        finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i3, int i4, Intent intent) {
        super.onActivityResult(i3, i4, intent);
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", false);
        bundle.putInt("ACTIVITY_REQUEST_CODE", i3);
        bundle.putParcelable("RESULT_DATA", intent);
        ResultReceiver resultReceiver = this.f3362a;
        if (resultReceiver != null) {
            resultReceiver.send(i4, bundle);
        }
        this.f3363b = false;
        finish();
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [com.google.android.gms.common.api.l, s0.a] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object, Z.r] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, Z.s] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, com.google.android.gms.common.api.internal.a] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, Z.s] */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        String stringExtra = getIntent().getStringExtra("TYPE");
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("RESULT_RECEIVER");
        this.f3362a = resultReceiver;
        if (resultReceiver == null) {
            finish();
        }
        if (bundle != null) {
            this.f3363b = bundle.getBoolean("androidx.credentials.playservices.AWAITING_RESULT", false);
        }
        if (this.f3363b) {
            return;
        }
        if (stringExtra != null) {
            Task task = null;
            switch (stringExtra.hashCode()) {
                case -441061071:
                    if (stringExtra.equals("BEGIN_SIGN_IN")) {
                        Z.f fVar = (Z.f) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (fVar != null) {
                            task = new zbbg((Activity) this, (s) new Object()).beginSignIn(fVar).addOnSuccessListener(new d(new C0803c(this, intExtra, 0), 19)).addOnFailureListener(new OnFailureListener(this) { // from class: v.b

                                /* renamed from: b  reason: collision with root package name */
                                public final /* synthetic */ HiddenActivity f5849b;

                                {
                                    this.f5849b = this;
                                }

                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception e3) {
                                    String str = "CREATE_UNKNOWN";
                                    String str2 = "GET_NO_CREDENTIALS";
                                    HiddenActivity this$0 = this.f5849b;
                                    switch (r2) {
                                        case 0:
                                            int i3 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver2 = this$0.f3362a;
                                            i.b(resultReceiver2);
                                            this$0.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + e3.getMessage());
                                            return;
                                        case 1:
                                            int i4 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver3 = this$0.f3362a;
                                            i.b(resultReceiver3);
                                            this$0.a(resultReceiver3, str, "During save password, found password failure response from one tap " + e3.getMessage());
                                            return;
                                        case 2:
                                            int i5 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver4 = this$0.f3362a;
                                            i.b(resultReceiver4);
                                            this$0.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + e3.getMessage());
                                            return;
                                        default:
                                            int i6 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver5 = this$0.f3362a;
                                            i.b(resultReceiver5);
                                            this$0.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + e3.getMessage());
                                            return;
                                    }
                                }
                            });
                        }
                        if (task == null) {
                            Log.i("HiddenActivity", "During begin sign in, params is null, nothing to launch for begin sign in");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 15545322:
                    if (stringExtra.equals("CREATE_PUBLIC_KEY_CREDENTIAL")) {
                        C0793y c0793y = (C0793y) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra2 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (c0793y != null) {
                            int i3 = AbstractC0721a.f5590a;
                            com.google.android.gms.common.api.d dVar = e.f3935h;
                            ?? obj = new Object();
                            Looper mainLooper = getMainLooper();
                            F.i(mainLooper, "Looper must not be null.");
                            ?? lVar = new l(this, this, C0737a.f5654a, dVar, new k(obj, mainLooper));
                            E a3 = AbstractC0437y.a();
                            a3.f247c = new d0.j((C0737a) lVar, c0793y);
                            a3.f246b = 5407;
                            task = lVar.doRead(a3.a()).addOnSuccessListener(new d(new C0803c(this, intExtra2, 2), 16)).addOnFailureListener(new OnFailureListener(this) { // from class: v.b

                                /* renamed from: b  reason: collision with root package name */
                                public final /* synthetic */ HiddenActivity f5849b;

                                {
                                    this.f5849b = this;
                                }

                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception e3) {
                                    String str = "CREATE_UNKNOWN";
                                    String str2 = "GET_NO_CREDENTIALS";
                                    HiddenActivity this$0 = this.f5849b;
                                    switch (r2) {
                                        case 0:
                                            int i32 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver2 = this$0.f3362a;
                                            i.b(resultReceiver2);
                                            this$0.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + e3.getMessage());
                                            return;
                                        case 1:
                                            int i4 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver3 = this$0.f3362a;
                                            i.b(resultReceiver3);
                                            this$0.a(resultReceiver3, str, "During save password, found password failure response from one tap " + e3.getMessage());
                                            return;
                                        case 2:
                                            int i5 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver4 = this$0.f3362a;
                                            i.b(resultReceiver4);
                                            this$0.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + e3.getMessage());
                                            return;
                                        default:
                                            int i6 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver5 = this$0.f3362a;
                                            i.b(resultReceiver5);
                                            this$0.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + e3.getMessage());
                                            return;
                                    }
                                }
                            });
                        }
                        if (task == null) {
                            Log.w("HiddenActivity", "During create public key credential, request is null, so nothing to launch for public key credentials");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1246634622:
                    if (stringExtra.equals("CREATE_PASSWORD")) {
                        Z.l lVar2 = (Z.l) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra3 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (lVar2 != null) {
                            task = new zbaw((Activity) this, (r) new Object()).savePassword(lVar2).addOnSuccessListener(new d(new C0803c(this, intExtra3, 1), 17)).addOnFailureListener(new OnFailureListener(this) { // from class: v.b

                                /* renamed from: b  reason: collision with root package name */
                                public final /* synthetic */ HiddenActivity f5849b;

                                {
                                    this.f5849b = this;
                                }

                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception e3) {
                                    String str = "CREATE_UNKNOWN";
                                    String str2 = "GET_NO_CREDENTIALS";
                                    HiddenActivity this$0 = this.f5849b;
                                    switch (r2) {
                                        case 0:
                                            int i32 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver2 = this$0.f3362a;
                                            i.b(resultReceiver2);
                                            this$0.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + e3.getMessage());
                                            return;
                                        case 1:
                                            int i4 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver3 = this$0.f3362a;
                                            i.b(resultReceiver3);
                                            this$0.a(resultReceiver3, str, "During save password, found password failure response from one tap " + e3.getMessage());
                                            return;
                                        case 2:
                                            int i5 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver4 = this$0.f3362a;
                                            i.b(resultReceiver4);
                                            this$0.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + e3.getMessage());
                                            return;
                                        default:
                                            int i6 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver5 = this$0.f3362a;
                                            i.b(resultReceiver5);
                                            this$0.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + e3.getMessage());
                                            return;
                                    }
                                }
                            });
                        }
                        if (task == null) {
                            Log.i("HiddenActivity", "During save password, params is null, nothing to launch for create password");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1980564212:
                    if (stringExtra.equals("SIGN_IN_INTENT")) {
                        Z.j jVar = (Z.j) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra4 = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (jVar != null) {
                            task = new zbbg((Activity) this, (s) new Object()).getSignInIntent(jVar).addOnSuccessListener(new d(new C0803c(this, intExtra4, 3), 18)).addOnFailureListener(new OnFailureListener(this) { // from class: v.b

                                /* renamed from: b  reason: collision with root package name */
                                public final /* synthetic */ HiddenActivity f5849b;

                                {
                                    this.f5849b = this;
                                }

                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception e3) {
                                    String str = "CREATE_UNKNOWN";
                                    String str2 = "GET_NO_CREDENTIALS";
                                    HiddenActivity this$0 = this.f5849b;
                                    switch (r2) {
                                        case 0:
                                            int i32 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver2 = this$0.f3362a;
                                            i.b(resultReceiver2);
                                            this$0.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + e3.getMessage());
                                            return;
                                        case 1:
                                            int i4 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver3 = this$0.f3362a;
                                            i.b(resultReceiver3);
                                            this$0.a(resultReceiver3, str, "During save password, found password failure response from one tap " + e3.getMessage());
                                            return;
                                        case 2:
                                            int i5 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver4 = this$0.f3362a;
                                            i.b(resultReceiver4);
                                            this$0.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + e3.getMessage());
                                            return;
                                        default:
                                            int i6 = HiddenActivity.f3361c;
                                            i.e(this$0, "this$0");
                                            i.e(e3, "e");
                                            if ((e3 instanceof j) && AbstractC0815a.f5914a.contains(Integer.valueOf(((j) e3).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver5 = this$0.f3362a;
                                            i.b(resultReceiver5);
                                            this$0.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + e3.getMessage());
                                            return;
                                    }
                                }
                            });
                        }
                        if (task == null) {
                            Log.i("HiddenActivity", "During get sign-in intent, params is null, nothing to launch for get sign-in intent");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
            }
        }
        Log.w("HiddenActivity", "Activity handed an unsupported type");
        finish();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        i.e(outState, "outState");
        outState.putBoolean("androidx.credentials.playservices.AWAITING_RESULT", this.f3363b);
        super.onSaveInstanceState(outState);
    }
}
