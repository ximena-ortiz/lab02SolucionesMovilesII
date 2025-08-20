package Y0;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class A {

    /* renamed from: a  reason: collision with root package name */
    public static final A f2256a;

    /* renamed from: b  reason: collision with root package name */
    public static final A f2257b;

    /* renamed from: c  reason: collision with root package name */
    public static final A f2258c;
    public static final A d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ A[] f2259e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [Y0.A, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v1, types: [Y0.A, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v1, types: [Y0.A, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r7v1, types: [Y0.A, java.lang.Enum] */
    static {
        ?? r4 = new Enum("LISTEN", 0);
        f2256a = r4;
        ?? r5 = new Enum("EXISTENCE_FILTER_MISMATCH", 1);
        f2257b = r5;
        ?? r6 = new Enum("EXISTENCE_FILTER_MISMATCH_BLOOM", 2);
        f2258c = r6;
        ?? r7 = new Enum("LIMBO_RESOLUTION", 3);
        d = r7;
        f2259e = new A[]{r4, r5, r6, r7};
    }

    public static A valueOf(String str) {
        return (A) Enum.valueOf(A.class, str);
    }

    public static A[] values() {
        return (A[]) f2259e.clone();
    }
}
