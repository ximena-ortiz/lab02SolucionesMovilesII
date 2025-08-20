package l1;

import com.google.protobuf.L;
/* renamed from: l1.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0618d implements L {
    ORDER_UNSPECIFIED(0),
    ASCENDING(1),
    DESCENDING(2),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f5415a;

    EnumC0618d(int i3) {
        this.f5415a = i3;
    }

    @Override // com.google.protobuf.L
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f5415a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
