package q1;

import W1.C0166s;
import a2.RunnableC0260e;
import i.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import t1.C0795a;
import v1.C0814a;
import w1.C0827b;
/* renamed from: q1.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0725c extends A.b {

    /* renamed from: b  reason: collision with root package name */
    public final C0724b f5599b;

    /* renamed from: c  reason: collision with root package name */
    public final f f5600c;
    public final ReentrantReadWriteLock d;

    /* renamed from: e  reason: collision with root package name */
    public final ExecutorService f5601e;

    public C0725c(C0724b c0724b) {
        super(2);
        this.f5600c = new f(5);
        this.d = new ReentrantReadWriteLock();
        this.f5601e = Executors.newCachedThreadPool();
        this.f5599b = c0724b;
    }

    public final boolean e(C0166s c0166s) {
        boolean add;
        C0724b c0724b = this.f5599b;
        c0724b.getClass();
        C0723a c0723a = new C0723a(c0166s);
        synchronized (c0724b.d) {
            try {
                add = c0724b.f5598c.add(c0723a);
                if (add) {
                    C0827b c0827b = c0724b.d;
                    c0827b.getClass();
                    C0814a a3 = c0723a.a();
                    if (c0827b.f5936a.a(a3.f5908a, a3.f5909b)) {
                        c0827b.a(a3.f5908a, a3.f5909b, c0723a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (add) {
            this.f5600c.evictAll();
        }
        return add;
    }

    public final Set f(float f3) {
        int i3 = (int) f3;
        Set g3 = g(i3);
        f fVar = this.f5600c;
        int i4 = i3 + 1;
        Object obj = fVar.get(Integer.valueOf(i4));
        ExecutorService executorService = this.f5601e;
        if (obj == null) {
            executorService.execute(new RunnableC0260e(this, i4, 3));
        }
        int i5 = i3 - 1;
        if (fVar.get(Integer.valueOf(i5)) == null) {
            executorService.execute(new RunnableC0260e(this, i5, 3));
        }
        return g3;
    }

    public final Set g(int i3) {
        HashSet hashSet;
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
        reentrantReadWriteLock.readLock().lock();
        f fVar = this.f5600c;
        Set set = (Set) fVar.get(Integer.valueOf(i3));
        reentrantReadWriteLock.readLock().unlock();
        if (set == null) {
            reentrantReadWriteLock.writeLock().lock();
            set = (Set) fVar.get(Integer.valueOf(i3));
            if (set == null) {
                C0724b c0724b = this.f5599b;
                double d = 2.0d;
                double pow = (c0724b.f5597b / Math.pow(2.0d, i3)) / 256.0d;
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                synchronized (c0724b.d) {
                    try {
                        Iterator it = c0724b.f5598c.iterator();
                        while (it.hasNext()) {
                            C0723a c0723a = (C0723a) it.next();
                            if (!hashSet2.contains(c0723a)) {
                                C0814a c0814a = c0723a.f5595b;
                                double d3 = pow / d;
                                double d4 = pow;
                                double d5 = c0814a.f5908a;
                                double d6 = d5 - d3;
                                double d7 = d5 + d3;
                                double d8 = c0814a.f5909b;
                                C0795a c0795a = new C0795a(d6, d7, d8 - d3, d8 + d3);
                                C0827b c0827b = c0724b.d;
                                c0827b.getClass();
                                ArrayList arrayList = new ArrayList();
                                c0827b.c(c0795a, arrayList);
                                if (arrayList.size() == 1) {
                                    hashSet3.add(c0723a);
                                    hashSet2.add(c0723a);
                                    hashMap.put(c0723a, Double.valueOf(0.0d));
                                } else {
                                    C0727e c0727e = new C0727e(c0723a.f5594a.f2167a.f6238a);
                                    hashSet3.add(c0727e);
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        C0723a c0723a2 = (C0723a) it2.next();
                                        Double d9 = (Double) hashMap.get(c0723a2);
                                        C0724b c0724b2 = c0724b;
                                        C0814a c0814a2 = c0723a2.f5595b;
                                        C0814a c0814a3 = c0723a.f5595b;
                                        Iterator it3 = it;
                                        C0723a c0723a3 = c0723a;
                                        Iterator it4 = it2;
                                        HashSet hashSet4 = hashSet3;
                                        double d10 = c0814a2.f5908a - c0814a3.f5908a;
                                        double d11 = c0814a2.f5909b - c0814a3.f5909b;
                                        double d12 = (d11 * d11) + (d10 * d10);
                                        if (d9 != null) {
                                            if (d9.doubleValue() < d12) {
                                                c0724b = c0724b2;
                                                it = it3;
                                                c0723a = c0723a3;
                                                hashSet3 = hashSet4;
                                                it2 = it4;
                                            } else {
                                                ((C0727e) hashMap2.get(c0723a2)).f5604b.remove(c0723a2.f5594a);
                                            }
                                        }
                                        hashMap.put(c0723a2, Double.valueOf(d12));
                                        c0727e.f5604b.add(c0723a2.f5594a);
                                        hashMap2.put(c0723a2, c0727e);
                                        c0724b = c0724b2;
                                        it = it3;
                                        c0723a = c0723a3;
                                        hashSet3 = hashSet4;
                                        it2 = it4;
                                    }
                                    hashSet2.addAll(arrayList);
                                    c0724b = c0724b;
                                    it = it;
                                    hashSet3 = hashSet3;
                                }
                                pow = d4;
                                d = 2.0d;
                            }
                        }
                        hashSet = hashSet3;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                set = hashSet;
                fVar.put(Integer.valueOf(i3), set);
            }
            reentrantReadWriteLock.writeLock().unlock();
        }
        return set;
    }

    public final boolean h(C0166s c0166s) {
        boolean remove;
        C0724b c0724b = this.f5599b;
        c0724b.getClass();
        C0723a c0723a = new C0723a(c0166s);
        synchronized (c0724b.d) {
            try {
                remove = c0724b.f5598c.remove(c0723a);
                if (remove) {
                    C0827b c0827b = c0724b.d;
                    c0827b.getClass();
                    C0814a c0814a = c0723a.f5595b;
                    if (c0827b.f5936a.a(c0814a.f5908a, c0814a.f5909b)) {
                        c0827b.b(c0814a.f5908a, c0814a.f5909b, c0723a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (remove) {
            this.f5600c.evictAll();
        }
        return remove;
    }
}
