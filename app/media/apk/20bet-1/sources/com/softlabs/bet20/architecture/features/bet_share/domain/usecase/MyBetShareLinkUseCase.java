package com.softlabs.bet20.architecture.features.bet_share.domain.usecase;

import com.softlabs.bet20.architecture.features.my_bets.data.MyBetsRemoteRepository;
import com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment;
import com.softlabs.core.domain.UseCase;
import com.softlabs.network.model.response.coupon.CouponShareLink;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MyBetShareLinkUseCase.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/bet_share/domain/usecase/MyBetShareLinkUseCase;", "Lcom/softlabs/core/domain/UseCase;", "Lcom/softlabs/bet20/architecture/features/bet_share/domain/usecase/MyBetShareLinkUseCase$BetShareArguments;", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/coupon/CouponShareLink;", "myBetsRemoteRepository", "Lcom/softlabs/bet20/architecture/features/my_bets/data/MyBetsRemoteRepository;", "(Lcom/softlabs/bet20/architecture/features/my_bets/data/MyBetsRemoteRepository;)V", "execute", "input", "(Lcom/softlabs/bet20/architecture/features/bet_share/domain/usecase/MyBetShareLinkUseCase$BetShareArguments;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BetShareArguments", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MyBetShareLinkUseCase implements UseCase<BetShareArguments, ApiResult<? extends CouponShareLink>> {
    public static final int $stable = 8;
    private final MyBetsRemoteRepository myBetsRemoteRepository;

    public MyBetShareLinkUseCase(MyBetsRemoteRepository myBetsRemoteRepository) {
        Intrinsics.checkNotNullParameter(myBetsRemoteRepository, "myBetsRemoteRepository");
        this.myBetsRemoteRepository = myBetsRemoteRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(BetShareArguments betShareArguments, Continuation<? super ApiResult<? extends CouponShareLink>> continuation) {
        return execute2(betShareArguments, (Continuation<? super ApiResult<CouponShareLink>>) continuation);
    }

    /* compiled from: MyBetShareLinkUseCase.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/bet_share/domain/usecase/MyBetShareLinkUseCase$BetShareArguments;", "", MyBetsFragment.ARG_BET_ID, "", "(J)V", "getBetId", "()J", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class BetShareArguments {
        public static final int $stable = 0;
        private final long betId;

        public BetShareArguments(long j) {
            this.betId = j;
        }

        public final long getBetId() {
            return this.betId;
        }
    }

    /* renamed from: execute  reason: avoid collision after fix types in other method */
    public Object execute2(BetShareArguments betShareArguments, Continuation<? super ApiResult<CouponShareLink>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new MyBetShareLinkUseCase$execute$2(this, betShareArguments, null), continuation, 3, null);
    }
}
