package P0;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* renamed from: e  reason: collision with root package name */
    public static final ThreadFactory f1254e = Executors.defaultThreadFactory();

    /* renamed from: a  reason: collision with root package name */
    public final AtomicLong f1255a = new AtomicLong();

    /* renamed from: b  reason: collision with root package name */
    public final String f1256b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1257c;
    public final StrictMode.ThreadPolicy d;

    public a(String str, int i3, StrictMode.ThreadPolicy threadPolicy) {
        this.f1256b = str;
        this.f1257c = i3;
        this.d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = f1254e.newThread(new E.g(3, this, runnable));
        Locale locale = Locale.ROOT;
        long andIncrement = this.f1255a.getAndIncrement();
        newThread.setName(this.f1256b + " Thread #" + andIncrement);
        return newThread;
    }
}
