package c2;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.security.AccessController;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivilegedActionException;
import java.security.Provider;
import java.security.Security;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
/* loaded from: classes.dex */
public class j {

    /* renamed from: b  reason: collision with root package name */
    public static final Logger f3839b = Logger.getLogger(j.class.getName());

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f3840c = {"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};
    public static final j d;

    /* renamed from: a  reason: collision with root package name */
    public final Provider f3841a;

    static {
        Logger logger;
        Provider provider;
        j jVar;
        int i3;
        String[] strArr;
        Provider[] providers = Security.getProviders();
        int length = providers.length;
        int i4 = 0;
        loop0: while (true) {
            logger = f3839b;
            if (i4 < length) {
                Provider provider2 = providers[i4];
                for (String str : f3840c) {
                    if (str.equals(provider2.getClass().getName())) {
                        logger.log(Level.FINE, "Found registered provider {0}", str);
                        provider = provider2;
                        break loop0;
                    }
                }
                i4++;
            } else {
                logger.log(Level.WARNING, "Unable to find Conscrypt");
                provider = null;
                break;
            }
        }
        if (provider != null) {
            A1.b bVar = new A1.b((Object) null, (Object) "setUseSessionTickets", (Object) new Class[]{Boolean.TYPE});
            A1.b bVar2 = new A1.b((Object) null, (Object) "setHostname", (Object) new Class[]{String.class});
            A1.b bVar3 = new A1.b((Object) byte[].class, (Object) "getAlpnSelectedProtocol", (Object) new Class[0]);
            A1.b bVar4 = new A1.b((Object) null, (Object) "setAlpnProtocols", (Object) new Class[]{byte[].class});
            try {
                Class<?> cls = Class.forName("android.net.TrafficStats");
                cls.getMethod("tagSocket", Socket.class);
                cls.getMethod("untagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
            }
            if (!provider.getName().equals("GmsCore_OpenSSL") && !provider.getName().equals("Conscrypt") && !provider.getName().equals("Ssl_Guard")) {
                try {
                    j.class.getClassLoader().loadClass("android.net.Network");
                } catch (ClassNotFoundException e3) {
                    logger.log(Level.FINE, "Can't find class", (Throwable) e3);
                    try {
                        j.class.getClassLoader().loadClass("android.app.ActivityOptions");
                        i3 = 2;
                    } catch (ClassNotFoundException e4) {
                        logger.log(Level.FINE, "Can't find class", (Throwable) e4);
                        i3 = 3;
                    }
                }
            }
            i3 = 1;
            jVar = new f(bVar, bVar2, bVar3, bVar4, provider, i3);
        } else {
            try {
                Provider provider3 = SSLContext.getDefault().getProvider();
                try {
                    try {
                        SSLContext sSLContext = SSLContext.getInstance("TLS", provider3);
                        sSLContext.init(null, null, null);
                        ((Method) AccessController.doPrivileged(new C0413e(0))).invoke(sSLContext.createSSLEngine(), null);
                        jVar = new g(provider3, (Method) AccessController.doPrivileged(new C0413e(1)), (Method) AccessController.doPrivileged(new C0413e(2)));
                    } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                        jVar = new j(provider3);
                    }
                } catch (IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException unused3) {
                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                    jVar = new h(cls2.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider")), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"), provider3);
                }
            } catch (NoSuchAlgorithmException e5) {
                throw new RuntimeException(e5);
            }
        }
        d = jVar;
    }

    public j(Provider provider) {
        this.f3841a = provider;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, L2.d] */
    public static byte[] b(List list) {
        ?? obj = new Object();
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            k kVar = (k) list.get(i3);
            if (kVar != k.HTTP_1_0) {
                obj.o(kVar.f3846a.length());
                obj.q(kVar.f3846a);
            }
        }
        return obj.g(obj.f910b);
    }

    public String d(SSLSocket sSLSocket) {
        return null;
    }

    public int e() {
        return 3;
    }

    public void a(SSLSocket sSLSocket) {
    }

    public void c(SSLSocket sSLSocket, String str, List list) {
    }
}
