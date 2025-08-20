package T0;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: T0.o  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0117o {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0117o f1672a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0117o f1673b;

    /* renamed from: c  reason: collision with root package name */
    public static final EnumC0117o f1674c;
    public static final EnumC0117o d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ EnumC0117o[] f1675e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Enum, T0.o] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Enum, T0.o] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, T0.o] */
    static {
        ?? r3 = new Enum("NONE", 0);
        f1672a = r3;
        ?? r4 = new Enum("ESTIMATE", 1);
        f1673b = r4;
        ?? r5 = new Enum("PREVIOUS", 2);
        f1674c = r5;
        f1675e = new EnumC0117o[]{r3, r4, r5};
        d = r3;
    }

    public static EnumC0117o valueOf(String str) {
        return (EnumC0117o) Enum.valueOf(EnumC0117o.class, str);
    }

    public static EnumC0117o[] values() {
        return (EnumC0117o[]) f1675e.clone();
    }
}
