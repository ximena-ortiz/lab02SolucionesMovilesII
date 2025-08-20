package k2;

import java.util.ArrayList;
import java.util.Collection;
/* loaded from: classes.dex */
public abstract class m extends l {
    public static void T(ArrayList arrayList, Iterable elements) {
        kotlin.jvm.internal.i.e(elements, "elements");
        if (elements instanceof Collection) {
            arrayList.addAll((Collection) elements);
            return;
        }
        for (Object obj : elements) {
            arrayList.add(obj);
        }
    }
}
