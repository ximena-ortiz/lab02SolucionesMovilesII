package m2;

import a.AbstractC0221a;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: m2.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0635a {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0635a f5431a;

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ EnumC0635a[] f5432b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Enum, m2.a] */
    static {
        ?? r3 = new Enum("COROUTINE_SUSPENDED", 0);
        f5431a = r3;
        EnumC0635a[] enumC0635aArr = {r3, new Enum("UNDECIDED", 1), new Enum("RESUMED", 2)};
        f5432b = enumC0635aArr;
        AbstractC0221a.h(enumC0635aArr);
    }

    public static EnumC0635a valueOf(String str) {
        return (EnumC0635a) Enum.valueOf(EnumC0635a.class, str);
    }

    public static EnumC0635a[] values() {
        return (EnumC0635a[]) f5432b.clone();
    }
}
