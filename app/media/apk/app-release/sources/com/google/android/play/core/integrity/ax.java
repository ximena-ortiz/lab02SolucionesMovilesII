package com.google.android.play.core.integrity;

import android.content.Context;
/* loaded from: classes.dex */
final class ax {

    /* renamed from: a  reason: collision with root package name */
    private static aw f4275a;

    public static synchronized aw a(Context context) {
        aw awVar;
        synchronized (ax.class) {
            try {
                if (f4275a == null) {
                    u uVar = new u(null);
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    uVar.a(context);
                    f4275a = uVar.b();
                }
                awVar = f4275a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return awVar;
    }
}
