package Y1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    public static final c0 f2454a;

    /* renamed from: b  reason: collision with root package name */
    public static final c0 f2455b;

    /* renamed from: c  reason: collision with root package name */
    public static final c0 f2456c;
    public static final /* synthetic */ c0[] d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Enum, Y1.c0] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, Y1.c0] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Enum, Y1.c0] */
    static {
        ?? r5 = new Enum("UNARY", 0);
        f2454a = r5;
        Enum r6 = new Enum("CLIENT_STREAMING", 1);
        ?? r7 = new Enum("SERVER_STREAMING", 2);
        f2455b = r7;
        ?? r8 = new Enum("BIDI_STREAMING", 3);
        f2456c = r8;
        d = new c0[]{r5, r6, r7, r8, new Enum("UNKNOWN", 4)};
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) d.clone();
    }
}
