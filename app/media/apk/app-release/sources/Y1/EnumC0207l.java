package Y1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Y1.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0207l {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0207l f2498a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0207l f2499b;

    /* renamed from: c  reason: collision with root package name */
    public static final EnumC0207l f2500c;
    public static final EnumC0207l d;

    /* renamed from: e  reason: collision with root package name */
    public static final EnumC0207l f2501e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ EnumC0207l[] f2502f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Enum, Y1.l] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, Y1.l] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, Y1.l] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Enum, Y1.l] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, Y1.l] */
    static {
        ?? r5 = new Enum("CONNECTING", 0);
        f2498a = r5;
        ?? r6 = new Enum("READY", 1);
        f2499b = r6;
        ?? r7 = new Enum("TRANSIENT_FAILURE", 2);
        f2500c = r7;
        ?? r8 = new Enum("IDLE", 3);
        d = r8;
        ?? r9 = new Enum("SHUTDOWN", 4);
        f2501e = r9;
        f2502f = new EnumC0207l[]{r5, r6, r7, r8, r9};
    }

    public static EnumC0207l valueOf(String str) {
        return (EnumC0207l) Enum.valueOf(EnumC0207l.class, str);
    }

    public static EnumC0207l[] values() {
        return (EnumC0207l[]) f2502f.clone();
    }
}
