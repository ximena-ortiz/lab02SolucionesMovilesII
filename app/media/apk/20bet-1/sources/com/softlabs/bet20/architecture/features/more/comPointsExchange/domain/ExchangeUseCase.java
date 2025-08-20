package com.softlabs.bet20.architecture.features.more.comPointsExchange.domain;

import com.softlabs.bet20.architecture.features.more.comPointsExchange.data.ExchangeRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ExchangeUseCase.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J1\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangeUseCase;", "", "exchangeRepository", "Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/data/ExchangeRepository;", "(Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/data/ExchangeRepository;)V", "exchange", "Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangedState;", "userId", "", "data", "Lcom/softlabs/network/model/response/exchange/ExchangeResponseModel;", "type", "", "amount", "", "(JLcom/softlabs/network/model/response/exchange/ExchangeResponseModel;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ExchangeUseCase {
    public static final int $stable = 8;
    private final ExchangeRepository exchangeRepository;

    public ExchangeUseCase(ExchangeRepository exchangeRepository) {
        Intrinsics.checkNotNullParameter(exchangeRepository, "exchangeRepository");
        this.exchangeRepository = exchangeRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object exchange(long r9, com.softlabs.network.model.response.exchange.ExchangeResponseModel r11, java.lang.String r12, int r13, kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangedState> r14) {
        /*
            r8 = this;
            boolean r0 = r14 instanceof com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangeUseCase$exchange$1
            if (r0 == 0) goto L14
            r0 = r14
            com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangeUseCase$exchange$1 r0 = (com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangeUseCase$exchange$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangeUseCase$exchange$1 r0 = new com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangeUseCase$exchange$1
            r0.<init>(r8, r14)
        L19:
            r7 = r0
            java.lang.Object r14 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r14)
            goto L45
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            kotlin.ResultKt.throwOnFailure(r14)
            com.softlabs.bet20.architecture.features.more.comPointsExchange.data.ExchangeRepository r1 = r8.exchangeRepository
            r7.label = r2
            r2 = r11
            r3 = r9
            r5 = r12
            r6 = r13
            java.lang.Object r9 = r1.exchange(r2, r3, r5, r6, r7)
            if (r9 != r0) goto L45
            return r0
        L45:
            com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangedState$Success r9 = com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangedState.Success.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangeUseCase.exchange(long, com.softlabs.network.model.response.exchange.ExchangeResponseModel, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
