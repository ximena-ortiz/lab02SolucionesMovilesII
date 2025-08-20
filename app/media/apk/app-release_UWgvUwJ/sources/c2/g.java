package c2;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* loaded from: classes.dex */
public final class g extends j {

    /* renamed from: e  reason: collision with root package name */
    public final Method f3829e;

    /* renamed from: f  reason: collision with root package name */
    public final Method f3830f;

    public g(Provider provider, Method method, Method method2) {
        super(provider);
        this.f3829e = method;
        this.f3830f = method2;
    }

    @Override // c2.j
    public final void c(SSLSocket sSLSocket, String str, List list) {
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            if (kVar != k.HTTP_1_0) {
                arrayList.add(kVar.f3846a);
            }
        }
        try {
            this.f3829e.invoke(sSLParameters, arrayList.toArray(new String[arrayList.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    @Override // c2.j
    public final String d(SSLSocket sSLSocket) {
        try {
            return (String) this.f3830f.invoke(sSLSocket, null);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    @Override // c2.j
    public final int e() {
        return 1;
    }
}
