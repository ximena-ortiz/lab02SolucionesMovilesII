package B2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* renamed from: B2.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0010e {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f126b = AtomicIntegerFieldUpdater.newUpdater(C0010e.class, "notCompletedCount");

    /* renamed from: a  reason: collision with root package name */
    public final H[] f127a;
    private volatile int notCompletedCount;

    public C0010e(H[] hArr) {
        this.f127a = hArr;
        this.notCompletedCount = hArr.length;
    }
}
