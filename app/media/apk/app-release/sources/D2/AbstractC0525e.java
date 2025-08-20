package d2;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import w0.AbstractC0822g;
/* renamed from: d2.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0525e {

    /* renamed from: a  reason: collision with root package name */
    public static final L2.f f4709a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0522b[] f4710b;

    /* renamed from: c  reason: collision with root package name */
    public static final Map f4711c;

    static {
        L2.f fVar = L2.f.d;
        f4709a = AbstractC0822g.d(":");
        C0522b c0522b = new C0522b(C0522b.f4694h, "");
        L2.f fVar2 = C0522b.f4691e;
        C0522b c0522b2 = new C0522b(fVar2, "GET");
        C0522b c0522b3 = new C0522b(fVar2, "POST");
        L2.f fVar3 = C0522b.f4692f;
        C0522b c0522b4 = new C0522b(fVar3, "/");
        C0522b c0522b5 = new C0522b(fVar3, "/index.html");
        L2.f fVar4 = C0522b.f4693g;
        C0522b c0522b6 = new C0522b(fVar4, "http");
        C0522b c0522b7 = new C0522b(fVar4, "https");
        L2.f fVar5 = C0522b.d;
        C0522b[] c0522bArr = {c0522b, c0522b2, c0522b3, c0522b4, c0522b5, c0522b6, c0522b7, new C0522b(fVar5, "200"), new C0522b(fVar5, "204"), new C0522b(fVar5, "206"), new C0522b(fVar5, "304"), new C0522b(fVar5, "400"), new C0522b(fVar5, "404"), new C0522b(fVar5, "500"), new C0522b("accept-charset", ""), new C0522b("accept-encoding", "gzip, deflate"), new C0522b("accept-language", ""), new C0522b("accept-ranges", ""), new C0522b("accept", ""), new C0522b("access-control-allow-origin", ""), new C0522b("age", ""), new C0522b("allow", ""), new C0522b("authorization", ""), new C0522b("cache-control", ""), new C0522b("content-disposition", ""), new C0522b("content-encoding", ""), new C0522b("content-language", ""), new C0522b("content-length", ""), new C0522b("content-location", ""), new C0522b("content-range", ""), new C0522b("content-type", ""), new C0522b("cookie", ""), new C0522b("date", ""), new C0522b("etag", ""), new C0522b("expect", ""), new C0522b("expires", ""), new C0522b("from", ""), new C0522b("host", ""), new C0522b("if-match", ""), new C0522b("if-modified-since", ""), new C0522b("if-none-match", ""), new C0522b("if-range", ""), new C0522b("if-unmodified-since", ""), new C0522b("last-modified", ""), new C0522b("link", ""), new C0522b("location", ""), new C0522b("max-forwards", ""), new C0522b("proxy-authenticate", ""), new C0522b("proxy-authorization", ""), new C0522b("range", ""), new C0522b("referer", ""), new C0522b("refresh", ""), new C0522b("retry-after", ""), new C0522b("server", ""), new C0522b("set-cookie", ""), new C0522b("strict-transport-security", ""), new C0522b("transfer-encoding", ""), new C0522b("user-agent", ""), new C0522b("vary", ""), new C0522b("via", ""), new C0522b("www-authenticate", "")};
        f4710b = c0522bArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i3 = 0; i3 < 61; i3++) {
            if (!linkedHashMap.containsKey(c0522bArr[i3].f4695a)) {
                linkedHashMap.put(c0522bArr[i3].f4695a, Integer.valueOf(i3));
            }
        }
        f4711c = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void a(L2.f fVar) {
        int b3 = fVar.b();
        for (int i3 = 0; i3 < b3; i3++) {
            byte e3 = fVar.e(i3);
            if (e3 >= 65 && e3 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(fVar.k()));
            }
        }
    }
}
