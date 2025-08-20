package c2;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import y.V;
/* renamed from: c2.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0410b {

    /* renamed from: e  reason: collision with root package name */
    public static final C0410b f3811e;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3812a;

    /* renamed from: b  reason: collision with root package name */
    public final String[] f3813b;

    /* renamed from: c  reason: collision with root package name */
    public final String[] f3814c;
    public final boolean d;

    static {
        EnumC0409a[] enumC0409aArr = {EnumC0409a.TLS_AES_128_GCM_SHA256, EnumC0409a.TLS_AES_256_GCM_SHA384, EnumC0409a.TLS_CHACHA20_POLY1305_SHA256, EnumC0409a.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, EnumC0409a.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, EnumC0409a.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, EnumC0409a.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, EnumC0409a.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, EnumC0409a.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, EnumC0409a.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, EnumC0409a.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, EnumC0409a.TLS_RSA_WITH_AES_128_GCM_SHA256, EnumC0409a.TLS_RSA_WITH_AES_256_GCM_SHA384, EnumC0409a.TLS_RSA_WITH_AES_128_CBC_SHA, EnumC0409a.TLS_RSA_WITH_AES_256_CBC_SHA, EnumC0409a.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        F.e eVar = new F.e(true);
        eVar.c(enumC0409aArr);
        l lVar = l.TLS_1_3;
        l lVar2 = l.TLS_1_2;
        eVar.h(lVar, lVar2);
        if (eVar.f553a) {
            eVar.f554b = true;
            C0410b c0410b = new C0410b(eVar);
            f3811e = c0410b;
            F.e eVar2 = new F.e(c0410b);
            eVar2.h(lVar, lVar2, l.TLS_1_1, l.TLS_1_0);
            if (eVar2.f553a) {
                eVar2.f554b = true;
                new C0410b(eVar2);
                new C0410b(new F.e(false));
                return;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    public C0410b(F.e eVar) {
        this.f3812a = eVar.f553a;
        this.f3813b = (String[]) eVar.f555c;
        this.f3814c = (String[]) eVar.d;
        this.d = eVar.f554b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0410b)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C0410b c0410b = (C0410b) obj;
        boolean z3 = c0410b.f3812a;
        boolean z4 = this.f3812a;
        if (z4 != z3) {
            return false;
        }
        if (z4 && (!Arrays.equals(this.f3813b, c0410b.f3813b) || !Arrays.equals(this.f3814c, c0410b.f3814c) || this.d != c0410b.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        if (this.f3812a) {
            return ((((527 + Arrays.hashCode(this.f3813b)) * 31) + Arrays.hashCode(this.f3814c)) * 31) + (!this.d ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        List unmodifiableList;
        EnumC0409a valueOf;
        String obj;
        l lVar;
        if (this.f3812a) {
            String[] strArr = this.f3813b;
            if (strArr == null) {
                unmodifiableList = null;
            } else {
                EnumC0409a[] enumC0409aArr = new EnumC0409a[strArr.length];
                for (int i3 = 0; i3 < strArr.length; i3++) {
                    String str = strArr[i3];
                    if (str.startsWith("SSL_")) {
                        valueOf = EnumC0409a.valueOf("TLS_" + str.substring(4));
                    } else {
                        valueOf = EnumC0409a.valueOf(str);
                    }
                    enumC0409aArr[i3] = valueOf;
                }
                String[] strArr2 = m.f3853a;
                unmodifiableList = Collections.unmodifiableList(Arrays.asList((Object[]) enumC0409aArr.clone()));
            }
            if (unmodifiableList == null) {
                obj = "[use default]";
            } else {
                obj = unmodifiableList.toString();
            }
            StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
            sb.append(obj);
            sb.append(", tlsVersions=");
            String[] strArr3 = this.f3814c;
            l[] lVarArr = new l[strArr3.length];
            for (int i4 = 0; i4 < strArr3.length; i4++) {
                String str2 = strArr3[i4];
                if ("TLSv1.3".equals(str2)) {
                    lVar = l.TLS_1_3;
                } else if ("TLSv1.2".equals(str2)) {
                    lVar = l.TLS_1_2;
                } else if ("TLSv1.1".equals(str2)) {
                    lVar = l.TLS_1_1;
                } else if ("TLSv1".equals(str2)) {
                    lVar = l.TLS_1_0;
                } else if ("SSLv3".equals(str2)) {
                    lVar = l.SSL_3_0;
                } else {
                    throw new IllegalArgumentException(V.e("Unexpected TLS version: ", str2));
                }
                lVarArr[i4] = lVar;
            }
            String[] strArr4 = m.f3853a;
            sb.append(Collections.unmodifiableList(Arrays.asList((Object[]) lVarArr.clone())));
            sb.append(", supportsTlsExtensions=");
            sb.append(this.d);
            sb.append(")");
            return sb.toString();
        }
        return "ConnectionSpec()";
    }
}
