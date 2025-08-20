package Y1;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
/* renamed from: Y1.n  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0209n {

    /* renamed from: a  reason: collision with root package name */
    public static final AbstractC0210o f2538a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3, types: [Y1.o] */
    static {
        AbstractC0210o abstractC0210o;
        AtomicReference atomicReference = new AtomicReference();
        try {
            abstractC0210o = (AbstractC0210o) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(AbstractC0210o.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e3) {
            atomicReference.set(e3);
            abstractC0210o = new Object();
        } catch (Exception e4) {
            throw new RuntimeException("Storage override failed to initialize", e4);
        }
        f2538a = abstractC0210o;
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            C0211p.f2543a.log(Level.FINE, "Storage override doesn't exist. Using default", th);
        }
    }
}
