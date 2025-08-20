package n1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: n1.m0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0672m0 {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0672m0 f5508a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0672m0 f5509b;

    /* renamed from: c  reason: collision with root package name */
    public static final EnumC0672m0 f5510c;
    public static final EnumC0672m0 d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ EnumC0672m0[] f5511e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Enum, n1.m0] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, n1.m0] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, n1.m0] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, n1.m0] */
    static {
        ?? r4 = new Enum("COMPOSITE_FILTER", 0);
        f5508a = r4;
        ?? r5 = new Enum("FIELD_FILTER", 1);
        f5509b = r5;
        ?? r6 = new Enum("UNARY_FILTER", 2);
        f5510c = r6;
        ?? r7 = new Enum("FILTERTYPE_NOT_SET", 3);
        d = r7;
        f5511e = new EnumC0672m0[]{r4, r5, r6, r7};
    }

    public static EnumC0672m0 valueOf(String str) {
        return (EnumC0672m0) Enum.valueOf(EnumC0672m0.class, str);
    }

    public static EnumC0672m0[] values() {
        return (EnumC0672m0[]) f5511e.clone();
    }
}
