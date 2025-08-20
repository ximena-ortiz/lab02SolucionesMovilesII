package m1;

import com.google.protobuf.L;
/* renamed from: m1.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0633b implements L {
    FIRST(0),
    LAST(1),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f5430a;

    EnumC0633b(int i3) {
        this.f5430a = i3;
    }

    @Override // com.google.protobuf.L
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f5430a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
