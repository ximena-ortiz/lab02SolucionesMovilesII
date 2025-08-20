package W0;
/* renamed from: W0.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0137j {
    LESS_THAN("<"),
    LESS_THAN_OR_EQUAL("<="),
    EQUAL("=="),
    NOT_EQUAL("!="),
    GREATER_THAN(">"),
    GREATER_THAN_OR_EQUAL(">="),
    ARRAY_CONTAINS("array_contains"),
    ARRAY_CONTAINS_ANY("array_contains_any"),
    IN("in"),
    NOT_IN("not_in");
    

    /* renamed from: a  reason: collision with root package name */
    public final String f1871a;

    EnumC0137j(String str) {
        this.f1871a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f1871a;
    }
}
