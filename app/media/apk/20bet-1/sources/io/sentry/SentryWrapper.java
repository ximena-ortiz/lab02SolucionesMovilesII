package io.sentry;

import java.util.concurrent.Callable;
import java.util.function.Supplier;
/* loaded from: classes6.dex */
public final class SentryWrapper {
    public static <U> Callable<U> wrapCallable(final Callable<U> callable) {
        final IHub currentHub = Sentry.getCurrentHub();
        final IHub clone = currentHub.clone();
        return new Callable() { // from class: io.sentry.SentryWrapper$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SentryWrapper.lambda$wrapCallable$0(IHub.this, callable, currentHub);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object lambda$wrapCallable$0(IHub iHub, Callable callable, IHub iHub2) throws Exception {
        Sentry.setCurrentHub(iHub);
        try {
            return callable.call();
        } finally {
            Sentry.setCurrentHub(iHub2);
        }
    }

    public static <U> Supplier<U> wrapSupplier(final Supplier<U> supplier) {
        final IHub currentHub = Sentry.getCurrentHub();
        final IHub clone = currentHub.clone();
        return new Supplier() { // from class: io.sentry.SentryWrapper$$ExternalSyntheticLambda1
            @Override // java.util.function.Supplier
            public final Object get() {
                return SentryWrapper.lambda$wrapSupplier$1(IHub.this, supplier, currentHub);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object lambda$wrapSupplier$1(IHub iHub, Supplier supplier, IHub iHub2) {
        Object obj;
        Sentry.setCurrentHub(iHub);
        try {
            obj = supplier.get();
            return obj;
        } finally {
            Sentry.setCurrentHub(iHub2);
        }
    }
}
