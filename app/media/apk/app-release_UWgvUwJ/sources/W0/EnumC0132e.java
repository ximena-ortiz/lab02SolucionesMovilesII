package W0;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: W0.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0132e {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0132e f1847a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0132e f1848b;

    /* renamed from: c  reason: collision with root package name */
    public static final EnumC0132e f1849c;
    public static final EnumC0132e d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ EnumC0132e[] f1850e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Enum, W0.e] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, W0.e] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, W0.e] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, W0.e] */
    static {
        ?? r4 = new Enum("REMOVED", 0);
        f1847a = r4;
        ?? r5 = new Enum("ADDED", 1);
        f1848b = r5;
        ?? r6 = new Enum("MODIFIED", 2);
        f1849c = r6;
        ?? r7 = new Enum("METADATA", 3);
        d = r7;
        f1850e = new EnumC0132e[]{r4, r5, r6, r7};
    }

    public static EnumC0132e valueOf(String str) {
        return (EnumC0132e) Enum.valueOf(EnumC0132e.class, str);
    }

    public static EnumC0132e[] values() {
        return (EnumC0132e[]) f1850e.clone();
    }
}
