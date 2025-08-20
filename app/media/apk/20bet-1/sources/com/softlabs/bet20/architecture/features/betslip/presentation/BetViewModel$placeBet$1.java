package com.softlabs.bet20.architecture.features.betslip.presentation;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase;
import com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel;
import com.softlabs.bet20.architecture.features.coupon.domain.BetInCouponDomainModule;
import com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel;
import com.softlabs.core.extensions.NumberKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BetViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$placeBet$1", f = "BetViewModel.kt", i = {0}, l = {786, 817, 825}, m = "invokeSuspend", n = {"coupons"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class BetViewModel$placeBet$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Float $stake;
    Object L$0;
    int label;
    final /* synthetic */ BetViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetViewModel$placeBet$1(BetViewModel betViewModel, Float f, Continuation<? super BetViewModel$placeBet$1> continuation) {
        super(2, continuation);
        this.this$0 = betViewModel;
        this.$stake = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BetViewModel$placeBet$1(this.this$0, this.$stake, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BetViewModel$placeBet$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CouponDomainModel value;
        Object balanceWithBonusBalance;
        Float f;
        BetUseCase betUseCase;
        BetUseCase.Stakes.BonusStake bonusStake;
        BetUseCase betUseCase2;
        BetUseCase.Stakes.BonusStake bonusStake2;
        BetUseCase.Stakes.BonusStake bonusStake3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            value = this.this$0.couponUseCase.getCouponFlow().getValue();
            this.L$0 = value;
            this.label = 1;
            balanceWithBonusBalance = this.this$0.userBalanceWithBonusBalanceManager.getBalanceWithBonusBalance(this);
            if (balanceWithBonusBalance == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            if (i == 2 || i == 3) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            value = (CouponDomainModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            balanceWithBonusBalance = obj;
        }
        float floatValue = ((Number) balanceWithBonusBalance).floatValue();
        BetUseCase.Stakes.BonusStake bonusStake4 = this.this$0.getBonusStake();
        boolean z = (bonusStake4 != null ? bonusStake4.getType() : null) == BetUseCase.Stakes.BonusStake.BonusType.RISK_FREE_BET;
        if ((value != null ? value.getBets() : null) != null && (f = this.$stake) != null) {
            if (f.floatValue() < 0.009f && this.this$0.getFreebetId() == null) {
                MutableLiveData<BetViewModel.CheckingStake> checkingStakeLiveData = this.this$0.getCheckingStakeLiveData();
                BetViewModel.CheckingStake.MenuMessageState menuMessageState = BetViewModel.CheckingStake.MenuMessageState.ENTER_BET_ERROR;
                BetViewModel.CheckingStake value2 = this.this$0.getCheckingStakeLiveData().getValue();
                checkingStakeLiveData.postValue(new BetViewModel.CheckingStake(null, null, value2 != null ? value2.getTaxes() : null, menuMessageState, 3, null));
            } else if (this.$stake.floatValue() > floatValue && (this.this$0.getFreebetId() == null || z)) {
                MutableLiveData<BetViewModel.CheckingStake> checkingStakeLiveData2 = this.this$0.getCheckingStakeLiveData();
                BetViewModel.CheckingStake.MenuMessageState menuMessageState2 = BetViewModel.CheckingStake.MenuMessageState.NO_DEPOSIT_ERROR;
                BetViewModel.CheckingStake value3 = this.this$0.getCheckingStakeLiveData().getValue();
                checkingStakeLiveData2.postValue(new BetViewModel.CheckingStake(null, null, value3 != null ? value3.getTaxes() : null, menuMessageState2, 3, null));
            } else {
                Float boxFloat = (!z || (bonusStake3 = this.this$0.getBonusStake()) == null) ? null : Boxing.boxFloat(bonusStake3.getAmount());
                if (z && NumberKt.orZero(boxFloat) > floatValue) {
                    MutableLiveData<BetViewModel.CheckingStake> checkingStakeLiveData3 = this.this$0.getCheckingStakeLiveData();
                    BetViewModel.CheckingStake.MenuMessageState menuMessageState3 = BetViewModel.CheckingStake.MenuMessageState.NO_DEPOSIT_ERROR;
                    BetViewModel.CheckingStake value4 = this.this$0.getCheckingStakeLiveData().getValue();
                    checkingStakeLiveData3.postValue(new BetViewModel.CheckingStake(null, null, value4 != null ? value4.getTaxes() : null, menuMessageState3, 3, null));
                } else {
                    Long freebetId = z ? null : this.this$0.getFreebetId();
                    Long freebetId2 = z ? this.this$0.getFreebetId() : null;
                    if (!this.this$0.isMultiBet()) {
                        betUseCase2 = this.this$0.betUseCase;
                        List<BetInCouponDomainModule> bets = value.getBets();
                        long eventId = this.this$0.getSelectedOutcome().getEventId();
                        int eventType = this.this$0.getSelectedOutcome().getEventType();
                        float floatValue2 = (this.this$0.getFreebetId() == null || (bonusStake2 = this.this$0.getBonusStake()) == null) ? this.$stake.floatValue() : bonusStake2.getAmount();
                        this.L$0 = null;
                        this.label = 2;
                        if (betUseCase2.makeBetSingle(bets, eventId, floatValue2, eventType, freebetId, freebetId2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        betUseCase = this.this$0.betUseCase;
                        List<BetInCouponDomainModule> bets2 = value.getBets();
                        float floatValue3 = (this.this$0.getFreebetId() == null || (bonusStake = this.this$0.getBonusStake()) == null) ? this.$stake.floatValue() : bonusStake.getAmount();
                        this.L$0 = null;
                        this.label = 3;
                        if (betUseCase.makeMultiBet(bets2, floatValue3, freebetId, freebetId2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            }
        } else {
            MutableLiveData<BetViewModel.CheckingStake> checkingStakeLiveData4 = this.this$0.getCheckingStakeLiveData();
            BetViewModel.CheckingStake.MenuMessageState menuMessageState4 = BetViewModel.CheckingStake.MenuMessageState.ENTER_BET_ERROR;
            BetViewModel.CheckingStake value5 = this.this$0.getCheckingStakeLiveData().getValue();
            checkingStakeLiveData4.postValue(new BetViewModel.CheckingStake(null, null, value5 != null ? value5.getTaxes() : null, menuMessageState4, 3, null));
        }
        return Unit.INSTANCE;
    }
}
