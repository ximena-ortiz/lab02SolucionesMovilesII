package g2;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: g2.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0570a {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0570a f4804a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ EnumC0570a[] f4805b;
    /* JADX INFO: Fake field, exist only in values array */
    EnumC0570a EF3;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [g2.a, java.lang.Enum] */
    static {
        Enum r3 = new Enum("BLOCKING", 0);
        Enum r4 = new Enum("FUTURE", 1);
        ?? r5 = new Enum("ASYNC", 2);
        f4804a = r5;
        f4805b = new EnumC0570a[]{r3, r4, r5};
    }

    public static EnumC0570a valueOf(String str) {
        return (EnumC0570a) Enum.valueOf(EnumC0570a.class, str);
    }

    public static EnumC0570a[] values() {
        return (EnumC0570a[]) f4805b.clone();
    }
}
