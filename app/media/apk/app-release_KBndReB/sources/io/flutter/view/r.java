package io.flutter.view;

import android.view.Choreographer;
/* loaded from: classes.dex */
public final class r implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public long f5243a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f5244b;

    public r(s sVar, long j3) {
        this.f5244b = sVar;
        this.f5243a = j3;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j3) {
        long j4;
        long nanoTime = System.nanoTime() - j3;
        if (nanoTime < 0) {
            j4 = 0;
        } else {
            j4 = nanoTime;
        }
        s sVar = this.f5244b;
        sVar.f5248b.onVsync(j4, sVar.f5247a, this.f5243a);
        sVar.f5249c = this;
    }
}
