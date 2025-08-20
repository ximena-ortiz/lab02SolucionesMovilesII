package com.google.android.gms.internal.p002firebaseauthapi;

import J0.h;
import W0.z;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import e1.C0549c;
import e1.InterfaceC0551e;
import java.net.URLConnection;
import java.util.concurrent.ExecutionException;
import y.V;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaef  reason: invalid package */
/* loaded from: classes.dex */
public final class zzaef {
    private Context zza;
    private zzaey zzb;
    private String zzc;
    private final h zzd;
    private boolean zze;
    private String zzf;

    public zzaef(Context context, h hVar, String str) {
        this.zze = false;
        F.h(context);
        this.zza = context;
        F.h(hVar);
        this.zzd = hVar;
        this.zzc = V.e("Android/Fallback/", str);
    }

    private static String zza(h hVar) {
        if (FirebaseAuth.getInstance(hVar).f4372v.get() == null) {
            return null;
        }
        throw new ClassCastException();
    }

    private static String zzb(h hVar) {
        InterfaceC0551e interfaceC0551e = (InterfaceC0551e) FirebaseAuth.getInstance(hVar).f4373w.get();
        if (interfaceC0551e != null) {
            try {
                return (String) Tasks.await(((C0549c) interfaceC0551e).a());
            } catch (InterruptedException | ExecutionException e3) {
                String message = e3.getMessage();
                Log.w("LocalRequestInterceptor", "Unable to get heartbeats: " + message);
            }
        }
        return null;
    }

    public final void zza(URLConnection uRLConnection) {
        String f3;
        if (this.zze) {
            f3 = z.f(this.zzc, "/FirebaseUI-Android");
        } else {
            f3 = z.f(this.zzc, "/FirebaseCore-Android");
        }
        if (this.zzb == null) {
            this.zzb = new zzaey(this.zza);
        }
        uRLConnection.setRequestProperty("X-Android-Package", this.zzb.zzb());
        uRLConnection.setRequestProperty("X-Android-Cert", this.zzb.zza());
        uRLConnection.setRequestProperty("Accept-Language", zzaee.zza());
        uRLConnection.setRequestProperty("X-Client-Version", f3);
        uRLConnection.setRequestProperty("X-Firebase-Locale", this.zzf);
        h hVar = this.zzd;
        hVar.a();
        uRLConnection.setRequestProperty("X-Firebase-GMPID", hVar.f764c.f773b);
        uRLConnection.setRequestProperty("X-Firebase-Client", zzb(this.zzd));
        String zza = zza(this.zzd);
        if (!TextUtils.isEmpty(zza)) {
            uRLConnection.setRequestProperty("X-Firebase-AppCheck", zza);
        }
        this.zzf = null;
    }

    public final void zzb(String str) {
        this.zzf = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zzaef(h hVar, String str) {
        this(hVar.f762a, hVar, str);
        hVar.a();
    }

    public final void zza(String str) {
        this.zze = !TextUtils.isEmpty(str);
    }
}
