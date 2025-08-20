package G2;

import a.AbstractC0221a;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f673a = 0;

    static {
        Object n3;
        Object n4;
        Exception exc = new Exception();
        String simpleName = AbstractC0221a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            n3 = n2.a.class.getCanonicalName();
        } catch (Throwable th) {
            n3 = AbstractC0832d.n(th);
        }
        if (j2.f.a(n3) != null) {
            n3 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) n3;
        try {
            n4 = v.class.getCanonicalName();
        } catch (Throwable th2) {
            n4 = AbstractC0832d.n(th2);
        }
        if (j2.f.a(n4) != null) {
            n4 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) n4;
    }
}
