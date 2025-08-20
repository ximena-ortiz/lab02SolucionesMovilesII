package com.google.protobuf;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum EF6 uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class B {

    /* renamed from: b  reason: collision with root package name */
    public static final B f4406b;

    /* renamed from: c  reason: collision with root package name */
    public static final B f4407c;
    public static final B[] d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ B[] f4408e;

    /* renamed from: a  reason: collision with root package name */
    public final int f4409a;
    /* JADX INFO: Fake field, exist only in values array */
    B EF6;

    static {
        T t2 = T.DOUBLE;
        B b3 = new B("DOUBLE", 0, 0, 1, t2);
        T t3 = T.FLOAT;
        B b4 = new B("FLOAT", 1, 1, 1, t3);
        T t4 = T.LONG;
        B b5 = new B("INT64", 2, 2, 1, t4);
        B b6 = new B("UINT64", 3, 3, 1, t4);
        T t5 = T.INT;
        B b7 = new B("INT32", 4, 4, 1, t5);
        B b8 = new B("FIXED64", 5, 5, 1, t4);
        B b9 = new B("FIXED32", 6, 6, 1, t5);
        T t6 = T.BOOLEAN;
        B b10 = new B("BOOL", 7, 7, 1, t6);
        T t7 = T.STRING;
        B b11 = new B("STRING", 8, 8, 1, t7);
        T t8 = T.MESSAGE;
        B b12 = new B("MESSAGE", 9, 9, 1, t8);
        T t9 = T.BYTE_STRING;
        B b13 = new B("BYTES", 10, 10, 1, t9);
        B b14 = new B("UINT32", 11, 11, 1, t5);
        T t10 = T.ENUM;
        B b15 = new B("ENUM", 12, 12, 1, t10);
        B b16 = new B("SFIXED32", 13, 13, 1, t5);
        B b17 = new B("SFIXED64", 14, 14, 1, t4);
        B b18 = new B("SINT32", 15, 15, 1, t5);
        B b19 = new B("SINT64", 16, 16, 1, t4);
        B b20 = new B("GROUP", 17, 17, 1, t8);
        B b21 = new B("DOUBLE_LIST", 18, 18, 2, t2);
        B b22 = new B("FLOAT_LIST", 19, 19, 2, t3);
        B b23 = new B("INT64_LIST", 20, 20, 2, t4);
        B b24 = new B("UINT64_LIST", 21, 21, 2, t4);
        B b25 = new B("INT32_LIST", 22, 22, 2, t5);
        B b26 = new B("FIXED64_LIST", 23, 23, 2, t4);
        B b27 = new B("FIXED32_LIST", 24, 24, 2, t5);
        B b28 = new B("BOOL_LIST", 25, 25, 2, t6);
        B b29 = new B("STRING_LIST", 26, 26, 2, t7);
        B b30 = new B("MESSAGE_LIST", 27, 27, 2, t8);
        B b31 = new B("BYTES_LIST", 28, 28, 2, t9);
        B b32 = new B("UINT32_LIST", 29, 29, 2, t5);
        B b33 = new B("ENUM_LIST", 30, 30, 2, t10);
        B b34 = new B("SFIXED32_LIST", 31, 31, 2, t5);
        B b35 = new B("SFIXED64_LIST", 32, 32, 2, t4);
        B b36 = new B("SINT32_LIST", 33, 33, 2, t5);
        B b37 = new B("SINT64_LIST", 34, 34, 2, t4);
        B b38 = new B("DOUBLE_LIST_PACKED", 35, 35, 3, t2);
        f4406b = b38;
        B b39 = new B("FLOAT_LIST_PACKED", 36, 36, 3, t3);
        B b40 = new B("INT64_LIST_PACKED", 37, 37, 3, t4);
        B b41 = new B("UINT64_LIST_PACKED", 38, 38, 3, t4);
        B b42 = new B("INT32_LIST_PACKED", 39, 39, 3, t5);
        B b43 = new B("FIXED64_LIST_PACKED", 40, 40, 3, t4);
        B b44 = new B("FIXED32_LIST_PACKED", 41, 41, 3, t5);
        B b45 = new B("BOOL_LIST_PACKED", 42, 42, 3, t6);
        B b46 = new B("UINT32_LIST_PACKED", 43, 43, 3, t5);
        B b47 = new B("ENUM_LIST_PACKED", 44, 44, 3, t10);
        B b48 = new B("SFIXED32_LIST_PACKED", 45, 45, 3, t5);
        B b49 = new B("SFIXED64_LIST_PACKED", 46, 46, 3, t4);
        B b50 = new B("SINT32_LIST_PACKED", 47, 47, 3, t5);
        B b51 = new B("SINT64_LIST_PACKED", 48, 48, 3, t4);
        f4407c = b51;
        f4408e = new B[]{b3, b4, b5, b6, b7, b8, b9, b10, b11, b12, b13, b14, b15, b16, b17, b18, b19, b20, b21, b22, b23, b24, b25, b26, b27, b28, b29, b30, b31, b32, b33, b34, b35, b36, b37, b38, b39, b40, b41, b42, b43, b44, b45, b46, b47, b48, b49, b50, b51, new B("GROUP_LIST", 49, 49, 2, t8), new B("MAP", 50, 50, 4, T.VOID)};
        B[] values = values();
        d = new B[values.length];
        for (B b52 : values) {
            d[b52.f4409a] = b52;
        }
    }

    public B(String str, int i3, int i4, int i5, T t2) {
        this.f4409a = i4;
        int g3 = y.V.g(i5);
        if (g3 != 1) {
            if (g3 == 3) {
                t2.getClass();
            }
        } else {
            t2.getClass();
        }
        if (i5 == 1) {
            t2.ordinal();
        }
    }

    public static B valueOf(String str) {
        return (B) Enum.valueOf(B.class, str);
    }

    public static B[] values() {
        return (B[]) f4408e.clone();
    }

    public final int a() {
        return this.f4409a;
    }
}
