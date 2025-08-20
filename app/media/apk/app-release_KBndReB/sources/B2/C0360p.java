package b2;

import a2.AbstractC0270h0;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import x0.AbstractC0832d;
/* renamed from: b2.p  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0360p {

    /* renamed from: b  reason: collision with root package name */
    public static final Logger f3586b = Logger.getLogger(C0360p.class.getName());

    /* renamed from: c  reason: collision with root package name */
    public static final C0360p f3587c;

    /* renamed from: a  reason: collision with root package name */
    public final c2.j f3588a;

    static {
        C0360p c0360p;
        c2.j jVar = c2.j.d;
        ClassLoader classLoader = C0360p.class.getClassLoader();
        try {
            classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
        } catch (ClassNotFoundException e3) {
            Level level = Level.FINE;
            Logger logger = f3586b;
            logger.log(level, "Unable to find Conscrypt. Skipping", (Throwable) e3);
            try {
                classLoader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
            } catch (ClassNotFoundException e4) {
                logger.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", (Throwable) e4);
                c0360p = new C0360p(jVar);
            }
        }
        c0360p = new C0360p(jVar);
        f3587c = c0360p;
    }

    public C0360p(c2.j jVar) {
        AbstractC0832d.h(jVar, "platform");
        this.f3588a = jVar;
    }

    public static boolean c(String str) {
        boolean z3;
        if (str.contains("_")) {
            return false;
        }
        try {
            if (AbstractC0270h0.a(str).getAuthority().indexOf(64) == -1) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC0832d.c(str, "Userinfo must not be present on authority: '%s'", z3);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public void a(SSLSocket sSLSocket, String str, List list) {
        this.f3588a.c(sSLSocket, str, list);
    }

    public String b(SSLSocket sSLSocket) {
        return this.f3588a.d(sSLSocket);
    }

    public String d(SSLSocket sSLSocket, String str, List list) {
        c2.j jVar = this.f3588a;
        if (list != null) {
            a(sSLSocket, str, list);
        }
        try {
            sSLSocket.startHandshake();
            String b3 = b(sSLSocket);
            if (b3 != null) {
                return b3;
            }
            throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + list);
        } finally {
            jVar.a(sSLSocket);
        }
    }
}
