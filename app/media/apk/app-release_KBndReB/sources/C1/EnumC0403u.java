package c1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: c1.u  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0403u {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0403u f3775a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0403u f3776b;

    /* renamed from: c  reason: collision with root package name */
    public static final EnumC0403u f3777c;
    public static final EnumC0403u d;

    /* renamed from: e  reason: collision with root package name */
    public static final EnumC0403u f3778e;

    /* renamed from: f  reason: collision with root package name */
    public static final EnumC0403u f3779f;

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ EnumC0403u[] f3780i;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Enum, c1.u] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Enum, c1.u] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Enum, c1.u] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, c1.u] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Enum, c1.u] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, c1.u] */
    static {
        ?? r6 = new Enum("Initial", 0);
        f3775a = r6;
        ?? r7 = new Enum("Starting", 1);
        f3776b = r7;
        ?? r8 = new Enum("Open", 2);
        f3777c = r8;
        ?? r9 = new Enum("Healthy", 3);
        d = r9;
        ?? r10 = new Enum("Error", 4);
        f3778e = r10;
        ?? r11 = new Enum("Backoff", 5);
        f3779f = r11;
        f3780i = new EnumC0403u[]{r6, r7, r8, r9, r10, r11};
    }

    public static EnumC0403u valueOf(String str) {
        return (EnumC0403u) Enum.valueOf(EnumC0403u.class, str);
    }

    public static EnumC0403u[] values() {
        return (EnumC0403u[]) f3780i.clone();
    }
}
