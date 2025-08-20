package M1;

import java.io.ByteArrayOutputStream;
/* loaded from: classes.dex */
public final class q extends ByteArrayOutputStream {
    public byte[] a() {
        return ((ByteArrayOutputStream) this).buf;
    }

    public byte[] d() {
        byte[] buf = ((ByteArrayOutputStream) this).buf;
        kotlin.jvm.internal.i.d(buf, "buf");
        return buf;
    }
}
