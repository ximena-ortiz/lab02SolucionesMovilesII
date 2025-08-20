package com.softlabs.bet20.architecture.features.betslip.presentation;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase;
import com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel;
import com.softlabs.bet20.architecture.features.betslip.presentation.model.OutcomePresentationModel;
import com.softlabs.bet20.architecture.features.betslip.presentation.utils.UtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BetViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$inputStake$1", f = "BetViewModel.kt", i = {}, l = {852, 853}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class BetViewModel$inputStake$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $stake;
    float F$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    final /* synthetic */ BetViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetViewModel$inputStake$1(BetViewModel betViewModel, String str, Continuation<? super BetViewModel$inputStake$1> continuation) {
        super(2, continuation);
        this.this$0 = betViewModel;
        this.$stake = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BetViewModel$inputStake$1(this.this$0, this.$stake, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BetViewModel$inputStake$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f;
        MutableLiveData<BetViewModel.CheckingStake> mutableLiveData;
        float f2;
        String str;
        OutcomePresentationModel outcomePresentationModel;
        boolean z;
        List<OutcomePresentationModel> list;
        BetUseCase.Stakes.BonusStake bonusStake;
        MutableLiveData<BetViewModel.CheckingStake> mutableLiveData2;
        OutcomePresentationModel outcomePresentationModel2;
        float f3;
        boolean z2;
        List<OutcomePresentationModel> list2;
        String str2;
        String str3;
        BetUseCase betUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableLiveData<BetViewModel.CheckingStake> checkingStakeLiveData = this.this$0.getCheckingStakeLiveData();
            BetViewModel.DtoOutcomePresentationModel value = this.this$0.getSelectedOutcomeLiveData().getValue();
            String str4 = null;
            OutcomePresentationModel outcomePresentationModel3 = value != null ? value.getOutcomePresentationModel() : null;
            List<OutcomePresentationModel> value2 = this.this$0.getOutcomeListLiveData().getValue();
            if ((!StringsKt.isBlank(this.$stake)) && this.this$0.getBonusStake() == null) {
                str4 = this.$stake;
            }
            f = this.this$0.comboBoostX;
            boolean isMultiBet = this.this$0.isMultiBet();
            BetUseCase.Stakes.BonusStake bonusStake2 = this.this$0.getBonusStake();
            this.L$0 = outcomePresentationModel3;
            this.L$1 = value2;
            this.L$2 = str4;
            this.L$3 = bonusStake2;
            this.L$4 = checkingStakeLiveData;
            this.F$0 = f;
            this.Z$0 = isMultiBet;
            this.label = 1;
            Object userCurrencyCode = this.this$0.userCurrencyCodeManager.getUserCurrencyCode(this);
            if (userCurrencyCode == coroutine_suspended) {
                return coroutine_suspended;
            }
            String str5 = str4;
            mutableLiveData = checkingStakeLiveData;
            obj = userCurrencyCode;
            f2 = f;
            str = str5;
            outcomePresentationModel = outcomePresentationModel3;
            z = isMultiBet;
            list = value2;
            bonusStake = bonusStake2;
        } else if (i != 1) {
            if (i == 2) {
                boolean z3 = this.Z$0;
                float f4 = this.F$0;
                String str6 = (String) this.L$4;
                ResultKt.throwOnFailure(obj);
                mutableLiveData2 = (MutableLiveData) this.L$5;
                str3 = (String) this.L$2;
                bonusStake = (BetUseCase.Stakes.BonusStake) this.L$3;
                f3 = f4;
                list2 = (List) this.L$1;
                z2 = z3;
                outcomePresentationModel2 = (OutcomePresentationModel) this.L$0;
                str2 = str6;
                float floatValue = ((Number) obj).floatValue();
                betUseCase = this.this$0.betUseCase;
                mutableLiveData2.postValue(UtilsKt.calculateBet(outcomePresentationModel2, list2, str3, z2, f3, bonusStake, betUseCase.getConfigTaxes().getValue(), str2, floatValue));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            z = this.Z$0;
            f2 = this.F$0;
            mutableLiveData = (MutableLiveData) this.L$4;
            bonusStake = (BetUseCase.Stakes.BonusStake) this.L$3;
            str = (String) this.L$2;
            list = (List) this.L$1;
            outcomePresentationModel = (OutcomePresentationModel) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        String str7 = (String) obj;
        this.L$0 = outcomePresentationModel;
        this.L$1 = list;
        this.L$2 = str;
        this.L$3 = bonusStake;
        this.L$4 = str7;
        this.L$5 = mutableLiveData;
        this.F$0 = f2;
        this.Z$0 = z;
        this.label = 2;
        Object balanceWithBonusBalance = this.this$0.userBalanceWithBonusBalanceManager.getBalanceWithBonusBalance(this);
        if (balanceWithBonusBalance == coroutine_suspended) {
            return coroutine_suspended;
        }
        mutableLiveData2 = mutableLiveData;
        outcomePresentationModel2 = outcomePresentationModel;
        f3 = f2;
        z2 = z;
        list2 = list;
        str2 = str7;
        obj = balanceWithBonusBalance;
        str3 = str;
        float floatValue2 = ((Number) obj).floatValue();
        betUseCase = this.this$0.betUseCase;
        mutableLiveData2.postValue(UtilsKt.calculateBet(outcomePresentationModel2, list2, str3, z2, f3, bonusStake, betUseCase.getConfigTaxes().getValue(), str2, floatValue2));
        return Unit.INSTANCE;
    }
}
