package com.google.protobuf;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum EF12 uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public class Y0 {

    /* renamed from: c  reason: collision with root package name */
    public static final U0 f4469c;
    public static final V0 d;

    /* renamed from: e  reason: collision with root package name */
    public static final W0 f4470e;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ Y0[] f4471f;

    /* renamed from: a  reason: collision with root package name */
    public final Z0 f4472a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4473b;
    /* JADX INFO: Fake field, exist only in values array */
    Y0 EF10;
    /* JADX INFO: Fake field, exist only in values array */
    Y0 EF11;
    /* JADX INFO: Fake field, exist only in values array */
    Y0 EF12;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.protobuf.Y0, com.google.protobuf.U0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.protobuf.Y0, com.google.protobuf.W0] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.google.protobuf.Y0, com.google.protobuf.V0] */
    static {
        Y0 y02 = new Y0("DOUBLE", 0, Z0.DOUBLE, 1);
        Y0 y03 = new Y0("FLOAT", 1, Z0.FLOAT, 5);
        Z0 z02 = Z0.LONG;
        Y0 y04 = new Y0("INT64", 2, z02, 0);
        Y0 y05 = new Y0("UINT64", 3, z02, 0);
        Z0 z03 = Z0.INT;
        Y0 y06 = new Y0("INT32", 4, z03, 0);
        Y0 y07 = new Y0("FIXED64", 5, z02, 1);
        Y0 y08 = new Y0("FIXED32", 6, z03, 5);
        Y0 y09 = new Y0("BOOL", 7, Z0.BOOLEAN, 0);
        ?? y010 = new Y0("STRING", 8, Z0.STRING, 2);
        f4469c = y010;
        Z0 z04 = Z0.MESSAGE;
        ?? y011 = new Y0("GROUP", 9, z04, 3);
        d = y011;
        ?? y012 = new Y0("MESSAGE", 10, z04, 2);
        f4470e = y012;
        f4471f = new Y0[]{y02, y03, y04, y05, y06, y07, y08, y09, y010, y011, y012, new Y0("BYTES", 11, Z0.BYTE_STRING, 2), new Y0("UINT32", 12, z03, 0), new Y0("ENUM", 13, Z0.ENUM, 0), new Y0("SFIXED32", 14, z03, 5), new Y0("SFIXED64", 15, z02, 1), new Y0("SINT32", 16, z03, 0), new Y0("SINT64", 17, z02, 0)};
    }

    public Y0(String str, int i3, Z0 z02, int i4) {
        this.f4472a = z02;
        this.f4473b = i4;
    }

    public static Y0 valueOf(String str) {
        return (Y0) Enum.valueOf(Y0.class, str);
    }

    public static Y0[] values() {
        return (Y0[]) f4471f.clone();
    }
}
