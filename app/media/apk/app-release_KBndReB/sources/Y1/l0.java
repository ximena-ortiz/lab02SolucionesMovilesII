package Y1;
/* loaded from: classes.dex */
public enum l0 {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    DEADLINE_EXCEEDED(4),
    NOT_FOUND(5),
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    RESOURCE_EXHAUSTED(8),
    FAILED_PRECONDITION(9),
    ABORTED(10),
    OUT_OF_RANGE(11),
    UNIMPLEMENTED(12),
    INTERNAL(13),
    UNAVAILABLE(14),
    DATA_LOSS(15),
    UNAUTHENTICATED(16);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f2519a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f2520b;

    l0(int i3) {
        this.f2519a = i3;
        this.f2520b = Integer.toString(i3).getBytes(E0.c.f486a);
    }

    public final m0 a() {
        return (m0) m0.d.get(this.f2519a);
    }
}
