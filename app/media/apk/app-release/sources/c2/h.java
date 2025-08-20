package c2;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.Provider;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;
/* loaded from: classes.dex */
public final class h extends j {

    /* renamed from: e  reason: collision with root package name */
    public final Method f3831e;

    /* renamed from: f  reason: collision with root package name */
    public final Method f3832f;

    /* renamed from: g  reason: collision with root package name */
    public final Method f3833g;

    /* renamed from: h  reason: collision with root package name */
    public final Class f3834h;

    /* renamed from: i  reason: collision with root package name */
    public final Class f3835i;

    public h(Method method, Method method2, Method method3, Class cls, Class cls2, Provider provider) {
        super(provider);
        this.f3831e = method;
        this.f3832f = method2;
        this.f3833g = method3;
        this.f3834h = cls;
        this.f3835i = cls2;
    }

    @Override // c2.j
    public final void a(SSLSocket sSLSocket) {
        try {
            this.f3833g.invoke(null, sSLSocket);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InvocationTargetException e3) {
            j.f3839b.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", (Throwable) e3);
        }
    }

    @Override // c2.j
    public final void c(SSLSocket sSLSocket, String str, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            k kVar = (k) list.get(i3);
            if (kVar != k.HTTP_1_0) {
                arrayList.add(kVar.f3846a);
            }
        }
        try {
            this.f3831e.invoke(null, sSLSocket, Proxy.newProxyInstance(j.class.getClassLoader(), new Class[]{this.f3834h, this.f3835i}, new i(arrayList)));
        } catch (IllegalAccessException e3) {
            throw new AssertionError(e3);
        } catch (InvocationTargetException e4) {
            throw new AssertionError(e4);
        }
    }

    @Override // c2.j
    public final String d(SSLSocket sSLSocket) {
        try {
            i iVar = (i) Proxy.getInvocationHandler(this.f3832f.invoke(null, sSLSocket));
            boolean z3 = iVar.f3837b;
            if (!z3 && iVar.f3838c == null) {
                j.f3839b.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                return null;
            } else if (z3) {
                return null;
            } else {
                return iVar.f3838c;
            }
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InvocationTargetException unused2) {
            throw new AssertionError();
        }
    }

    @Override // c2.j
    public final int e() {
        return 1;
    }
}
