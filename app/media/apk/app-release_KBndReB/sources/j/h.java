package j;

import W0.z;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
public abstract class h implements Future {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e  reason: collision with root package name */
    public static final Logger f5263e = Logger.getLogger(h.class.getName());

    /* renamed from: f  reason: collision with root package name */
    public static final AbstractC0644a f5264f;

    /* renamed from: i  reason: collision with root package name */
    public static final Object f5265i;

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f5266a;

    /* renamed from: b  reason: collision with root package name */
    public volatile d f5267b;

    /* renamed from: c  reason: collision with root package name */
    public volatile g f5268c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [n0.a] */
    /* JADX WARN: Type inference failed for: r4v6 */
    static {
        e eVar;
        try {
            th = null;
            eVar = new e(AtomicReferenceFieldUpdater.newUpdater(g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(g.class, g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, g.class, "c"), AtomicReferenceFieldUpdater.newUpdater(h.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            eVar = new Object();
        }
        f5264f = eVar;
        if (th != null) {
            f5263e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f5265i = new Object();
    }

    public static void c(h hVar) {
        g gVar;
        d dVar;
        do {
            gVar = hVar.f5268c;
        } while (!f5264f.h(hVar, gVar, g.f5260c));
        while (gVar != null) {
            Thread thread = gVar.f5261a;
            if (thread != null) {
                gVar.f5261a = null;
                LockSupport.unpark(thread);
            }
            gVar = gVar.f5262b;
        }
        hVar.b();
        do {
            dVar = hVar.f5267b;
        } while (!f5264f.f(hVar, dVar));
        d dVar2 = null;
        while (dVar != null) {
            d dVar3 = dVar.f5255a;
            dVar.f5255a = dVar2;
            dVar2 = dVar;
            dVar = dVar3;
        }
        while (dVar2 != null) {
            dVar2 = dVar2.f5255a;
            try {
                throw null;
                break;
            } catch (RuntimeException e3) {
                f5263e.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e3);
            }
        }
    }

    public static Object d(Object obj) {
        if (!(obj instanceof C0584a)) {
            if (!(obj instanceof c)) {
                if (obj == f5265i) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((c) obj).f5253a);
        }
        CancellationException cancellationException = ((C0584a) obj).f5252b;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public static Object e(h hVar) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = hVar.get();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        String valueOf;
        try {
            Object e3 = e(this);
            sb.append("SUCCESS, result=[");
            if (e3 == this) {
                valueOf = "this future";
            } else {
                valueOf = String.valueOf(e3);
            }
            sb.append(valueOf);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e4) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e4.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e5) {
            sb.append("FAILURE, cause=[");
            sb.append(e5.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        C0584a c0584a;
        Object obj = this.f5266a;
        if (obj != null) {
            return false;
        }
        if (d) {
            c0584a = new C0584a(z3, new CancellationException("Future.cancel() was called."));
        } else if (z3) {
            c0584a = C0584a.f5250c;
        } else {
            c0584a = C0584a.d;
        }
        if (!f5264f.g(this, obj, c0584a)) {
            return false;
        }
        c(this);
        return true;
    }

    public final void f(g gVar) {
        gVar.f5261a = null;
        while (true) {
            g gVar2 = this.f5268c;
            if (gVar2 == g.f5260c) {
                return;
            }
            g gVar3 = null;
            while (gVar2 != null) {
                g gVar4 = gVar2.f5262b;
                if (gVar2.f5261a != null) {
                    gVar3 = gVar2;
                } else if (gVar3 != null) {
                    gVar3.f5262b = gVar4;
                    if (gVar3.f5261a == null) {
                        break;
                    }
                } else if (!f5264f.h(this, gVar2, gVar4)) {
                    break;
                }
                gVar2 = gVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j3, TimeUnit timeUnit) {
        Locale locale;
        long nanos = timeUnit.toNanos(j3);
        if (!Thread.interrupted()) {
            Object obj = this.f5266a;
            if (obj != null) {
                return d(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                g gVar = this.f5268c;
                g gVar2 = g.f5260c;
                if (gVar != gVar2) {
                    g gVar3 = new g();
                    do {
                        AbstractC0644a abstractC0644a = f5264f;
                        abstractC0644a.F(gVar3, gVar);
                        if (abstractC0644a.h(this, gVar, gVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f5266a;
                                    if (obj2 != null) {
                                        return d(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    f(gVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            f(gVar3);
                        } else {
                            gVar = this.f5268c;
                        }
                    } while (gVar != gVar2);
                    return d(this.f5266a);
                }
                return d(this.f5266a);
            }
            while (nanos > 0) {
                Object obj3 = this.f5266a;
                if (obj3 != null) {
                    return d(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String hVar = toString();
            String lowerCase = timeUnit.toString().toLowerCase(Locale.ROOT);
            String str = "Waited " + j3 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String f3 = z.f(str, " (plus ");
                long j4 = -nanos;
                long convert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
                long nanos2 = j4 - timeUnit.toNanos(convert);
                int i3 = (convert > 0L ? 1 : (convert == 0L ? 0 : -1));
                boolean z3 = i3 == 0 || nanos2 > 1000;
                if (i3 > 0) {
                    String str2 = f3 + convert + " " + lowerCase;
                    if (z3) {
                        str2 = z.f(str2, ",");
                    }
                    f3 = z.f(str2, " ");
                }
                if (z3) {
                    f3 = f3 + nanos2 + " nanoseconds ";
                }
                str = z.f(f3, "delay)");
            }
            if (isDone()) {
                throw new TimeoutException(z.f(str, " but future completed as timeout expired"));
            }
            throw new TimeoutException(z.g(str, " for ", hVar));
        }
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f5266a instanceof C0584a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        if (this.f5266a != null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f5266a instanceof C0584a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e3) {
                str = "Exception thrown from implementation: " + e3.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f5266a;
            if (obj2 != null) {
                return d(obj2);
            }
            g gVar = this.f5268c;
            g gVar2 = g.f5260c;
            if (gVar != gVar2) {
                g gVar3 = new g();
                do {
                    AbstractC0644a abstractC0644a = f5264f;
                    abstractC0644a.F(gVar3, gVar);
                    if (abstractC0644a.h(this, gVar, gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f5266a;
                            } else {
                                f(gVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return d(obj);
                    }
                    gVar = this.f5268c;
                } while (gVar != gVar2);
                return d(this.f5266a);
            }
            return d(this.f5266a);
        }
        throw new InterruptedException();
    }
}
