package N0;
/* loaded from: classes.dex */
public final class G {

    /* renamed from: a  reason: collision with root package name */
    public final String f1113a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1114b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1115c;

    public G(String str, String str2, String str3) {
        this.f1113a = str;
        this.f1114b = str2;
        this.f1115c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof G) {
            G g3 = (G) obj;
            String str = this.f1113a;
            if (str != null ? str.equals(g3.f1113a) : g3.f1113a == null) {
                String str2 = this.f1114b;
                if (str2 != null ? str2.equals(g3.f1114b) : g3.f1114b == null) {
                    String str3 = this.f1115c;
                    if (str3 != null ? str3.equals(g3.f1115c) : g3.f1115c == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i3 = 0;
        String str = this.f1113a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i4 = (hashCode ^ 1000003) * 1000003;
        String str2 = this.f1114b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i5 = (i4 ^ hashCode2) * 1000003;
        String str3 = this.f1115c;
        if (str3 != null) {
            i3 = str3.hashCode();
        }
        return i3 ^ i5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AttestationResult{recaptchaV2Token=");
        sb.append(this.f1113a);
        sb.append(", playIntegrityToken=");
        sb.append(this.f1114b);
        sb.append(", recaptchaEnterpriseToken=");
        return W0.z.h(sb, this.f1115c, "}");
    }
}
