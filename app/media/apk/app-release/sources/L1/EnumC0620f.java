package l1;

import com.google.protobuf.L;
/* renamed from: l1.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0620f implements L {
    /* JADX INFO: Fake field, exist only in values array */
    QUERY_SCOPE_UNSPECIFIED(0),
    /* JADX INFO: Fake field, exist only in values array */
    COLLECTION(1),
    COLLECTION_GROUP(2),
    UNRECOGNIZED(-1);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f5418a;

    EnumC0620f(int i3) {
        this.f5418a = i3;
    }

    @Override // com.google.protobuf.L
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f5418a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
