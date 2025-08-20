package L2;

import java.io.Closeable;
import java.io.Flushable;
/* loaded from: classes.dex */
public interface m extends Closeable, Flushable {
    void c(d dVar, long j3);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();
}
