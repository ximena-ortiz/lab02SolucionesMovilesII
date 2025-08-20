package Y1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: a  reason: collision with root package name */
    public static final j0 f2493a;

    /* renamed from: b  reason: collision with root package name */
    public static final j0 f2494b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ j0[] f2495c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [Y1.j0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v1, types: [Y1.j0, java.lang.Enum] */
    static {
        ?? r3 = new Enum("NONE", 0);
        f2493a = r3;
        Enum r4 = new Enum("INTEGRITY", 1);
        ?? r5 = new Enum("PRIVACY_AND_INTEGRITY", 2);
        f2494b = r5;
        f2495c = new j0[]{r3, r4, r5};
    }

    public static j0 valueOf(String str) {
        return (j0) Enum.valueOf(j0.class, str);
    }

    public static j0[] values() {
        return (j0[]) f2495c.clone();
    }
}
