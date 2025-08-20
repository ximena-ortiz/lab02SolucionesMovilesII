package J0;

import com.google.android.gms.common.internal.F;
/* loaded from: classes.dex */
public class j extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str) {
        super(str);
        F.f(str, "Detail message must not be empty");
    }
}
