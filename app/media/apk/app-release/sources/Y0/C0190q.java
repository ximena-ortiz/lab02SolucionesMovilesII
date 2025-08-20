package Y0;

import java.util.PriorityQueue;
/* renamed from: Y0.q  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0190q {

    /* renamed from: c  reason: collision with root package name */
    public static final C0176c f2370c = new C0176c(2);

    /* renamed from: a  reason: collision with root package name */
    public int f2371a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2372b;

    public void a(Long l3) {
        PriorityQueue priorityQueue = (PriorityQueue) this.f2372b;
        if (priorityQueue.size() < this.f2371a) {
            priorityQueue.add(l3);
        } else if (l3.longValue() < ((Long) priorityQueue.peek()).longValue()) {
            priorityQueue.poll();
            priorityQueue.add(l3);
        }
    }
}
