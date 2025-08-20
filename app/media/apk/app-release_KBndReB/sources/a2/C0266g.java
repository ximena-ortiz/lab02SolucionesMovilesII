package a2;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
import x0.AbstractC0832d;
/* renamed from: a2.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0266g {

    /* renamed from: c  reason: collision with root package name */
    public static final Logger f3134c = Logger.getLogger(C0266g.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final String f3135a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicLong f3136b;

    public C0266g(long j3) {
        boolean z3;
        AtomicLong atomicLong = new AtomicLong();
        this.f3136b = atomicLong;
        if (j3 > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.d("value must be positive", z3);
        this.f3135a = "keepalive time nanos";
        atomicLong.set(j3);
    }
}
