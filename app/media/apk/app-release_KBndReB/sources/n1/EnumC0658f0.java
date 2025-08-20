package n1;
/* renamed from: n1.f0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0658f0 implements com.google.protobuf.L {
    DIRECTION_UNSPECIFIED(0),
    ASCENDING(1),
    DESCENDING(2),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f5494a;

    EnumC0658f0(int i3) {
        this.f5494a = i3;
    }

    @Override // com.google.protobuf.L
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f5494a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
