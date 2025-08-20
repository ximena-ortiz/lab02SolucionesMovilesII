package C;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public final class b implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f194a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicInteger f195b;

    public b(int i3) {
        this.f194a = i3;
        switch (i3) {
            case 1:
                this.f195b = new AtomicInteger(0);
                return;
            default:
                this.f195b = new AtomicInteger(1);
                return;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f194a) {
            case 0:
                return new Thread(runnable, "ModernAsyncTask #" + this.f195b.getAndIncrement());
            default:
                Thread thread = new Thread(runnable);
                thread.setName("arch_disk_io_" + this.f195b.getAndIncrement());
                return thread;
        }
    }
}
