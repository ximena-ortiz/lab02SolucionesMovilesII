package Y1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: a  reason: collision with root package name */
    public static final u0 f2573a;

    /* renamed from: b  reason: collision with root package name */
    public static final u0 f2574b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ u0[] f2575c;
    /* JADX INFO: Fake field, exist only in values array */
    u0 EF3;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Enum, Y1.u0] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, Y1.u0] */
    static {
        Enum r3 = new Enum("FAKE", 0);
        ?? r4 = new Enum("MTLS", 1);
        f2573a = r4;
        ?? r5 = new Enum("CUSTOM_MANAGERS", 2);
        f2574b = r5;
        f2575c = new u0[]{r3, r4, r5};
    }

    public static u0 valueOf(String str) {
        return (u0) Enum.valueOf(u0.class, str);
    }

    public static u0[] values() {
        return (u0[]) f2575c.clone();
    }
}
