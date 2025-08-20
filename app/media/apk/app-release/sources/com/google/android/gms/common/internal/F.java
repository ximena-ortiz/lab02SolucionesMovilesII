package com.google.android.gms.common.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public abstract class F {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f4074a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static boolean f4075b;

    /* renamed from: c  reason: collision with root package name */
    public static int f4076c;

    public static void a(String str, boolean z3) {
        if (z3) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(str));
    }

    public static void b(String str, boolean z3, Object... objArr) {
        if (z3) {
            return;
        }
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static void c(boolean z3) {
        if (z3) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void d(Handler handler) {
        String str;
        Looper myLooper = Looper.myLooper();
        if (myLooper != handler.getLooper()) {
            if (myLooper != null) {
                str = myLooper.getThread().getName();
            } else {
                str = "null current looper";
            }
            String name = handler.getLooper().getThread().getName();
            throw new IllegalStateException("Must be called on " + name + " thread, but got " + str + ".");
        }
    }

    public static void e(String str) {
        if (!TextUtils.isEmpty(str)) {
            return;
        }
        throw new IllegalArgumentException("Given String is empty or null");
    }

    public static void f(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            return;
        }
        throw new IllegalArgumentException(str2);
    }

    public static void g() {
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            String name = myLooper.getThread().getName();
            if (name == "GoogleApiHandler" || (name != null && name.equals("GoogleApiHandler"))) {
                throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
            }
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException(str);
    }

    public static void j(String str, boolean z3) {
        if (z3) {
            return;
        }
        throw new IllegalStateException(String.valueOf(str));
    }

    public static boolean k(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }

    public static com.google.android.gms.common.api.j l(Status status) {
        if (status.f3934c != null) {
            return new com.google.android.gms.common.api.j(status);
        }
        return new com.google.android.gms.common.api.j(status);
    }
}
