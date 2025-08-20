package X1;

import android.os.Trace;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public abstract class a implements AutoCloseable {
    public static String a(String str) {
        if (str.length() >= 124) {
            return str.substring(0, 124) + "...";
        }
        return str;
    }

    public static void d(String str) {
        Trace.beginSection(AbstractC0822g.r(a(str)));
    }
}
