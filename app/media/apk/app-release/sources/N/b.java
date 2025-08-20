package N;
/* loaded from: classes.dex */
public final class b implements h {

    /* renamed from: c  reason: collision with root package name */
    public static final b f1067c = new b("NONE", 0);
    public static final b d = new b("FULL", 0);

    /* renamed from: g  reason: collision with root package name */
    public static final b f1068g = new b("FLAT", 1);

    /* renamed from: h  reason: collision with root package name */
    public static final b f1069h = new b("HALF_OPENED", 1);

    /* renamed from: i  reason: collision with root package name */
    public static final b f1070i = new b("FOLD", 2);

    /* renamed from: j  reason: collision with root package name */
    public static final b f1071j = new b("HINGE", 2);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1072a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1073b;

    public /* synthetic */ b(String str, int i3) {
        this.f1072a = i3;
        this.f1073b = str;
    }

    public String toString() {
        switch (this.f1072a) {
            case 0:
                return (String) this.f1073b;
            case 1:
                return (String) this.f1073b;
            case 2:
                return (String) this.f1073b;
            default:
                return super.toString();
        }
    }

    public b(O.a aVar) {
        this.f1072a = 3;
        int i3 = o.f1097b;
        this.f1073b = aVar;
    }
}
