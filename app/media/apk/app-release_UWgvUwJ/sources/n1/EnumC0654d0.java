package n1;
/* renamed from: n1.d0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0654d0 implements com.google.protobuf.L {
    OPERATOR_UNSPECIFIED(0),
    AND(1),
    OR(2),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f5489a;

    EnumC0654d0(int i3) {
        this.f5489a = i3;
    }

    @Override // com.google.protobuf.L
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f5489a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
