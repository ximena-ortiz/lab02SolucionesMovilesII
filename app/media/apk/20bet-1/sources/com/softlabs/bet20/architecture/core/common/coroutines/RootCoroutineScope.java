package com.softlabs.bet20.architecture.core.common.coroutines;

import com.softlabs.core.dispatchers.AppDispatchers;
import java.io.Closeable;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
/* compiled from: CoroutinesScope.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001bB@\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u0003\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\b¢\u0006\u0002\u0010\rBH\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012%\b\u0002\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u0003\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\b¢\u0006\u0002\u0010\u0013J\b\u0010\u001a\u001a\u00020\fH\u0016R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/coroutines/RootCoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "Ljava/io/Closeable;", "name", "", "dispatcher", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "handler", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "throwable", "", "(Ljava/lang/String;Lcom/softlabs/core/dispatchers/AppDispatchers;Lkotlin/jvm/functions/Function1;)V", "job", "Lkotlinx/coroutines/Job;", "coroutineName", "dispatchers", "exceptionHandler", "(Lkotlinx/coroutines/Job;Ljava/lang/String;Lcom/softlabs/core/dispatchers/AppDispatchers;Lkotlin/jvm/functions/Function1;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "uncaughtExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "close", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RootCoroutineScope implements CoroutineScope, Closeable {
    public static final String COROUTINE_SCOPE_EXCEPTION = "CoroutineScopeException";
    private final CoroutineContext coroutineContext;
    private final CoroutineExceptionHandler uncaughtExceptionHandler;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public RootCoroutineScope(Job job, String coroutineName, AppDispatchers appDispatchers, Function1<? super Throwable, Unit> function1) {
        CoroutineDispatcher io2;
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(coroutineName, "coroutineName");
        RootCoroutineScope$special$$inlined$CoroutineExceptionHandler$1 rootCoroutineScope$special$$inlined$CoroutineExceptionHandler$1 = new RootCoroutineScope$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, function1);
        this.uncaughtExceptionHandler = rootCoroutineScope$special$$inlined$CoroutineExceptionHandler$1;
        this.coroutineContext = ((appDispatchers == null || (io2 = appDispatchers.getIo()) == null) ? Dispatchers.getIO() : io2).plus(job).plus(new CoroutineName(coroutineName)).plus(rootCoroutineScope$special$$inlined$CoroutineExceptionHandler$1);
    }

    public /* synthetic */ RootCoroutineScope(Job job, String str, AppDispatchers appDispatchers, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(job, str, (i & 4) != 0 ? null : appDispatchers, (i & 8) != 0 ? null : function1);
    }

    public /* synthetic */ RootCoroutineScope(String str, AppDispatchers appDispatchers, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : appDispatchers, function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RootCoroutineScope(String name, AppDispatchers appDispatchers, Function1<? super Throwable, Unit> handler) {
        this(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null), name, appDispatchers, handler);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
    }

    /* compiled from: CoroutinesScope.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/coroutines/RootCoroutineScope$Companion;", "", "()V", "COROUTINE_SCOPE_EXCEPTION", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
