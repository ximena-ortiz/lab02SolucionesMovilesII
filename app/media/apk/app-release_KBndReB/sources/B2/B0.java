package B2;
/* loaded from: classes.dex */
public abstract class B0 {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f78a = new ThreadLocal();

    public static X a() {
        ThreadLocal threadLocal = f78a;
        X x3 = (X) threadLocal.get();
        if (x3 == null) {
            C0016h c0016h = new C0016h(Thread.currentThread());
            threadLocal.set(c0016h);
            return c0016h;
        }
        return x3;
    }
}
