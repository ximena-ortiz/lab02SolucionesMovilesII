package Z0;

import W0.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class j extends e {

    /* renamed from: b  reason: collision with root package name */
    public static final j f2651b = new e(Collections.singletonList("__name__"));

    /* renamed from: c  reason: collision with root package name */
    public static final j f2652c = new e(Collections.emptyList());

    /* JADX WARN: Type inference failed for: r8v2, types: [Z0.e, Z0.j] */
    public static j l(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        boolean z3 = false;
        while (i3 < str.length()) {
            char charAt = str.charAt(i3);
            if (charAt == '\\') {
                i3++;
                if (i3 != str.length()) {
                    sb.append(str.charAt(i3));
                } else {
                    throw new IllegalArgumentException("Trailing escape character is not allowed");
                }
            } else if (charAt == '.') {
                if (!z3) {
                    String sb2 = sb.toString();
                    if (!sb2.isEmpty()) {
                        StringBuilder sb3 = new StringBuilder();
                        arrayList.add(sb2);
                        sb = sb3;
                    } else {
                        throw new IllegalArgumentException(z.l("Invalid field path (", str, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
                    }
                } else {
                    sb.append(charAt);
                }
            } else if (charAt == '`') {
                z3 = !z3;
            } else {
                sb.append(charAt);
            }
            i3++;
        }
        String sb4 = sb.toString();
        if (!sb4.isEmpty()) {
            arrayList.add(sb4);
            return new e(arrayList);
        }
        throw new IllegalArgumentException(z.l("Invalid field path (", str, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
    }

    @Override // Z0.e
    public final String c() {
        char charAt;
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        while (true) {
            List list = this.f2642a;
            if (i3 < list.size()) {
                if (i3 > 0) {
                    sb.append(".");
                }
                String replace = ((String) list.get(i3)).replace("\\", "\\\\").replace("`", "\\`");
                if (!replace.isEmpty() && ((charAt = replace.charAt(0)) == '_' || ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')))) {
                    for (int i4 = 1; i4 < replace.length(); i4++) {
                        char charAt2 = replace.charAt(i4);
                        if (charAt2 == '_' || ((charAt2 >= 'a' && charAt2 <= 'z') || ((charAt2 >= 'A' && charAt2 <= 'Z') || (charAt2 >= '0' && charAt2 <= '9')))) {
                        }
                    }
                    sb.append(replace);
                    i3++;
                }
                replace = "`" + replace + '`';
                sb.append(replace);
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
