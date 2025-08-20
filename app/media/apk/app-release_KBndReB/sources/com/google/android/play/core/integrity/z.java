package com.google.android.play.core.integrity;

import android.content.Context;
/* loaded from: classes.dex */
final class z {

    /* renamed from: a  reason: collision with root package name */
    private static s f4350a;

    public static synchronized s a(Context context) {
        s sVar;
        synchronized (z.class) {
            try {
                if (f4350a == null) {
                    q qVar = new q(null);
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    qVar.a(context);
                    f4350a = qVar.b();
                }
                sVar = f4350a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sVar;
    }
}
