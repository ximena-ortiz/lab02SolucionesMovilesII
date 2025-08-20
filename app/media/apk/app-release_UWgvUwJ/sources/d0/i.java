package d0;

import android.content.Context;
import com.google.android.gms.common.api.internal.C0422i;
import com.google.android.gms.common.api.o;
import h0.C0573a;
import java.util.Iterator;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static final C0573a f4624a = new C0573a("GoogleSignInCommon", new String[0]);

    public static void a(Context context) {
        j.A(context).B();
        Set set = o.f4056a;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            C0422i.a();
        } else {
            ((o) it.next()).getClass();
            throw new UnsupportedOperationException();
        }
    }
}
