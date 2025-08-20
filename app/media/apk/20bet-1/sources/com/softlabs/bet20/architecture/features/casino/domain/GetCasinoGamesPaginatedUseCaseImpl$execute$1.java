package com.softlabs.bet20.architecture.features.casino.domain;

import com.softlabs.bet20.architecture.features.casino.data.models.GamesPaginatedData;
import com.softlabs.network.model.response.casino.CasinoGamesResponse;
import io.sentry.protocol.Response;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetCasinoGamesPaginatedUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.domain.GetCasinoGamesPaginatedUseCaseImpl", f = "GetCasinoGamesPaginatedUseCase.kt", i = {0, 0, 1, 1, 1}, l = {19, 36}, m = "execute", n = {"this", "input", "this", "input", Response.TYPE}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes5.dex */
public final class GetCasinoGamesPaginatedUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetCasinoGamesPaginatedUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCasinoGamesPaginatedUseCaseImpl$execute$1(GetCasinoGamesPaginatedUseCaseImpl getCasinoGamesPaginatedUseCaseImpl, Continuation<? super GetCasinoGamesPaginatedUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = getCasinoGamesPaginatedUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((GamesPaginatedData) null, (Continuation<? super CasinoGamesResponse>) this);
    }
}
