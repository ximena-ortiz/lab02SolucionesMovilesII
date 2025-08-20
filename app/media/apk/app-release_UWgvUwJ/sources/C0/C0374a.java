package c0;

import android.content.Context;
import com.google.android.gms.common.api.l;
import e0.C0540d;
import p0.C0706f;
/* renamed from: c0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0374a extends l {

    /* renamed from: a  reason: collision with root package name */
    public static int f3669a = 1;

    public final synchronized int c() {
        int i3;
        try {
            i3 = f3669a;
            if (i3 == 1) {
                Context applicationContext = getApplicationContext();
                C0540d c0540d = C0540d.d;
                int c3 = c0540d.c(applicationContext, 12451000);
                if (c3 == 0) {
                    i3 = 4;
                    f3669a = 4;
                } else if (c0540d.a(applicationContext, c3, null) == null && C0706f.a(applicationContext, "com.google.android.gms.auth.api.fallback") != 0) {
                    i3 = 3;
                    f3669a = 3;
                } else {
                    i3 = 2;
                    f3669a = 2;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i3;
    }
}
