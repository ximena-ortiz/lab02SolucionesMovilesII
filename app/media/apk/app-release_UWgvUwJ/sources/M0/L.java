package M0;

import N0.C0077i;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzae;
import com.google.android.gms.internal.p002firebaseauthapi.zzahk;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import y.V;
/* loaded from: classes.dex */
public final class L implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f970a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ v f971b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f972c;
    public final /* synthetic */ FirebaseAuth d;

    public /* synthetic */ L(FirebaseAuth firebaseAuth, v vVar, String str, int i3) {
        this.f970a = i3;
        this.f971b = vVar;
        this.f972c = str;
        this.d = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [M0.M] */
    /* JADX WARN: Type inference failed for: r3v5, types: [M0.O] */
    /* JADX WARN: Type inference failed for: r6v20, types: [M0.M] */
    /* JADX WARN: Type inference failed for: r8v9, types: [M0.O] */
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z4;
        boolean z5;
        boolean z6;
        String str6 = "NO_RECAPTCHA";
        FirebaseAuth firebaseAuth = this.d;
        String str7 = this.f972c;
        String str8 = "Error while validating application identity: ";
        v vVar = this.f971b;
        switch (this.f970a) {
            case 0:
                if (!task.isSuccessful()) {
                    Exception exception = task.getException();
                    if (exception != null) {
                        str = exception.getMessage();
                    } else {
                        str = "";
                    }
                    Log.e("FirebaseAuth", "Error while validating application identity: " + str);
                    if (exception != null && ((exception instanceof C0061k) || ((exception instanceof C0060j) && ((C0060j) exception).f1016a.endsWith("UNAUTHORIZED_DOMAIN")))) {
                        FirebaseAuth.j((J0.j) exception, vVar, str7);
                        return;
                    }
                    Log.e("FirebaseAuth", "Proceeding without any application identifier.");
                }
                N0.G g3 = (N0.G) task.getResult();
                firebaseAuth.getClass();
                long longValue = vVar.f1031b.longValue();
                if (longValue >= 0 && longValue <= 120) {
                    String str9 = vVar.f1033e;
                    com.google.android.gms.common.internal.F.e(str9);
                    String str10 = g3.f1115c;
                    if (!zzae.zzc(str10) || firebaseAuth.n() == null || !firebaseAuth.n().p()) {
                        str6 = str10;
                    }
                    if (vVar.f1035g != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    String str11 = firebaseAuth.f4360i;
                    String str12 = firebaseAuth.f4362k;
                    boolean r3 = firebaseAuth.r();
                    String str13 = g3.f1113a;
                    String str14 = g3.f1114b;
                    zzahk zzahkVar = new zzahk(str9, longValue, z3, str11, str12, str13, str14, str6, r3);
                    Q1.S s2 = vVar.f1032c;
                    F.e eVar = firebaseAuth.f4358g;
                    String str15 = (String) eVar.f555c;
                    if (str15 != null && ((String) eVar.d) != null && str9 != null && str9.equals(str15)) {
                        s2 = new M(firebaseAuth, s2);
                    }
                    if (TextUtils.isEmpty(g3.f1113a)) {
                        N0.G g4 = new N0.G(str13, str14, str6);
                        if (!vVar.f1038j) {
                            s2 = new O(firebaseAuth, vVar, g4, s2);
                        }
                    }
                    firebaseAuth.f4356e.zza(firebaseAuth.f4353a, zzahkVar, s2, vVar.f1034f, vVar.d);
                    return;
                }
                throw new IllegalArgumentException("We only support 0-120 seconds for sms-auto-retrieval timeout");
            default:
                if (!task.isSuccessful()) {
                    Exception exception2 = task.getException();
                    if (exception2 != null) {
                        str8 = V.e("Error while validating application identity: ", exception2.getMessage());
                    }
                    Log.e("FirebaseAuth", str8);
                    if (exception2 != null && ((exception2 instanceof C0061k) || ((exception2 instanceof C0060j) && ((C0060j) exception2).f1016a.endsWith("UNAUTHORIZED_DOMAIN")))) {
                        FirebaseAuth.j((J0.j) exception2, vVar, str7);
                        return;
                    }
                    Log.e("FirebaseAuth", "Proceeding without any application identifier.");
                    str4 = null;
                    str2 = null;
                    str3 = null;
                } else {
                    str2 = ((N0.G) task.getResult()).f1113a;
                    str3 = ((N0.G) task.getResult()).f1114b;
                    str4 = ((N0.G) task.getResult()).f1115c;
                }
                long longValue2 = vVar.f1031b.longValue();
                String str16 = vVar.f1033e;
                Q1.S s3 = vVar.f1032c;
                F.e eVar2 = firebaseAuth.f4358g;
                String str17 = (String) eVar2.f555c;
                if (str17 != null && ((String) eVar2.d) != null && str16 != null && str16.equals(str17)) {
                    s3 = new M(firebaseAuth, s3);
                }
                if (TextUtils.isEmpty(str2)) {
                    N0.G g5 = (N0.G) task.getResult();
                    if (!vVar.f1038j) {
                        s3 = new O(firebaseAuth, vVar, g5, s3);
                    }
                }
                Q1.S s4 = s3;
                C0077i c0077i = vVar.f1036h;
                com.google.android.gms.common.internal.F.h(c0077i);
                if (zzae.zzc(str4) && firebaseAuth.n() != null && firebaseAuth.n().p()) {
                    str5 = "NO_RECAPTCHA";
                } else {
                    str5 = str4;
                }
                if (c0077i.f1162a != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    String str18 = vVar.f1033e;
                    com.google.android.gms.common.internal.F.h(str18);
                    String str19 = firebaseAuth.f4360i;
                    if (vVar.f1035g != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    firebaseAuth.f4356e.zza(c0077i, str18, str19, longValue2, z6, false, str2, str3, str5, firebaseAuth.r(), (x) s4, vVar.d, vVar.f1034f);
                    return;
                }
                z zVar = vVar.f1037i;
                com.google.android.gms.common.internal.F.h(zVar);
                String str20 = firebaseAuth.f4360i;
                if (vVar.f1035g != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                firebaseAuth.f4356e.zza(c0077i, zVar, str20, longValue2, z5, false, str2, str3, str5, firebaseAuth.r(), (x) s4, vVar.d, vVar.f1034f);
                return;
        }
    }
}
