package W;

import android.os.Bundle;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.F;
import java.util.Arrays;
import java.util.Set;
/* loaded from: classes.dex */
public final class d implements e {

    /* renamed from: b  reason: collision with root package name */
    public static final d f1764b = new d(new Bundle());

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f1765a;

    public /* synthetic */ d(Bundle bundle) {
        this.f1765a = bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        Bundle bundle = ((d) obj).f1765a;
        Bundle bundle2 = this.f1765a;
        if (bundle2 != null && bundle != null) {
            if (bundle2.size() == bundle.size()) {
                Set<String> keySet = bundle2.keySet();
                if (keySet.containsAll(bundle.keySet())) {
                    for (String str : keySet) {
                        if (!F.k(bundle2.get(str), bundle.get(str))) {
                        }
                    }
                    return true;
                }
            }
        } else if (bundle2 == bundle) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1765a});
    }
}
