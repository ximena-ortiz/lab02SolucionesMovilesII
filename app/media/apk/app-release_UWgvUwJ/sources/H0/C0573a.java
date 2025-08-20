package h0;

import android.util.Log;
import com.google.android.gms.common.internal.F;
import java.util.Locale;
/* renamed from: h0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0573a {

    /* renamed from: a  reason: collision with root package name */
    public final String f4820a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4821b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4822c;

    public C0573a(String str, String... strArr) {
        String sb;
        int i3 = 2;
        if (strArr.length == 0) {
            sb = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            sb = sb2.toString();
        }
        this.f4821b = sb;
        this.f4820a = str;
        F.b("tag \"%s\" is longer than the %d character maximum", str.length() <= 23, str, 23);
        while (i3 <= 7 && !Log.isLoggable(this.f4820a, i3)) {
            i3++;
        }
        this.f4822c = i3;
    }

    public final void a(String str, Object... objArr) {
        if (this.f4822c <= 3) {
            Log.d(this.f4820a, d(str, objArr));
        }
    }

    public final void b(String str, Exception exc, Object... objArr) {
        Log.e(this.f4820a, d(str, objArr), exc);
    }

    public final void c(String str, Object... objArr) {
        Log.e(this.f4820a, d(str, objArr));
    }

    public final String d(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f4821b.concat(str);
    }

    public final void e(String str, Object... objArr) {
        if (this.f4822c <= 2) {
            Log.v(this.f4820a, d(str, objArr));
        }
    }

    public final void f(String str, Object... objArr) {
        Log.w(this.f4820a, d(str, objArr));
    }
}
