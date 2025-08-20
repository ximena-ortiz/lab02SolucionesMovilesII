package n1;
/* loaded from: classes.dex */
public enum s0 implements com.google.protobuf.L {
    OPERATOR_UNSPECIFIED(0),
    IS_NAN(2),
    IS_NULL(3),
    IS_NOT_NAN(4),
    IS_NOT_NULL(5),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f5519a;

    s0(int i3) {
        this.f5519a = i3;
    }

    @Override // com.google.protobuf.L
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f5519a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
