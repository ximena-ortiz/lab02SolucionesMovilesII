package a2;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum EF0 uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: a2.g0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0267g0 {

    /* renamed from: c  reason: collision with root package name */
    public static final EnumC0267g0 f3137c;
    public static final EnumC0267g0[] d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ EnumC0267g0[] f3138e;

    /* renamed from: a  reason: collision with root package name */
    public final int f3139a;

    /* renamed from: b  reason: collision with root package name */
    public final Y1.m0 f3140b;
    /* JADX INFO: Fake field, exist only in values array */
    EnumC0267g0 EF0;

    static {
        EnumC0267g0[] values;
        Y1.m0 m0Var = Y1.m0.f2532n;
        EnumC0267g0 enumC0267g0 = new EnumC0267g0("NO_ERROR", 0, 0, m0Var);
        Y1.m0 m0Var2 = Y1.m0.f2531m;
        EnumC0267g0 enumC0267g02 = new EnumC0267g0("PROTOCOL_ERROR", 1, 1, m0Var2);
        EnumC0267g0 enumC0267g03 = new EnumC0267g0("INTERNAL_ERROR", 2, 2, m0Var2);
        f3137c = enumC0267g03;
        f3138e = new EnumC0267g0[]{enumC0267g0, enumC0267g02, enumC0267g03, new EnumC0267g0("FLOW_CONTROL_ERROR", 3, 3, m0Var2), new EnumC0267g0("SETTINGS_TIMEOUT", 4, 4, m0Var2), new EnumC0267g0("STREAM_CLOSED", 5, 5, m0Var2), new EnumC0267g0("FRAME_SIZE_ERROR", 6, 6, m0Var2), new EnumC0267g0("REFUSED_STREAM", 7, 7, m0Var), new EnumC0267g0("CANCEL", 8, 8, Y1.m0.f2524f), new EnumC0267g0("COMPRESSION_ERROR", 9, 9, m0Var2), new EnumC0267g0("CONNECT_ERROR", 10, 10, m0Var2), new EnumC0267g0("ENHANCE_YOUR_CALM", 11, 11, Y1.m0.f2529k.g("Bandwidth exhausted")), new EnumC0267g0("INADEQUATE_SECURITY", 12, 12, Y1.m0.f2527i.g("Permission denied as protocol is not secure enough to call")), new EnumC0267g0("HTTP_1_1_REQUIRED", 13, 13, Y1.m0.f2525g)};
        EnumC0267g0[] enumC0267g0Arr = new EnumC0267g0[values[values.length - 1].f3139a + 1];
        for (EnumC0267g0 enumC0267g04 : values()) {
            enumC0267g0Arr[enumC0267g04.f3139a] = enumC0267g04;
        }
        d = enumC0267g0Arr;
    }

    public EnumC0267g0(String str, int i3, int i4, Y1.m0 m0Var) {
        this.f3139a = i4;
        String str2 = "HTTP/2 error code: " + name();
        if (m0Var.f2536b != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(" (");
            str2 = W0.z.h(sb, m0Var.f2536b, ")");
        }
        this.f3140b = m0Var.g(str2);
    }

    public static EnumC0267g0 valueOf(String str) {
        return (EnumC0267g0) Enum.valueOf(EnumC0267g0.class, str);
    }

    public static EnumC0267g0[] values() {
        return (EnumC0267g0[]) f3138e.clone();
    }
}
