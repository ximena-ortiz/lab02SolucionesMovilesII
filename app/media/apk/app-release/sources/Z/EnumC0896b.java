package z;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: z.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0896b {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0896b f6298a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0896b f6299b;

    /* renamed from: c  reason: collision with root package name */
    public static final EnumC0896b f6300c;
    public static final /* synthetic */ EnumC0896b[] d;
    /* JADX INFO: Fake field, exist only in values array */
    EnumC0896b EF9;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Enum, z.b] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Enum, z.b] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, z.b] */
    static {
        Enum r9 = new Enum("PENALTY_LOG", 0);
        Enum r10 = new Enum("PENALTY_DEATH", 1);
        ?? r11 = new Enum("DETECT_FRAGMENT_REUSE", 2);
        f6298a = r11;
        ?? r12 = new Enum("DETECT_FRAGMENT_TAG_USAGE", 3);
        f6299b = r12;
        Enum r13 = new Enum("DETECT_WRONG_NESTED_HIERARCHY", 4);
        Enum r14 = new Enum("DETECT_RETAIN_INSTANCE_USAGE", 5);
        Enum r15 = new Enum("DETECT_SET_USER_VISIBLE_HINT", 6);
        Enum r3 = new Enum("DETECT_TARGET_FRAGMENT_USAGE", 7);
        ?? r22 = new Enum("DETECT_WRONG_FRAGMENT_CONTAINER", 8);
        f6300c = r22;
        d = new EnumC0896b[]{r9, r10, r11, r12, r13, r14, r15, r3, r22};
    }

    public static EnumC0896b valueOf(String str) {
        return (EnumC0896b) Enum.valueOf(EnumC0896b.class, str);
    }

    public static EnumC0896b[] values() {
        return (EnumC0896b[]) d.clone();
    }
}
