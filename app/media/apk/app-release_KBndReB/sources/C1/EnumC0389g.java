package c1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: c1.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0389g {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0389g f3720a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0389g f3721b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ EnumC0389g[] f3722c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Enum, c1.g] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Enum, c1.g] */
    static {
        ?? r22 = new Enum("UNREACHABLE", 0);
        f3720a = r22;
        ?? r3 = new Enum("REACHABLE", 1);
        f3721b = r3;
        f3722c = new EnumC0389g[]{r22, r3};
    }

    public static EnumC0389g valueOf(String str) {
        return (EnumC0389g) Enum.valueOf(EnumC0389g.class, str);
    }

    public static EnumC0389g[] values() {
        return (EnumC0389g[]) f3722c.clone();
    }
}
