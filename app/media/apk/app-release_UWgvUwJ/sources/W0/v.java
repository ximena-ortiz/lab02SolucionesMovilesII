package W0;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public static final v f1901a;

    /* renamed from: b  reason: collision with root package name */
    public static final v f1902b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ v[] f1903c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Enum, W0.v] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, W0.v] */
    static {
        ?? r22 = new Enum("ADDED", 0);
        f1901a = r22;
        ?? r3 = new Enum("REMOVED", 1);
        f1902b = r3;
        f1903c = new v[]{r22, r3};
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f1903c.clone();
    }
}
