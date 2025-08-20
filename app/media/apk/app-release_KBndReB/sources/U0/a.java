package U0;

import J0.j;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class a extends AbstractC0822g {
    public final synchronized Task P() {
        return Tasks.forException(new j("AppCheck is not available"));
    }

    public final synchronized void Q() {
    }
}
