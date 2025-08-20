package g2;

import D1.i;
import a.AbstractC0221a;
import java.util.logging.Logger;
/* renamed from: g2.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0571b {

    /* renamed from: a  reason: collision with root package name */
    public static final i f4806a;

    static {
        Logger.getLogger(AbstractC0571b.class.getName());
        if (!AbstractC0221a.o(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"))) {
            Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
        }
        f4806a = new i("internal-stub-type", 14);
    }
}
