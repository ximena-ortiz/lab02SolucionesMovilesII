package n1;
/* loaded from: classes.dex */
public enum B0 implements com.google.protobuf.L {
    NO_CHANGE(0),
    ADD(1),
    REMOVE(2),
    CURRENT(3),
    RESET(4),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f5470a;

    B0(int i3) {
        this.f5470a = i3;
    }

    @Override // com.google.protobuf.L
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f5470a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
