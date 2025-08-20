package k2;

import a.AbstractC0221a;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public static final v f5339a;

    /* renamed from: b  reason: collision with root package name */
    public static final v f5340b;

    /* renamed from: c  reason: collision with root package name */
    public static final v f5341c;
    public static final v d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ v[] f5342e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Enum, k2.v] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, k2.v] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, k2.v] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, k2.v] */
    static {
        ?? r4 = new Enum("Ready", 0);
        f5339a = r4;
        ?? r5 = new Enum("NotReady", 1);
        f5340b = r5;
        ?? r6 = new Enum("Done", 2);
        f5341c = r6;
        ?? r7 = new Enum("Failed", 3);
        d = r7;
        v[] vVarArr = {r4, r5, r6, r7};
        f5342e = vVarArr;
        AbstractC0221a.h(vVarArr);
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f5342e.clone();
    }
}
