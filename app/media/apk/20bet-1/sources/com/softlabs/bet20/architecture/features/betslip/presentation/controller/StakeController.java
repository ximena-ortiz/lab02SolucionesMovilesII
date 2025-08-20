package com.softlabs.bet20.architecture.features.betslip.presentation.controller;

import com.airbnb.epoxy.EpoxyController;
import com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase;
import com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel;
import com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModel_;
import com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModel_;
import com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeWalletItemViewModel_;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerKt;
import com.softlabs.core.domain.enums.BonusType;
import com.softlabs.core.utils.CurrencyUtilKt;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: StakeController.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0014R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR0\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/controller/StakeController;", "Lcom/airbnb/epoxy/EpoxyController;", "()V", "value", "", "disabled", "getDisabled", "()Z", "setDisabled", "(Z)V", AppLanguageManagerKt.ARG_LANGUAGE_LOCALE, "Ljava/util/Locale;", "getLanguageLocale", "()Ljava/util/Locale;", "setLanguageLocale", "(Ljava/util/Locale;)V", "", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/BetViewModel$StakePresentation;", "presentationModel", "getPresentationModel", "()Ljava/util/List;", "setPresentationModel", "(Ljava/util/List;)V", "buildModels", "", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StakeController extends EpoxyController {
    private static final String ITEM_ID = "ID";
    private boolean disabled;
    public Locale languageLocale;
    private List<BetViewModel.StakePresentation> presentationModel = CollectionsKt.emptyList();
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public final Locale getLanguageLocale() {
        Locale locale = this.languageLocale;
        if (locale != null) {
            return locale;
        }
        Intrinsics.throwUninitializedPropertyAccessException(AppLanguageManagerKt.ARG_LANGUAGE_LOCALE);
        return null;
    }

    public final void setLanguageLocale(Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "<set-?>");
        this.languageLocale = locale;
    }

    public final List<BetViewModel.StakePresentation> getPresentationModel() {
        return this.presentationModel;
    }

    public final void setPresentationModel(List<BetViewModel.StakePresentation> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.presentationModel = value;
        requestModelBuild();
    }

    public final boolean getDisabled() {
        return this.disabled;
    }

    public final void setDisabled(boolean z) {
        if (this.disabled != z) {
            requestModelBuild();
        }
        this.disabled = z;
    }

    @Override // com.airbnb.epoxy.EpoxyController
    protected void buildModels() {
        BonusType bonusType;
        if (this.languageLocale == null || !(!this.presentationModel.isEmpty())) {
            return;
        }
        boolean z = this.disabled;
        int i = 0;
        for (Object obj : this.presentationModel) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final BetViewModel.StakePresentation stakePresentation = (BetViewModel.StakePresentation) obj;
            BetUseCase.Stakes stake = stakePresentation.getStake();
            if (!(stake instanceof BetUseCase.Stakes.WalletStake)) {
                if (!(stake instanceof BetUseCase.Stakes.BonusStake)) {
                    if (stake instanceof BetUseCase.Stakes.Stake) {
                        StakeItemViewModel_ stakeItemViewModel_ = new StakeItemViewModel_();
                        StakeItemViewModel_ stakeItemViewModel_2 = stakeItemViewModel_;
                        stakeItemViewModel_2.mo6705id((CharSequence) ITEM_ID, i);
                        stakeItemViewModel_2.stake((CharSequence) CurrencyUtilKt.formatAmountWithoutFraction(Float.valueOf(stakePresentation.getStake().getAmount()), stakePresentation.getCurrency()));
                        stakeItemViewModel_2.clickAction(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.controller.StakeController$buildModels$1$3$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke  reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                BetViewModel.StakePresentation.this.getOnClick().invoke();
                            }
                        });
                        stakeItemViewModel_2.disabled(z);
                        add(stakeItemViewModel_);
                    }
                } else {
                    StakeController stakeController = this;
                    StakeBonusItemViewModel_ stakeBonusItemViewModel_ = new StakeBonusItemViewModel_();
                    StakeBonusItemViewModel_ stakeBonusItemViewModel_2 = stakeBonusItemViewModel_;
                    stakeBonusItemViewModel_2.mo6698id((CharSequence) ITEM_ID, i);
                    stakeBonusItemViewModel_2.stake((CharSequence) CurrencyUtilKt.formatAmountWithoutFraction(Float.valueOf(stakePresentation.getStake().getAmount()), stakePresentation.getCurrency()));
                    if (((BetUseCase.Stakes.BonusStake) stakePresentation.getStake()).getType() == BetUseCase.Stakes.BonusStake.BonusType.RISK_FREE_BET) {
                        bonusType = BonusType.RISK_FREE_BET;
                    } else {
                        bonusType = BonusType.UNKNOWN;
                    }
                    stakeBonusItemViewModel_2.type(bonusType);
                    stakeBonusItemViewModel_2.clickAction(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.controller.StakeController$buildModels$1$2$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            BetViewModel.StakePresentation.this.getOnClick().invoke();
                        }
                    });
                    stakeBonusItemViewModel_2.disabled(z);
                    stakeController.add(stakeBonusItemViewModel_);
                }
            } else {
                StakeWalletItemViewModel_ stakeWalletItemViewModel_ = new StakeWalletItemViewModel_();
                StakeWalletItemViewModel_ stakeWalletItemViewModel_2 = stakeWalletItemViewModel_;
                stakeWalletItemViewModel_2.mo6712id((CharSequence) ITEM_ID, i);
                stakeWalletItemViewModel_2.stake((CharSequence) CurrencyUtilKt.formatAmount(Float.valueOf(stakePresentation.getStake().getAmount()), stakePresentation.getCurrency()));
                stakeWalletItemViewModel_2.clickAction(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.controller.StakeController$buildModels$1$1$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        BetViewModel.StakePresentation.this.getOnClick().invoke();
                    }
                });
                stakeWalletItemViewModel_2.disabled(z);
                add(stakeWalletItemViewModel_);
            }
            i = i2;
        }
    }

    /* compiled from: StakeController.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/controller/StakeController$Companion;", "", "()V", "ITEM_ID", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
