package androidx.profileinstaller;

import E.g;
import E.j;
import G.b;
import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // G.b
    public final List a() {
        return Collections.emptyList();
    }

    @Override // G.b
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new Object();
        }
        j.a(new g(0, this, context.getApplicationContext()));
        return new Object();
    }
}
