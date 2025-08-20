package n1;
/* renamed from: n1.h0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0662h0 implements com.google.protobuf.L {
    OPERATOR_UNSPECIFIED(0),
    LESS_THAN(1),
    LESS_THAN_OR_EQUAL(2),
    GREATER_THAN(3),
    GREATER_THAN_OR_EQUAL(4),
    EQUAL(5),
    NOT_EQUAL(6),
    ARRAY_CONTAINS(7),
    IN(8),
    ARRAY_CONTAINS_ANY(9),
    NOT_IN(10),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f5507a;

    EnumC0662h0(int i3) {
        this.f5507a = i3;
    }

    @Override // com.google.protobuf.L
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f5507a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
