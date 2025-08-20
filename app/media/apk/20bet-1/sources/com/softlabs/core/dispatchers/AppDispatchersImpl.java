package com.softlabs.core.dispatchers;

import io.sentry.protocol.SentryThread;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
/* compiled from: AppDispatchersImpl.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/softlabs/core/dispatchers/AppDispatchersImpl;", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "io", "Lkotlinx/coroutines/CoroutineDispatcher;", SentryThread.JsonKeys.MAIN, "default", "(Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;)V", "getDefault", "()Lkotlinx/coroutines/CoroutineDispatcher;", "getIo", "getMain", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AppDispatchersImpl implements AppDispatchers {

    /* renamed from: default  reason: not valid java name */
    private final CoroutineDispatcher f77default;

    /* renamed from: io  reason: collision with root package name */
    private final CoroutineDispatcher f126io;
    private final CoroutineDispatcher main;

    public AppDispatchersImpl() {
        this(null, null, null, 7, null);
    }

    public AppDispatchersImpl(CoroutineDispatcher io2, CoroutineDispatcher main, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(io2, "io");
        Intrinsics.checkNotNullParameter(main, "main");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "default");
        this.f126io = io2;
        this.main = main;
        this.f77default = coroutineDispatcher;
    }

    public /* synthetic */ AppDispatchersImpl(CoroutineDispatcher coroutineDispatcher, MainCoroutineDispatcher mainCoroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Dispatchers.getIO() : coroutineDispatcher, (i & 2) != 0 ? Dispatchers.getMain() : mainCoroutineDispatcher, (i & 4) != 0 ? Dispatchers.getDefault() : coroutineDispatcher2);
    }

    @Override // com.softlabs.core.dispatchers.AppDispatchers
    public CoroutineDispatcher getIo() {
        return this.f126io;
    }

    @Override // com.softlabs.core.dispatchers.AppDispatchers
    public CoroutineDispatcher getMain() {
        return this.main;
    }

    @Override // com.softlabs.core.dispatchers.AppDispatchers
    public CoroutineDispatcher getDefault() {
        return this.f77default;
    }
}
