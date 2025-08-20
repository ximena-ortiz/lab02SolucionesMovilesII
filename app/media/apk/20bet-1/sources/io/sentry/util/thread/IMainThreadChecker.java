package io.sentry.util.thread;

import io.sentry.protocol.SentryThread;
/* loaded from: classes6.dex */
public interface IMainThreadChecker {
    boolean isMainThread();

    boolean isMainThread(long j);

    boolean isMainThread(SentryThread sentryThread);

    boolean isMainThread(Thread thread);

    /* renamed from: io.sentry.util.thread.IMainThreadChecker$-CC  reason: invalid class name */
    /* loaded from: classes6.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$isMainThread(IMainThreadChecker _this, SentryThread sentryThread) {
            Long id = sentryThread.getId();
            return id != null && _this.isMainThread(id.longValue());
        }
    }
}
