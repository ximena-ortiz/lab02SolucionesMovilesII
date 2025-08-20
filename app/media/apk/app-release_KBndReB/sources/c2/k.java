package c2;
/* loaded from: classes.dex */
public enum k {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");
    

    /* renamed from: a  reason: collision with root package name */
    public final String f3846a;

    k(String str) {
        this.f3846a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f3846a;
    }
}
