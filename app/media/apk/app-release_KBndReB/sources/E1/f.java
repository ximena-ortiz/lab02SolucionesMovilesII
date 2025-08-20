package E1;

import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class f implements M1.e {

    /* renamed from: a  reason: collision with root package name */
    public final FlutterJNI f517a;

    /* renamed from: b  reason: collision with root package name */
    public final int f518b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicBoolean f519c = new AtomicBoolean(false);

    public f(FlutterJNI flutterJNI, int i3) {
        this.f517a = flutterJNI;
        this.f518b = i3;
    }

    @Override // M1.e
    public final void a(ByteBuffer byteBuffer) {
        if (!this.f519c.getAndSet(true)) {
            int i3 = this.f518b;
            FlutterJNI flutterJNI = this.f517a;
            if (byteBuffer == null) {
                flutterJNI.invokePlatformMessageEmptyResponseCallback(i3);
                return;
            } else {
                flutterJNI.invokePlatformMessageResponseCallback(i3, byteBuffer, byteBuffer.position());
                return;
            }
        }
        throw new IllegalStateException("Reply already submitted");
    }
}
