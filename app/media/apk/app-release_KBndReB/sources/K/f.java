package K;

import W0.z;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import k2.AbstractC0603f;
import k2.o;
import n0.AbstractC0644a;
import u2.l;
import y.V;
/* loaded from: classes.dex */
public final class f extends g {

    /* renamed from: a  reason: collision with root package name */
    public final Object f791a;

    /* renamed from: b  reason: collision with root package name */
    public final String f792b;

    /* renamed from: c  reason: collision with root package name */
    public final int f793c;
    public final k d;

    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Throwable, K.k, java.lang.Exception] */
    public f(Object value, String str, a aVar, int i3) {
        Collection collection;
        kotlin.jvm.internal.i.e(value, "value");
        z.m(i3, "verificationMode");
        this.f791a = value;
        this.f792b = str;
        this.f793c = i3;
        String message = g.b(value, str);
        kotlin.jvm.internal.i.e(message, "message");
        ?? exc = new Exception(message);
        StackTraceElement[] stackTrace = exc.getStackTrace();
        kotlin.jvm.internal.i.d(stackTrace, "stackTrace");
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length >= 0) {
            if (length == 0) {
                collection = o.f5324a;
            } else {
                int length2 = stackTrace.length;
                if (length >= length2) {
                    collection = AbstractC0603f.S(stackTrace);
                } else if (length == 1) {
                    collection = AbstractC0644a.D(stackTrace[length2 - 1]);
                } else {
                    ArrayList arrayList = new ArrayList(length);
                    for (int i4 = length2 - length; i4 < length2; i4++) {
                        arrayList.add(stackTrace[i4]);
                    }
                    collection = arrayList;
                }
            }
            exc.setStackTrace((StackTraceElement[]) collection.toArray(new StackTraceElement[0]));
            this.d = exc;
            return;
        }
        throw new IllegalArgumentException(z.e("Requested element count ", length, " is less than zero.").toString());
    }

    @Override // K.g
    public final Object a() {
        int g3 = V.g(this.f793c);
        if (g3 != 0) {
            if (g3 != 1) {
                if (g3 != 2) {
                    throw new RuntimeException();
                }
                return null;
            }
            String message = g.b(this.f791a, this.f792b);
            kotlin.jvm.internal.i.e(message, "message");
            Log.d("f", message);
            return null;
        }
        throw this.d;
    }

    @Override // K.g
    public final g d(String str, l lVar) {
        return this;
    }
}
