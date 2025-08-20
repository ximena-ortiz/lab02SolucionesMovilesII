package a0;

import A0.b;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
/* renamed from: a0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0222a extends l {
    private static final h zza;
    private static final com.google.android.gms.common.api.a zzb;
    private static final i zzc;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.common.api.h, java.lang.Object] */
    static {
        ?? obj = new Object();
        zza = obj;
        b bVar = new b(6);
        zzb = bVar;
        zzc = new i("SmsRetriever.API", bVar, obj);
    }

    public AbstractC0222a(Activity activity) {
        super(activity, activity, zzc, e.f3935h, k.f4053c);
    }

    public AbstractC0222a(Context context) {
        super(context, null, zzc, e.f3935h, k.f4053c);
    }
}
