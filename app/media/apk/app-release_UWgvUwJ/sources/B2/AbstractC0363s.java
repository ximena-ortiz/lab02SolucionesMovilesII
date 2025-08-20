package b2;

import c2.C0410b;
import c2.C0412d;
import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import x0.AbstractC0832d;
/* renamed from: b2.s  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0363s {

    /* renamed from: a  reason: collision with root package name */
    public static final List f3590a = Collections.unmodifiableList(Arrays.asList(c2.k.HTTP_2));

    public static SSLSocket a(SSLSocketFactory sSLSocketFactory, Socket socket, String str, int i3, C0410b c0410b) {
        String[] strArr;
        c2.k kVar;
        String str2;
        AbstractC0832d.h(sSLSocketFactory, "sslSocketFactory");
        AbstractC0832d.h(socket, "socket");
        AbstractC0832d.h(c0410b, "spec");
        SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, str, i3, true);
        List list = null;
        String[] strArr2 = c0410b.f3813b;
        if (strArr2 != null) {
            strArr = (String[]) c2.m.a(strArr2, sSLSocket.getEnabledCipherSuites());
        } else {
            strArr = null;
        }
        String[] strArr3 = (String[]) c2.m.a(c0410b.f3814c, sSLSocket.getEnabledProtocols());
        F.e eVar = new F.e(c0410b);
        if (eVar.f553a) {
            if (strArr == null) {
                eVar.f555c = null;
            } else {
                eVar.f555c = (String[]) strArr.clone();
            }
            if (eVar.f553a) {
                if (strArr3 == null) {
                    eVar.d = null;
                } else {
                    eVar.d = (String[]) strArr3.clone();
                }
                C0410b c0410b2 = new C0410b(eVar);
                sSLSocket.setEnabledProtocols(c0410b2.f3814c);
                String[] strArr4 = c0410b2.f3813b;
                if (strArr4 != null) {
                    sSLSocket.setEnabledCipherSuites(strArr4);
                }
                C0360p c0360p = C0360p.f3587c;
                boolean z3 = c0410b.d;
                List list2 = f3590a;
                if (z3) {
                    list = list2;
                }
                String d = c0360p.d(sSLSocket, str, list);
                if (d.equals("http/1.0")) {
                    kVar = c2.k.HTTP_1_0;
                } else if (d.equals("http/1.1")) {
                    kVar = c2.k.HTTP_1_1;
                } else if (d.equals("h2")) {
                    kVar = c2.k.HTTP_2;
                } else if (d.equals("spdy/3.1")) {
                    kVar = c2.k.SPDY_3;
                } else {
                    throw new IOException("Unexpected protocol: ".concat(d));
                }
                AbstractC0832d.k(d, "Only " + list2 + " are supported, but negotiated protocol is %s", list2.contains(kVar));
                C0412d c0412d = C0412d.f3821a;
                if (str.startsWith("[") && str.endsWith("]")) {
                    str2 = str.substring(1, str.length() - 1);
                } else {
                    str2 = str;
                }
                if (c0412d.verify(str2, sSLSocket.getSession())) {
                    return sSLSocket;
                }
                throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(str));
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        throw new IllegalStateException("no cipher suites for cleartext connections");
    }
}
