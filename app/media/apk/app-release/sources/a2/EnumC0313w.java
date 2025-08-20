package a2;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: a2.w  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0313w {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0313w f3302a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0313w f3303b;

    /* renamed from: c  reason: collision with root package name */
    public static final EnumC0313w f3304c;
    public static final EnumC0313w d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ EnumC0313w[] f3305e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Enum, a2.w] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, a2.w] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, a2.w] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, a2.w] */
    static {
        ?? r4 = new Enum("PROCESSED", 0);
        f3302a = r4;
        ?? r5 = new Enum("REFUSED", 1);
        f3303b = r5;
        ?? r6 = new Enum("DROPPED", 2);
        f3304c = r6;
        ?? r7 = new Enum("MISCARRIED", 3);
        d = r7;
        f3305e = new EnumC0313w[]{r4, r5, r6, r7};
    }

    public static EnumC0313w valueOf(String str) {
        return (EnumC0313w) Enum.valueOf(EnumC0313w.class, str);
    }

    public static EnumC0313w[] values() {
        return (EnumC0313w[]) f3305e.clone();
    }
}
