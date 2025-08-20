package M1;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public final class t implements l {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f1061a = Charset.forName("UTF8");

    /* renamed from: b  reason: collision with root package name */
    public static final t f1062b = new Object();

    public static String a(ByteBuffer byteBuffer) {
        byte[] bArr;
        int i3;
        if (byteBuffer == null) {
            return null;
        }
        int remaining = byteBuffer.remaining();
        if (byteBuffer.hasArray()) {
            bArr = byteBuffer.array();
            i3 = byteBuffer.arrayOffset();
        } else {
            bArr = new byte[remaining];
            byteBuffer.get(bArr);
            i3 = 0;
        }
        return new String(bArr, i3, remaining, f1061a);
    }

    public static ByteBuffer d(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(f1061a);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bytes.length);
        allocateDirect.put(bytes);
        return allocateDirect;
    }

    @Override // M1.l
    public final /* bridge */ /* synthetic */ Object b(ByteBuffer byteBuffer) {
        return a(byteBuffer);
    }

    @Override // M1.l
    public final /* bridge */ /* synthetic */ ByteBuffer c(Object obj) {
        return d((String) obj);
    }
}
