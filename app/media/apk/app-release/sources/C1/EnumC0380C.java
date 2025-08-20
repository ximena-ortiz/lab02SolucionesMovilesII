package c1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: c1.C  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0380C {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0380C f3686a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0380C f3687b;

    /* renamed from: c  reason: collision with root package name */
    public static final EnumC0380C f3688c;
    public static final EnumC0380C d;

    /* renamed from: e  reason: collision with root package name */
    public static final EnumC0380C f3689e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ EnumC0380C[] f3690f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Enum, c1.C] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, c1.C] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, c1.C] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Enum, c1.C] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, c1.C] */
    static {
        ?? r5 = new Enum("NoChange", 0);
        f3686a = r5;
        ?? r6 = new Enum("Added", 1);
        f3687b = r6;
        ?? r7 = new Enum("Removed", 2);
        f3688c = r7;
        ?? r8 = new Enum("Current", 3);
        d = r8;
        ?? r9 = new Enum("Reset", 4);
        f3689e = r9;
        f3690f = new EnumC0380C[]{r5, r6, r7, r8, r9};
    }

    public static EnumC0380C valueOf(String str) {
        return (EnumC0380C) Enum.valueOf(EnumC0380C.class, str);
    }

    public static EnumC0380C[] values() {
        return (EnumC0380C[]) f3690f.clone();
    }
}
