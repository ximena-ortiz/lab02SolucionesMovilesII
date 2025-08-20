package a2;

import java.nio.charset.Charset;
import java.util.Locale;
/* renamed from: a2.k0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0279k0 extends AbstractC0251b {
    public static final Y1.Z u = Y1.F.a(":status", new h2(13));

    /* renamed from: q  reason: collision with root package name */
    public Y1.m0 f3199q;

    /* renamed from: r  reason: collision with root package name */
    public Y1.b0 f3200r;

    /* renamed from: s  reason: collision with root package name */
    public Charset f3201s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f3202t;

    public static Charset i(Y1.b0 b0Var) {
        String str = (String) b0Var.c(AbstractC0270h0.f3150i);
        if (str != null) {
            String[] split = str.split("charset=", 2);
            try {
                return Charset.forName(split[split.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return E0.c.f487b;
    }

    public static Y1.m0 j(Y1.b0 b0Var) {
        char charAt;
        Integer num = (Integer) b0Var.c(u);
        if (num == null) {
            return Y1.m0.f2531m.g("Missing HTTP status code");
        }
        String str = (String) b0Var.c(AbstractC0270h0.f3150i);
        if (str != null && 16 <= str.length()) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.startsWith("application/grpc") && (lowerCase.length() == 16 || (charAt = lowerCase.charAt(16)) == '+' || charAt == ';')) {
                return null;
            }
        }
        Y1.m0 g3 = AbstractC0270h0.g(num.intValue());
        return g3.a("invalid content-type: " + str);
    }
}
