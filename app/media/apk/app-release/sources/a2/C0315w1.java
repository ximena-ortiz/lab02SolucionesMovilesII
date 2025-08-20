package a2;

import Y1.C0219y;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import x0.AbstractC0832d;
/* renamed from: a2.w1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0315w1 {
    public static final Logger d = Logger.getLogger(C0315w1.class.getName());

    /* renamed from: e  reason: collision with root package name */
    public static final h2 f3328e = new h2(15);

    /* renamed from: f  reason: collision with root package name */
    public static final h2 f3329f = new h2(16);

    /* renamed from: a  reason: collision with root package name */
    public final h2 f3330a;

    /* renamed from: b  reason: collision with root package name */
    public final h2 f3331b;

    /* renamed from: c  reason: collision with root package name */
    public final InetSocketAddress f3332c;

    public C0315w1() {
        int i3;
        String str = System.getenv("GRPC_PROXY_EXP");
        h2 h2Var = f3329f;
        h2Var.getClass();
        this.f3330a = h2Var;
        h2 h2Var2 = f3328e;
        h2Var2.getClass();
        this.f3331b = h2Var2;
        if (str != null) {
            String[] split = str.split(":", 2);
            if (split.length > 1) {
                i3 = Integer.parseInt(split[1]);
            } else {
                i3 = 80;
            }
            d.warning("Detected GRPC_PROXY_EXP and will honor it, but this feature will be removed in a future release. Use the JVM flags \"-Dhttps.proxyHost=HOST -Dhttps.proxyPort=PORT\" to set the https proxy for this JVM.");
            this.f3332c = new InetSocketAddress(split[0], i3);
            return;
        }
        this.f3332c = null;
    }

    public final C0219y a(InetSocketAddress inetSocketAddress) {
        URL url;
        C0219y c0219y;
        String str = null;
        if (!(inetSocketAddress instanceof InetSocketAddress)) {
            return null;
        }
        InetSocketAddress inetSocketAddress2 = this.f3332c;
        if (inetSocketAddress2 != null) {
            int i3 = C0219y.f2576e;
            AbstractC0832d.h(inetSocketAddress, "targetAddress");
            return new C0219y(inetSocketAddress2, inetSocketAddress, null, null);
        }
        Logger logger = d;
        try {
            try {
                URI uri = new URI("https", null, AbstractC0270h0.d(inetSocketAddress), inetSocketAddress.getPort(), null, null, null);
                this.f3330a.getClass();
                ProxySelector proxySelector = ProxySelector.getDefault();
                if (proxySelector == null) {
                    logger.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
                    return null;
                }
                List<Proxy> select = proxySelector.select(uri);
                if (select.size() > 1) {
                    logger.warning("More than 1 proxy detected, gRPC will select the first one");
                }
                Proxy proxy = select.get(0);
                if (proxy.type() == Proxy.Type.DIRECT) {
                    return null;
                }
                InetSocketAddress inetSocketAddress3 = (InetSocketAddress) proxy.address();
                String d3 = AbstractC0270h0.d(inetSocketAddress3);
                InetAddress address = inetSocketAddress3.getAddress();
                int port = inetSocketAddress3.getPort();
                this.f3331b.getClass();
                try {
                    url = new URL("https", d3, port, "");
                } catch (MalformedURLException unused) {
                    logger.log(Level.WARNING, "failed to create URL for Authenticator: {0} {1}", new Object[]{"https", d3});
                    url = null;
                }
                PasswordAuthentication requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(d3, address, port, "https", "", null, url, Authenticator.RequestorType.PROXY);
                if (inetSocketAddress3.isUnresolved()) {
                    inetSocketAddress3 = new InetSocketAddress(InetAddress.getByName(inetSocketAddress3.getHostName()), inetSocketAddress3.getPort());
                }
                int i4 = C0219y.f2576e;
                if (requestPasswordAuthentication == null) {
                    c0219y = new C0219y(inetSocketAddress3, inetSocketAddress, null, null);
                } else {
                    String userName = requestPasswordAuthentication.getUserName();
                    if (requestPasswordAuthentication.getPassword() != null) {
                        str = new String(requestPasswordAuthentication.getPassword());
                    }
                    c0219y = new C0219y(inetSocketAddress3, inetSocketAddress, userName, str);
                }
                return c0219y;
            } catch (URISyntaxException e3) {
                logger.log(Level.WARNING, "Failed to construct URI for proxy lookup, proceeding without proxy", (Throwable) e3);
                return null;
            }
        } catch (Throwable th) {
            logger.log(Level.WARNING, "Failed to get host for proxy lookup, proceeding without proxy", th);
            return null;
        }
    }
}
