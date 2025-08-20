package N0;

import M0.AbstractC0065o;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzaj;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
/* loaded from: classes.dex */
public final class u {

    /* renamed from: c  reason: collision with root package name */
    public static final zzaj f1188c = zzaj.zza("firebaseAppName", "firebaseUserUid", "operation", "tenantId", "verifyAssertionRequest", "statusCode", "statusMessage", "timestamp");
    public static final u d;

    /* renamed from: a  reason: collision with root package name */
    public Task f1189a;

    /* renamed from: b  reason: collision with root package name */
    public long f1190b;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, N0.u] */
    static {
        ?? obj = new Object();
        obj.f1190b = 0L;
        d = obj;
    }

    public static void a(Context context, Status status) {
        SharedPreferences.Editor edit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        edit.putInt("statusCode", status.f3932a);
        edit.putString("statusMessage", status.f3933b);
        edit.putLong("timestamp", System.currentTimeMillis());
        edit.commit();
    }

    public static void b(Context context, FirebaseAuth firebaseAuth) {
        com.google.android.gms.common.internal.F.h(context);
        com.google.android.gms.common.internal.F.h(firebaseAuth);
        SharedPreferences.Editor edit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        J0.h hVar = firebaseAuth.f4353a;
        hVar.a();
        edit.putString("firebaseAppName", hVar.f763b);
        edit.commit();
    }

    public static void c(Context context, FirebaseAuth firebaseAuth, AbstractC0065o abstractC0065o) {
        com.google.android.gms.common.internal.F.h(context);
        SharedPreferences.Editor edit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        J0.h hVar = firebaseAuth.f4353a;
        hVar.a();
        edit.putString("firebaseAppName", hVar.f763b);
        edit.putString("firebaseUserUid", ((C0073e) abstractC0065o).f1143b.f1134a);
        edit.commit();
    }

    public static void d(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        zzaj zzajVar = f1188c;
        int size = zzajVar.size();
        int i3 = 0;
        while (i3 < size) {
            E e3 = zzajVar.get(i3);
            i3++;
            edit.remove((String) e3);
        }
        edit.commit();
    }
}
