package Y1;

import a2.C0265f1;
import a2.C0318x1;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
/* renamed from: Y1.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0204i implements InterfaceC0205j, a0, k0, X {

    /* renamed from: b  reason: collision with root package name */
    public static final C0204i f2486b = new C0204i(0);

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f2487c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2488a;

    public /* synthetic */ C0204i(int i3) {
        this.f2488a = i3;
    }

    @Override // Y1.X
    public String a(Object obj) {
        return (String) obj;
    }

    @Override // Y1.InterfaceC0205j
    public OutputStream b(C0265f1 c0265f1) {
        switch (this.f2488a) {
            case 0:
                return c0265f1;
            default:
                return new GZIPOutputStream(c0265f1);
        }
    }

    @Override // Y1.InterfaceC0205j
    public InputStream c(C0318x1 c0318x1) {
        switch (this.f2488a) {
            case 0:
                return c0318x1;
            default:
                return new GZIPInputStream(c0318x1);
        }
    }

    @Override // Y1.k0
    public int d(Object obj) {
        switch (this.f2488a) {
            case 6:
                return ((O) obj).b();
            case 7:
                return ((T) obj).c();
            default:
                return ((h0) obj).c();
        }
    }

    @Override // Y1.InterfaceC0205j
    public String e() {
        switch (this.f2488a) {
            case 0:
                return "identity";
            default:
                return "gzip";
        }
    }

    @Override // Y1.k0
    public boolean f(Object obj) {
        switch (this.f2488a) {
            case 6:
                return ((O) obj).c();
            case 7:
                return ((T) obj).b();
            default:
                return ((h0) obj).b();
        }
    }

    @Override // Y1.a0
    public Object h(byte[] bArr) {
        int i3;
        byte b3;
        switch (this.f2488a) {
            case 1:
                for (int i4 = 0; i4 < bArr.length; i4++) {
                    byte b4 = bArr[i4];
                    if (b4 < 32 || b4 >= 126 || (b4 == 37 && i4 + 2 < bArr.length)) {
                        ByteBuffer allocate = ByteBuffer.allocate(bArr.length);
                        int i5 = 0;
                        while (i5 < bArr.length) {
                            if (bArr[i5] == 37 && i5 + 2 < bArr.length) {
                                try {
                                    allocate.put((byte) Integer.parseInt(new String(bArr, i5 + 1, 2, E0.c.f486a), 16));
                                    i5 += 3;
                                } catch (NumberFormatException unused) {
                                }
                            }
                            allocate.put(bArr[i5]);
                            i5++;
                        }
                        return new String(allocate.array(), 0, allocate.position(), E0.c.f487b);
                    }
                }
                return new String(bArr, 0);
            default:
                char c3 = 0;
                if (bArr.length == 1 && bArr[0] == 48) {
                    return m0.f2523e;
                }
                int length = bArr.length;
                if (length != 1) {
                    if (length == 2 && (b3 = bArr[0]) >= 48 && b3 <= 57) {
                        i3 = (b3 - 48) * 10;
                        c3 = 1;
                    }
                    return m0.f2525g.g("Unknown code ".concat(new String(bArr, E0.c.f486a)));
                }
                i3 = 0;
                byte b5 = bArr[c3];
                if (b5 >= 48 && b5 <= 57) {
                    int i6 = (b5 - 48) + i3;
                    List list = m0.d;
                    if (i6 < list.size()) {
                        return (m0) list.get(i6);
                    }
                }
                return m0.f2525g.g("Unknown code ".concat(new String(bArr, E0.c.f486a)));
        }
    }

    public String toString() {
        switch (this.f2488a) {
            case 5:
                return "internal:health-check-consumer-listener";
            default:
                return super.toString();
        }
    }

    public C0204i(SSLSession sSLSession) {
        this.f2488a = 4;
        sSLSession.getCipherSuite();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            Certificate certificate = localCertificates[0];
        }
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            if (peerCertificates != null) {
                Certificate certificate2 = peerCertificates[0];
            }
        } catch (SSLPeerUnverifiedException e3) {
            Logger logger = B.d;
            Level level = Level.FINE;
            String peerHost = sSLSession.getPeerHost();
            logger.log(level, "Peer cert not available for peerHost=" + peerHost, (Throwable) e3);
        }
    }

    @Override // Y1.a0
    /* renamed from: a  reason: collision with other method in class */
    public byte[] mo0a(Object obj) {
        switch (this.f2488a) {
            case 1:
                byte[] bytes = ((String) obj).getBytes(E0.c.f487b);
                int i3 = 0;
                while (i3 < bytes.length) {
                    byte b3 = bytes[i3];
                    if (b3 < 32 || b3 >= 126 || b3 == 37) {
                        byte[] bArr = new byte[((bytes.length - i3) * 3) + i3];
                        if (i3 != 0) {
                            System.arraycopy(bytes, 0, bArr, 0, i3);
                        }
                        int i4 = i3;
                        while (i3 < bytes.length) {
                            byte b4 = bytes[i3];
                            if (b4 >= 32 && b4 < 126 && b4 != 37) {
                                bArr[i4] = b4;
                                i4++;
                            } else {
                                bArr[i4] = 37;
                                byte[] bArr2 = f2487c;
                                bArr[i4 + 1] = bArr2[(b4 >> 4) & 15];
                                bArr[i4 + 2] = bArr2[b4 & 15];
                                i4 += 3;
                            }
                            i3++;
                        }
                        return Arrays.copyOf(bArr, i4);
                    }
                    i3++;
                }
                return bytes;
            default:
                return ((m0) obj).f2535a.f2520b;
        }
    }

    @Override // Y1.X
    public Object g(String str) {
        return str;
    }
}
