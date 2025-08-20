package r1;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.RemoteException;
import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import s1.C0739a;
import y0.C0881n;
/* renamed from: r1.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC0732d extends Handler implements MessageQueue.IdleHandler {

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantLock f5617a;

    /* renamed from: b  reason: collision with root package name */
    public final Condition f5618b;

    /* renamed from: c  reason: collision with root package name */
    public final LinkedList f5619c;
    public final LinkedList d;

    /* renamed from: e  reason: collision with root package name */
    public final LinkedList f5620e;

    /* renamed from: f  reason: collision with root package name */
    public final LinkedList f5621f;

    /* renamed from: g  reason: collision with root package name */
    public final LinkedList f5622g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5623h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C0736h f5624i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0732d(C0736h c0736h) {
        super(Looper.getMainLooper());
        this.f5624i = c0736h;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f5617a = reentrantLock;
        this.f5618b = reentrantLock.newCondition();
        this.f5619c = new LinkedList();
        this.d = new LinkedList();
        this.f5620e = new LinkedList();
        this.f5621f = new LinkedList();
        this.f5622g = new LinkedList();
    }

    public final void a(boolean z3, C0731c c0731c) {
        ReentrantLock reentrantLock = this.f5617a;
        reentrantLock.lock();
        sendEmptyMessage(0);
        if (z3) {
            this.d.add(c0731c);
        } else {
            this.f5619c.add(c0731c);
        }
        reentrantLock.unlock();
    }

    public final boolean b() {
        boolean z3;
        ReentrantLock reentrantLock = this.f5617a;
        try {
            reentrantLock.lock();
            if (this.f5619c.isEmpty() && this.d.isEmpty() && this.f5621f.isEmpty() && this.f5620e.isEmpty()) {
                if (this.f5622g.isEmpty()) {
                    z3 = false;
                    return z3;
                }
            }
            z3 = true;
            return z3;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void c() {
        LinkedList linkedList = this.f5621f;
        boolean isEmpty = linkedList.isEmpty();
        C0736h c0736h = this.f5624i;
        if (!isEmpty) {
            C0881n c0881n = (C0881n) linkedList.poll();
            c0736h.f5645j.a(c0881n);
            c0736h.f5648m.a(c0881n);
            C0739a c0739a = (C0739a) c0736h.f5639c.f5573a.f2155b.get(c0881n);
            if (c0739a != null && c0739a.f5656a.remove(c0881n)) {
                c0739a.f5657b.f2155b.remove(c0881n);
                c0881n.getClass();
                try {
                    c0881n.f6237a.zzo();
                    return;
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            }
            return;
        }
        LinkedList linkedList2 = this.f5622g;
        if (!linkedList2.isEmpty()) {
            C0730b c0730b = (C0730b) linkedList2.poll();
            c0730b.getClass();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setInterpolator(C0736h.f5636s);
            ofFloat.setDuration(c0730b.f5613g.f5640e);
            ofFloat.addUpdateListener(c0730b);
            ofFloat.addListener(c0730b);
            ofFloat.start();
            return;
        }
        LinkedList linkedList3 = this.d;
        if (!linkedList3.isEmpty()) {
            C0731c.a((C0731c) linkedList3.poll(), this);
            return;
        }
        LinkedList linkedList4 = this.f5619c;
        if (!linkedList4.isEmpty()) {
            C0731c.a((C0731c) linkedList4.poll(), this);
            return;
        }
        LinkedList linkedList5 = this.f5620e;
        if (!linkedList5.isEmpty()) {
            C0881n c0881n2 = (C0881n) linkedList5.poll();
            c0736h.f5645j.a(c0881n2);
            c0736h.f5648m.a(c0881n2);
            C0739a c0739a2 = (C0739a) c0736h.f5639c.f5573a.f2155b.get(c0881n2);
            if (c0739a2 != null && c0739a2.f5656a.remove(c0881n2)) {
                c0739a2.f5657b.f2155b.remove(c0881n2);
                c0881n2.getClass();
                try {
                    c0881n2.f6237a.zzo();
                } catch (RemoteException e4) {
                    throw new RuntimeException(e4);
                }
            }
        }
    }

    public final void d(C0881n c0881n, boolean z3) {
        ReentrantLock reentrantLock = this.f5617a;
        reentrantLock.lock();
        sendEmptyMessage(0);
        if (z3) {
            this.f5621f.add(c0881n);
        } else {
            this.f5620e.add(c0881n);
        }
        reentrantLock.unlock();
    }

    public final void e() {
        while (b()) {
            sendEmptyMessage(0);
            ReentrantLock reentrantLock = this.f5617a;
            reentrantLock.lock();
            try {
                try {
                    if (b()) {
                        this.f5618b.await();
                    }
                } catch (InterruptedException e3) {
                    throw new RuntimeException(e3);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (!this.f5623h) {
            Looper.myQueue().addIdleHandler(this);
            this.f5623h = true;
        }
        removeMessages(0);
        ReentrantLock reentrantLock = this.f5617a;
        reentrantLock.lock();
        for (int i3 = 0; i3 < 10; i3++) {
            try {
                c();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        if (!b()) {
            this.f5623h = false;
            Looper.myQueue().removeIdleHandler(this);
            this.f5618b.signalAll();
        } else {
            sendEmptyMessageDelayed(0, 10L);
        }
        reentrantLock.unlock();
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        sendEmptyMessage(0);
        return true;
    }
}
