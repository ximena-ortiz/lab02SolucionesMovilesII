package q;

import android.content.Context;
import android.os.UserManager;
/* renamed from: q.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0720i {
    public static boolean a(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }
}
