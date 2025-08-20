package I0;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class b implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThreadFactory f705a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f706b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AtomicLong f707c;
    public final /* synthetic */ Boolean d;

    public b(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool) {
        this.f705a = threadFactory;
        this.f706b = str;
        this.f707c = atomicLong;
        this.d = bool;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f705a.newThread(runnable);
        Objects.requireNonNull(newThread);
        String str = this.f706b;
        if (str != null) {
            AtomicLong atomicLong = this.f707c;
            Objects.requireNonNull(atomicLong);
            newThread.setName(String.format(Locale.ROOT, str, Long.valueOf(atomicLong.getAndIncrement())));
        }
        Boolean bool = this.d;
        if (bool != null) {
            newThread.setDaemon(bool.booleanValue());
        }
        return newThread;
    }
}
