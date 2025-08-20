package b1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final f f3450a;

    /* renamed from: b  reason: collision with root package name */
    public static final f f3451b;

    /* renamed from: c  reason: collision with root package name */
    public static final f f3452c;
    public static final /* synthetic */ f[] d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Enum, b1.f] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Enum, b1.f] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, b1.f] */
    static {
        ?? r3 = new Enum("QUERY", 0);
        f3450a = r3;
        ?? r4 = new Enum("DOCUMENTS", 1);
        f3451b = r4;
        ?? r5 = new Enum("TARGETTYPE_NOT_SET", 2);
        f3452c = r5;
        d = new f[]{r3, r4, r5};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) d.clone();
    }
}
