package androidx.lifecycle;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0336l {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0336l f3398a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0336l f3399b;

    /* renamed from: c  reason: collision with root package name */
    public static final EnumC0336l f3400c;
    public static final EnumC0336l d;

    /* renamed from: e  reason: collision with root package name */
    public static final EnumC0336l f3401e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ EnumC0336l[] f3402f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, androidx.lifecycle.l] */
    static {
        ?? r5 = new Enum("DESTROYED", 0);
        f3398a = r5;
        ?? r6 = new Enum("INITIALIZED", 1);
        f3399b = r6;
        ?? r7 = new Enum("CREATED", 2);
        f3400c = r7;
        ?? r8 = new Enum("STARTED", 3);
        d = r8;
        ?? r9 = new Enum("RESUMED", 4);
        f3401e = r9;
        f3402f = new EnumC0336l[]{r5, r6, r7, r8, r9};
    }

    public static EnumC0336l valueOf(String str) {
        return (EnumC0336l) Enum.valueOf(EnumC0336l.class, str);
    }

    public static EnumC0336l[] values() {
        return (EnumC0336l[]) f3402f.clone();
    }
}
