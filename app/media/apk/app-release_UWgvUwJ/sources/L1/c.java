package L1;

import y.V;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f830a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ c[] f831b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Enum, L1.c] */
    static {
        ?? r12 = new Enum("PLAIN_TEXT", 0);
        f830a = r12;
        f831b = new c[]{r12};
    }

    public static c a(String str) {
        c[] values;
        for (c cVar : values()) {
            cVar.getClass();
            if ("text/plain".equals(str)) {
                return cVar;
            }
        }
        throw new NoSuchFieldException(V.e("No such ClipboardContentFormat: ", str));
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f831b.clone();
    }
}
