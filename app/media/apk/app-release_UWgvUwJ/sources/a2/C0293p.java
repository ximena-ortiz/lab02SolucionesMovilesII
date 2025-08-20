package a2;

import Y1.AbstractC0200e;
import Y1.EnumC0220z;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import x0.AbstractC0832d;
/* renamed from: a2.p  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0293p {

    /* renamed from: c  reason: collision with root package name */
    public static final Logger f3237c = Logger.getLogger(AbstractC0200e.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final Object f3238a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final Y1.E f3239b;

    public C0293p(Y1.E e3, long j3, String str) {
        AbstractC0832d.h(str, "description");
        this.f3239b = e3;
        String concat = str.concat(" created");
        EnumC0220z enumC0220z = EnumC0220z.f2580a;
        AbstractC0832d.h(concat, "description");
        b(new Y1.A(concat, enumC0220z, j3, null));
    }

    public static void a(Y1.E e3, Level level, String str) {
        Logger logger = f3237c;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, "[" + e3 + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    public final void b(Y1.A a3) {
        Level level;
        int ordinal = a3.f2400b.ordinal();
        if (ordinal != 2) {
            if (ordinal != 3) {
                level = Level.FINEST;
            } else {
                level = Level.FINE;
            }
        } else {
            level = Level.FINER;
        }
        synchronized (this.f3238a) {
        }
        a(this.f3239b, level, a3.f2399a);
    }
}
