package n1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class J0 {

    /* renamed from: a  reason: collision with root package name */
    public static final J0 f5478a;

    /* renamed from: b  reason: collision with root package name */
    public static final J0 f5479b;

    /* renamed from: c  reason: collision with root package name */
    public static final J0 f5480c;
    public static final J0 d;

    /* renamed from: e  reason: collision with root package name */
    public static final J0 f5481e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ J0[] f5482f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Enum, n1.J0] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, n1.J0] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, n1.J0] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Enum, n1.J0] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, n1.J0] */
    static {
        ?? r5 = new Enum("UPDATE", 0);
        f5478a = r5;
        ?? r6 = new Enum("DELETE", 1);
        f5479b = r6;
        ?? r7 = new Enum("VERIFY", 2);
        f5480c = r7;
        ?? r8 = new Enum("TRANSFORM", 3);
        d = r8;
        ?? r9 = new Enum("OPERATION_NOT_SET", 4);
        f5481e = r9;
        f5482f = new J0[]{r5, r6, r7, r8, r9};
    }

    public static J0 valueOf(String str) {
        return (J0) Enum.valueOf(J0.class, str);
    }

    public static J0[] values() {
        return (J0[]) f5482f.clone();
    }
}
