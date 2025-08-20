package a2;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class U {

    /* renamed from: a  reason: collision with root package name */
    public static final U f2909a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ U[] f2910b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Enum, a2.U] */
    static {
        ?? r12 = new Enum("INSTANCE", 0);
        f2909a = r12;
        f2910b = new U[]{r12};
    }

    public static U valueOf(String str) {
        return (U) Enum.valueOf(U.class, str);
    }

    public static U[] values() {
        return (U[]) f2910b.clone();
    }
}
