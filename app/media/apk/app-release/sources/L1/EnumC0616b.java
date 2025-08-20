package l1;

import com.google.protobuf.L;
/* renamed from: l1.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0616b implements L {
    /* JADX INFO: Fake field, exist only in values array */
    ARRAY_CONFIG_UNSPECIFIED(0),
    CONTAINS(1),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f5410a;

    EnumC0616b(int i3) {
        this.f5410a = i3;
    }

    @Override // com.google.protobuf.L
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f5410a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
