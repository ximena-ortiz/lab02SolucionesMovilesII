package com.softlabs.bet20.architecture.features.betslip.domain.bet;

import com.softlabs.bet20.architecture.features.coupon.data.CouponRepository;
import com.softlabs.bet20.architecture.features.coupon.domain.BetInCouponDomainModule;
import com.softlabs.core.domain.UseCase;
import com.softlabs.network.model.response.coupon.CouponAddRequestData;
import com.softlabs.network.model.response.coupon.CouponShareLink;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponBetShareLinkUseCase.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/domain/bet/CouponBetShareLinkUseCase;", "Lcom/softlabs/core/domain/UseCase;", "Lcom/softlabs/bet20/architecture/features/betslip/domain/bet/CouponBetShareLinkUseCase$CouponBetShareArguments;", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/coupon/CouponShareLink;", "couponRepository", "Lcom/softlabs/bet20/architecture/features/coupon/data/CouponRepository;", "(Lcom/softlabs/bet20/architecture/features/coupon/data/CouponRepository;)V", "execute", "input", "(Lcom/softlabs/bet20/architecture/features/betslip/domain/bet/CouponBetShareLinkUseCase$CouponBetShareArguments;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CouponBetShareArguments", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CouponBetShareLinkUseCase implements UseCase<CouponBetShareArguments, ApiResult<? extends CouponShareLink>> {
    public static final int $stable = 8;
    private final CouponRepository couponRepository;

    public CouponBetShareLinkUseCase(CouponRepository couponRepository) {
        Intrinsics.checkNotNullParameter(couponRepository, "couponRepository");
        this.couponRepository = couponRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(CouponBetShareArguments couponBetShareArguments, Continuation<? super ApiResult<? extends CouponShareLink>> continuation) {
        return execute2(couponBetShareArguments, (Continuation<? super ApiResult<CouponShareLink>>) continuation);
    }

    /* compiled from: CouponBetShareLinkUseCase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/domain/bet/CouponBetShareLinkUseCase$CouponBetShareArguments;", "", "bets", "", "Lcom/softlabs/bet20/architecture/features/coupon/domain/BetInCouponDomainModule;", "(Ljava/util/List;)V", "getBets", "()Ljava/util/List;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class CouponBetShareArguments {
        public static final int $stable = 8;
        private final List<BetInCouponDomainModule> bets;

        public CouponBetShareArguments(List<BetInCouponDomainModule> list) {
            this.bets = list;
        }

        public final List<BetInCouponDomainModule> getBets() {
            return this.bets;
        }
    }

    /* renamed from: execute  reason: avoid collision after fix types in other method */
    public Object execute2(CouponBetShareArguments couponBetShareArguments, Continuation<? super ApiResult<CouponShareLink>> continuation) {
        ArrayList arrayList;
        List<BetInCouponDomainModule> bets = couponBetShareArguments.getBets();
        if (bets != null) {
            List<BetInCouponDomainModule> list = bets;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (BetInCouponDomainModule betInCouponDomainModule : list) {
                arrayList2.add(new CouponAddRequestData(betInCouponDomainModule.getEventId(), betInCouponDomainModule.getMarketId(), betInCouponDomainModule.getOutcomeId(), betInCouponDomainModule.getSpecifiers(), betInCouponDomainModule.getOutcomeType(), betInCouponDomainModule.getEventType()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        ArrayList arrayList3 = arrayList;
        if (arrayList3 == null || arrayList3.isEmpty()) {
            throw new Exception("Bets must not be empty");
        }
        return UtilsKt.handleRequest$default(false, null, new CouponBetShareLinkUseCase$execute$2(this, arrayList, null), continuation, 3, null);
    }
}
