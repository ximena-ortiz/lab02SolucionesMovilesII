package Y1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Y1.z  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0220z {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0220z f2580a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0220z f2581b;

    /* renamed from: c  reason: collision with root package name */
    public static final EnumC0220z f2582c;
    public static final /* synthetic */ EnumC0220z[] d;
    /* JADX INFO: Fake field, exist only in values array */
    EnumC0220z EF4;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, Y1.z] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, Y1.z] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, Y1.z] */
    static {
        Enum r4 = new Enum("CT_UNKNOWN", 0);
        ?? r5 = new Enum("CT_INFO", 1);
        f2580a = r5;
        ?? r6 = new Enum("CT_WARNING", 2);
        f2581b = r6;
        ?? r7 = new Enum("CT_ERROR", 3);
        f2582c = r7;
        d = new EnumC0220z[]{r4, r5, r6, r7};
    }

    public static EnumC0220z valueOf(String str) {
        return (EnumC0220z) Enum.valueOf(EnumC0220z.class, str);
    }

    public static EnumC0220z[] values() {
        return (EnumC0220z[]) d.clone();
    }
}
