package n1;
/* renamed from: n1.y  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0686y implements com.google.protobuf.L {
    SERVER_VALUE_UNSPECIFIED(0),
    REQUEST_TIME(1),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f5523a;

    EnumC0686y(int i3) {
        this.f5523a = i3;
    }

    @Override // com.google.protobuf.L
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f5523a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
