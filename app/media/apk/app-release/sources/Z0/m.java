package Z0;

import W0.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class m extends e {

    /* renamed from: b  reason: collision with root package name */
    public static final m f2660b = new e(Collections.emptyList());

    /* JADX WARN: Type inference failed for: r5v3, types: [Z0.e, Z0.m] */
    public static m l(String str) {
        if (!str.contains("//")) {
            String[] split = str.split("/");
            ArrayList arrayList = new ArrayList(split.length);
            for (String str2 : split) {
                if (!str2.isEmpty()) {
                    arrayList.add(str2);
                }
            }
            return new e(arrayList);
        }
        throw new IllegalArgumentException(z.l("Invalid path (", str, "). Paths must not contain // in them."));
    }

    @Override // Z0.e
    public final String c() {
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        while (true) {
            List list = this.f2642a;
            if (i3 < list.size()) {
                if (i3 > 0) {
                    sb.append("/");
                }
                sb.append((String) list.get(i3));
                i3++;
            } else {
                return sb.toString();
            }
        }
    }

    @Override // Z0.e
    public final e e(List list) {
        return new e(list);
    }
}
