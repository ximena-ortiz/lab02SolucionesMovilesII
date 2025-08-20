package d2;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Logger;
import w0.AbstractC0822g;
/* renamed from: d2.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0530j {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f4727a = Logger.getLogger(AbstractC0527g.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final L2.f f4728b;

    static {
        L2.f fVar = L2.f.d;
        f4728b = AbstractC0822g.d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    }

    public static int a(L2.i iVar) {
        return (iVar.a() & 255) | ((iVar.a() & 255) << 16) | ((iVar.a() & 255) << 8);
    }

    public static int b(int i3, byte b3, short s2) {
        if ((b3 & 8) != 0) {
            i3--;
        }
        if (s2 <= i3) {
            return (short) (i3 - s2);
        }
        c("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s2), Integer.valueOf(i3));
        throw null;
    }

    public static void c(String str, Object... objArr) {
        throw new IOException(String.format(Locale.US, str, objArr));
    }
}
