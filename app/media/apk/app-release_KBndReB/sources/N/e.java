package N;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import e0.C0545i;
import n1.C;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final ClassLoader f1079a;

    /* renamed from: b  reason: collision with root package name */
    public final D1.i f1080b;

    /* renamed from: c  reason: collision with root package name */
    public final C0545i f1081c;

    public e(ClassLoader classLoader, D1.i iVar) {
        this.f1079a = classLoader;
        this.f1080b = iVar;
        this.f1081c = new C0545i(classLoader, 3);
    }

    public final WindowLayoutComponent a() {
        C0545i c0545i = this.f1081c;
        c0545i.getClass();
        boolean z3 = false;
        try {
            new J.a(c0545i, 0).invoke();
            if (C.A("WindowExtensionsProvider#getWindowExtensions is not valid", new J.a(c0545i, 1)) && C.A("WindowExtensions#getWindowLayoutComponent is not valid", new d(this, 3)) && C.A("FoldingFeature class is not valid", new d(this, 0))) {
                int a3 = K.e.a();
                if (a3 == 1) {
                    z3 = b();
                } else if (2 <= a3 && a3 <= Integer.MAX_VALUE && b()) {
                    if (C.A("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new d(this, 2))) {
                        z3 = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!z3) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    public final boolean b() {
        return C.A("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new d(this, 1));
    }
}
