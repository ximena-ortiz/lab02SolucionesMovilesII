package com.softlabs.bet20.architecture.features.betslip.presentation.utils;

import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase;
import com.softlabs.bet20.architecture.features.betslip.presentation.model.OutcomePresentationModel;
import com.softlabs.bet20.architecture.features.betslip.presentation.model.TaxesPresentationModel;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.core.utils.CurrencyUtilKt;
import com.softlabs.network.model.response.configurations.ConfigTax;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt;
/* compiled from: Utils.kt */
@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a^\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000e\u001aQ\u0010\u0015\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0002\u0010\u0017\u001ae\u0010\u0018\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0002\u0010\u001b\u001a\u0018\u0010\u001c\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002\u001a\u0018\u0010\u001c\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002\u001a&\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"\u001a\u0016\u0010$\u001a\u00020\"2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u001a$\u0010&\u001a\u00020'*\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\nH\u0002\u001a\u001c\u0010)\u001a\u00020'*\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\nH\u0002\u001a=\u0010*\u001a\u0004\u0018\u00010'*\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\nH\u0002¢\u0006\u0002\u0010,\u001a\u0014\u0010-\u001a\u00020.*\u00020\u00122\u0006\u0010(\u001a\u00020\nH\u0002\u001a\u0014\u0010/\u001a\u000200*\u00020\u00122\u0006\u0010(\u001a\u00020\nH\u0002\u001a$\u00101\u001a\u00020.*\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\nH\u0002\u001a=\u00102\u001a\u000200*\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0002\u00103\u001a%\u00104\u001a\u0004\u0018\u000105*\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0002\u00106\u001a\u0014\u00107\u001a\u00020\f*\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u000eH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"STRATEGY_TYPE_BET", "", "STRATEGY_TYPE_WIN", "calculateBet", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/BetViewModel$CheckingStake;", "value", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/model/OutcomePresentationModel;", "outcomeList", "", "currentAmount", "", "isMultiBet", "", "comboBoostX", "", "bonusStake", "Lcom/softlabs/bet20/architecture/features/betslip/domain/bet/BetUseCase$Stakes$BonusStake;", "configTaxes", "Lcom/softlabs/network/model/response/configurations/ConfigTax;", "userCurrencyCode", "balanceWithBonusBalance", "calculateBonusStake", FullLeagueRepositoryKt.RELATION_ODDS, "(Ljava/lang/Float;ZLjava/util/List;Lcom/softlabs/bet20/architecture/features/betslip/domain/bet/BetUseCase$Stakes$BonusStake;Lcom/softlabs/network/model/response/configurations/ConfigTax;Ljava/lang/String;F)Lcom/softlabs/bet20/architecture/features/betslip/presentation/BetViewModel$CheckingStake;", "calculateNormalStake", "sum", "Ljava/math/BigDecimal;", "(Ljava/lang/Float;Ljava/math/BigDecimal;ZFLjava/util/List;Ljava/lang/String;Lcom/softlabs/network/model/response/configurations/ConfigTax;Ljava/lang/String;F)Lcom/softlabs/bet20/architecture/features/betslip/presentation/BetViewModel$CheckingStake;", "checkBetAmountIsValid", "multipleStatus", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/model/OutcomePresentationModel$Odd$OddStatus;", "amount", "previousAmount", "coefficient", "", "previousCoefficient", "oddMultiple", "values", "calculateBonusTaxes", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/model/TaxesPresentationModel;", AppsFlyerProperties.CURRENCY_CODE, "calculateDefaultTaxes", "calculateNormalTaxes", "comboBoostWin", "(Lcom/softlabs/network/model/response/configurations/ConfigTax;Ljava/lang/Float;FFFLjava/lang/String;)Lcom/softlabs/bet20/architecture/features/betslip/presentation/model/TaxesPresentationModel;", "calculateTaxesDefaultStrategyTypeBet", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/model/TaxesPresentationModel$BetAndWinTaxPresentationModel;", "calculateTaxesDefaultStrategyTypeWin", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/model/TaxesPresentationModel$WinTaxPresentationModel;", "calculateTaxesStrategyTypeBet", "calculateTaxesStrategyTypeWin", "(Lcom/softlabs/network/model/response/configurations/ConfigTax;Ljava/lang/Float;FLjava/lang/String;FLjava/lang/Float;)Lcom/softlabs/bet20/architecture/features/betslip/presentation/model/TaxesPresentationModel$WinTaxPresentationModel;", "calculateTaxesStrategyTypeWinWithoutFormatting", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/utils/TaxesTypeWinDto;", "(Lcom/softlabs/network/model/response/configurations/ConfigTax;Ljava/lang/Float;F)Lcom/softlabs/bet20/architecture/features/betslip/presentation/utils/TaxesTypeWinDto;", "isOddsMoreThenMin", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UtilsKt {
    public static final int STRATEGY_TYPE_BET = 1;
    public static final int STRATEGY_TYPE_WIN = 2;

    /* compiled from: Utils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BetUseCase.Stakes.BonusStake.BonusType.values().length];
            try {
                iArr[BetUseCase.Stakes.BonusStake.BonusType.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BetUseCase.Stakes.BonusStake.BonusType.GAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BetUseCase.Stakes.BonusStake.BonusType.BASE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BetUseCase.Stakes.BonusStake.BonusType.RISK_FREE_BET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final boolean checkBetAmountIsValid(float f, float f2) {
        return f <= f2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r11, ".") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007a, code lost:
        if (r0 != null) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel.CheckingStake calculateBet(com.softlabs.bet20.architecture.features.betslip.presentation.model.OutcomePresentationModel r9, java.util.List<com.softlabs.bet20.architecture.features.betslip.presentation.model.OutcomePresentationModel> r10, java.lang.String r11, boolean r12, float r13, com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase.Stakes.BonusStake r14, com.softlabs.network.model.response.configurations.ConfigTax r15, java.lang.String r16, float r17) {
        /*
            r5 = r11
            java.lang.String r0 = "userCurrencyCode"
            r7 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 0
            if (r9 == 0) goto L16
            com.softlabs.bet20.architecture.features.betslip.presentation.model.OutcomePresentationModel$Odd r1 = r9.getOdd()
            if (r1 == 0) goto L16
            java.lang.Float r1 = r1.getNewOdds()
            goto L17
        L16:
            r1 = r0
        L17:
            if (r5 == 0) goto L2d
            java.math.BigDecimal r2 = kotlin.text.StringsKt.toBigDecimalOrNull(r11)
            if (r2 == 0) goto L2d
            r3 = 2
            java.math.RoundingMode r4 = java.math.RoundingMode.DOWN
            java.math.BigDecimal r2 = r2.setScale(r3, r4)
            if (r2 == 0) goto L2d
            java.math.BigDecimal r2 = r2.stripTrailingZeros()
            goto L2e
        L2d:
            r2 = r0
        L2e:
            if (r14 != 0) goto L94
            r3 = 0
            if (r5 == 0) goto L53
            if (r2 == 0) goto L3d
            float r0 = r2.floatValue()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L3d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L53
            java.lang.String r0 = ""
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            if (r0 != 0) goto L53
            java.lang.String r0 = "."
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            if (r0 == 0) goto L94
        L53:
            if (r1 != 0) goto L57
            if (r10 == 0) goto L94
        L57:
            if (r15 == 0) goto L7d
            if (r5 == 0) goto L67
            java.lang.Float r0 = kotlin.text.StringsKt.toFloatOrNull(r11)
            if (r0 == 0) goto L67
            float r0 = r0.floatValue()
            r4 = r0
            goto L68
        L67:
            r4 = r3
        L68:
            if (r1 == 0) goto L70
            float r0 = r1.floatValue()
            r5 = r0
            goto L71
        L70:
            r5 = r3
        L71:
            r2 = 0
            r1 = r15
            r3 = r13
            r6 = r16
            com.softlabs.bet20.architecture.features.betslip.presentation.model.TaxesPresentationModel r0 = calculateNormalTaxes(r1, r2, r3, r4, r5, r6)
            if (r0 == 0) goto L7d
            goto L81
        L7d:
            com.softlabs.bet20.architecture.features.betslip.presentation.model.TaxesPresentationModel$NotEnabled r0 = com.softlabs.bet20.architecture.features.betslip.presentation.model.TaxesPresentationModel.NotEnabled.INSTANCE
            com.softlabs.bet20.architecture.features.betslip.presentation.model.TaxesPresentationModel r0 = (com.softlabs.bet20.architecture.features.betslip.presentation.model.TaxesPresentationModel) r0
        L81:
            com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake$MenuMessageState r1 = com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel.CheckingStake.MenuMessageState.NEUTRAL_MESSAGE
            com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake r2 = new com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake
            r3 = 0
            r4 = 0
            r5 = 3
            r6 = 0
            r9 = r2
            r10 = r3
            r11 = r4
            r12 = r0
            r13 = r1
            r14 = r5
            r15 = r6
            r9.<init>(r10, r11, r12, r13, r14, r15)
            goto Lb3
        L94:
            if (r14 != 0) goto La6
            r0 = r1
            r1 = r2
            r2 = r12
            r3 = r13
            r4 = r10
            r5 = r11
            r6 = r15
            r7 = r16
            r8 = r17
            com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake r2 = calculateNormalStake(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            goto Lb3
        La6:
            r0 = r1
            r1 = r12
            r2 = r10
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake r2 = calculateBonusStake(r0, r1, r2, r3, r4, r5, r6)
        Lb3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.betslip.presentation.utils.UtilsKt.calculateBet(com.softlabs.bet20.architecture.features.betslip.presentation.model.OutcomePresentationModel, java.util.List, java.lang.String, boolean, float, com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase$Stakes$BonusStake, com.softlabs.network.model.response.configurations.ConfigTax, java.lang.String, float):com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0074, code lost:
        if (r9 == null) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel.CheckingStake calculateBonusStake(java.lang.Float r9, boolean r10, java.util.List<com.softlabs.bet20.architecture.features.betslip.presentation.model.OutcomePresentationModel> r11, com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase.Stakes.BonusStake r12, com.softlabs.network.model.response.configurations.ConfigTax r13, java.lang.String r14, float r15) {
        /*
            r0 = 0
            if (r9 == 0) goto L51
            if (r10 == 0) goto La
            double r1 = oddMultiple(r11)
            goto Lf
        La:
            float r1 = r9.floatValue()
            double r1 = (double) r1
        Lf:
            float r3 = r12.getAmountBonus()
            double r3 = (double) r3
            com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase$Stakes$BonusStake$BonusType r5 = r12.getType()
            r6 = -1
            if (r5 != 0) goto L1d
            r5 = r6
            goto L25
        L1d:
            int[] r7 = com.softlabs.bet20.architecture.features.betslip.presentation.utils.UtilsKt.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r7[r5]
        L25:
            if (r5 == r6) goto L51
            r6 = 1
            if (r5 == r6) goto L4b
            r6 = 2
            if (r5 == r6) goto L44
            r6 = 3
            if (r5 == r6) goto L3f
            r6 = 4
            if (r5 != r6) goto L39
            double r3 = r3 * r1
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
            goto L52
        L39:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L3f:
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
            goto L52
        L44:
            double r1 = r1 * r3
            double r1 = r1 - r3
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            goto L52
        L4b:
            double r3 = r3 * r1
            java.lang.Double r1 = java.lang.Double.valueOf(r3)
            goto L52
        L51:
            r1 = r0
        L52:
            if (r10 == 0) goto L5d
            double r9 = oddMultiple(r11)
        L58:
            java.lang.Double r0 = java.lang.Double.valueOf(r9)
            goto L65
        L5d:
            if (r9 == 0) goto L65
            float r9 = r9.floatValue()
            double r9 = (double) r9
            goto L58
        L65:
            if (r13 == 0) goto L76
            if (r0 == 0) goto L6f
            double r9 = r0.doubleValue()
            float r9 = (float) r9
            goto L70
        L6f:
            r9 = 0
        L70:
            com.softlabs.bet20.architecture.features.betslip.presentation.model.TaxesPresentationModel r9 = calculateBonusTaxes(r13, r12, r9, r14)
            if (r9 != 0) goto L7a
        L76:
            com.softlabs.bet20.architecture.features.betslip.presentation.model.TaxesPresentationModel$NotEnabled r9 = com.softlabs.bet20.architecture.features.betslip.presentation.model.TaxesPresentationModel.NotEnabled.INSTANCE
            com.softlabs.bet20.architecture.features.betslip.presentation.model.TaxesPresentationModel r9 = (com.softlabs.bet20.architecture.features.betslip.presentation.model.TaxesPresentationModel) r9
        L7a:
            r5 = r9
            com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase$Stakes$BonusStake$BonusType r9 = r12.getType()
            com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase$Stakes$BonusStake$BonusType r10 = com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase.Stakes.BonusStake.BonusType.RISK_FREE_BET
            if (r9 != r10) goto L8d
            float r9 = r12.getAmountBonus()
            boolean r9 = checkBetAmountIsValid(r9, r15)
            if (r9 == 0) goto L9f
        L8d:
            if (r1 == 0) goto L9f
            java.lang.String r3 = com.softlabs.core.utils.CurrencyUtilKt.formatAmount(r1, r14)
            com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake$MenuMessageState r6 = com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel.CheckingStake.MenuMessageState.POSSIBLE_WIN
            com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake r9 = new com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake
            r4 = 0
            r7 = 2
            r8 = 0
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
            goto Lab
        L9f:
            com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake$MenuMessageState r6 = com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel.CheckingStake.MenuMessageState.NO_DEPOSIT_ERROR
            com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake r9 = new com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake
            r3 = 0
            r4 = 0
            r7 = 3
            r8 = 0
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
        Lab:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.betslip.presentation.utils.UtilsKt.calculateBonusStake(java.lang.Float, boolean, java.util.List, com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase$Stakes$BonusStake, com.softlabs.network.model.response.configurations.ConfigTax, java.lang.String, float):com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake");
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b2, code lost:
        if (r0 != null) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel.CheckingStake calculateNormalStake(java.lang.Float r13, java.math.BigDecimal r14, boolean r15, float r16, java.util.List<com.softlabs.bet20.architecture.features.betslip.presentation.model.OutcomePresentationModel> r17, java.lang.String r18, com.softlabs.network.model.response.configurations.ConfigTax r19, java.lang.String r20, float r21) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.betslip.presentation.utils.UtilsKt.calculateNormalStake(java.lang.Float, java.math.BigDecimal, boolean, float, java.util.List, java.lang.String, com.softlabs.network.model.response.configurations.ConfigTax, java.lang.String, float):com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel$CheckingStake");
    }

    public static final double oddMultiple(List<OutcomePresentationModel> list) {
        double d = 1.0d;
        if (list != null) {
            for (OutcomePresentationModel outcomePresentationModel : list) {
                if (outcomePresentationModel.getOutcomeStatus() == OutcomePresentationModel.OutcomeStatus.ACTIVE_LIVE || outcomePresentationModel.getOutcomeStatus() == OutcomePresentationModel.OutcomeStatus.ACTIVE_LINE) {
                    if (outcomePresentationModel.getOdd().getNewOdds() != null) {
                        d *= outcomePresentationModel.getOdd().getNewOdds().floatValue();
                    }
                }
            }
        }
        return d;
    }

    public static final OutcomePresentationModel.Odd.OddStatus multipleStatus(int i, int i2, double d, double d2) {
        if (i2 != 0) {
            if (!(d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                if (i2 != i) {
                    return OutcomePresentationModel.Odd.OddStatus.USUAL;
                }
                if (d > d2) {
                    return OutcomePresentationModel.Odd.OddStatus.NEW_MORE;
                }
                if (d < d2) {
                    return OutcomePresentationModel.Odd.OddStatus.OLD_MORE;
                }
                return OutcomePresentationModel.Odd.OddStatus.USUAL;
            }
        }
        return OutcomePresentationModel.Odd.OddStatus.USUAL;
    }

    private static final boolean checkBetAmountIsValid(String str, float f) {
        BigDecimal scale;
        BigDecimal bigDecimalOrNull = StringsKt.toBigDecimalOrNull(str);
        BigDecimal stripTrailingZeros = (bigDecimalOrNull == null || (scale = bigDecimalOrNull.setScale(2, RoundingMode.DOWN)) == null) ? null : scale.stripTrailingZeros();
        return stripTrailingZeros == null || stripTrailingZeros.compareTo(new BigDecimal(String.valueOf(f))) <= 0;
    }

    private static final boolean isOddsMoreThenMin(ConfigTax configTax, float f) {
        return f > configTax.getMinOddWhenTaxApplied();
    }

    private static final TaxesPresentationModel calculateNormalTaxes(ConfigTax configTax, Float f, float f2, float f3, float f4, String str) {
        if (configTax.getEnabled()) {
            if (isOddsMoreThenMin(configTax, f4)) {
                Integer strategyType = configTax.getStrategyType();
                if (strategyType != null && strategyType.intValue() == 1) {
                    if (f != null) {
                        f3 = f.floatValue();
                    }
                    return calculateTaxesStrategyTypeBet(configTax, f3, f4, str);
                } else if (strategyType != null && strategyType.intValue() == 2) {
                    return calculateTaxesStrategyTypeWin(configTax, Float.valueOf(f3), f4, str, f2, f);
                } else {
                    return null;
                }
            }
            return TaxesPresentationModel.Hide.INSTANCE;
        }
        return TaxesPresentationModel.NotEnabled.INSTANCE;
    }

    private static final TaxesPresentationModel calculateBonusTaxes(ConfigTax configTax, BetUseCase.Stakes.BonusStake bonusStake, float f, String str) {
        double d;
        double d2;
        float winTaxPercent;
        if (configTax.getEnabled()) {
            if (isOddsMoreThenMin(configTax, f)) {
                double amountBonus = bonusStake.getAmountBonus();
                BetUseCase.Stakes.BonusStake.BonusType type = bonusStake.getType();
                int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        amountBonus = (f * amountBonus) - amountBonus;
                        winTaxPercent = configTax.getWinTaxPercent();
                    } else if (i != 3) {
                        amountBonus = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        d2 = 0.0d;
                        d = 0.0d;
                    } else {
                        winTaxPercent = configTax.getWinTaxPercent();
                    }
                    d2 = (winTaxPercent / 100) * amountBonus;
                    d = amountBonus - d2;
                } else {
                    double d3 = f * amountBonus;
                    double winTaxPercent2 = (d3 - amountBonus) * (configTax.getWinTaxPercent() / 100);
                    d = d3 - winTaxPercent2;
                    amountBonus = d3;
                    d2 = winTaxPercent2;
                }
                return new TaxesPresentationModel.WinTaxPresentationModel(CurrencyUtilKt.formatAmount(Double.valueOf(amountBonus), str), String.valueOf(configTax.getWinTaxPercent()), CurrencyUtilKt.formatAmount(Double.valueOf(d2), str), CurrencyUtilKt.formatAmount(Double.valueOf(d), str), "");
            }
            return TaxesPresentationModel.Hide.INSTANCE;
        }
        return TaxesPresentationModel.NotEnabled.INSTANCE;
    }

    private static final TaxesPresentationModel.BetAndWinTaxPresentationModel calculateTaxesStrategyTypeBet(ConfigTax configTax, float f, float f2, String str) {
        float f3 = 100;
        float exciseTaxPercent = (f * f3) / (configTax.getExciseTaxPercent() + f3);
        float f4 = exciseTaxPercent * f2;
        float winTaxPercent = (f4 - f) * (configTax.getWinTaxPercent() / f3);
        return new TaxesPresentationModel.BetAndWinTaxPresentationModel(CurrencyUtilKt.formatAmount(Float.valueOf(f), str), CurrencyUtilKt.formatAmount(Float.valueOf(configTax.getExciseTaxPercent()), str), CurrencyUtilKt.formatAmount(Float.valueOf(f - exciseTaxPercent), str), CurrencyUtilKt.formatAmount(Float.valueOf(exciseTaxPercent), str), CurrencyUtilKt.formatAmount(Float.valueOf(f4), str), String.valueOf(configTax.getWinTaxPercent()), CurrencyUtilKt.formatAmount(Float.valueOf(winTaxPercent), str), CurrencyUtilKt.formatAmount(Float.valueOf(f4 - winTaxPercent), str));
    }

    private static final TaxesPresentationModel.WinTaxPresentationModel calculateTaxesStrategyTypeWin(ConfigTax configTax, Float f, float f2, String str, float f3, Float f4) {
        TaxesTypeWinDto calculateTaxesStrategyTypeWinWithoutFormatting = calculateTaxesStrategyTypeWinWithoutFormatting(configTax, f, f2);
        Float valueOf = (calculateTaxesStrategyTypeWinWithoutFormatting == null || f4 == null) ? null : Float.valueOf(calculateTaxesStrategyTypeWinWithoutFormatting.getPossibleWinAfterTax() * f3);
        return new TaxesPresentationModel.WinTaxPresentationModel(CurrencyUtilKt.formatAmount(calculateTaxesStrategyTypeWinWithoutFormatting != null ? Float.valueOf(calculateTaxesStrategyTypeWinWithoutFormatting.getPossibleWinWithoutPayTax()) : null, str), String.valueOf(configTax.getWinTaxPercent()), CurrencyUtilKt.formatAmount(calculateTaxesStrategyTypeWinWithoutFormatting != null ? Float.valueOf(calculateTaxesStrategyTypeWinWithoutFormatting.getWinTax()) : null, str), CurrencyUtilKt.formatAmount(calculateTaxesStrategyTypeWinWithoutFormatting != null ? Float.valueOf(calculateTaxesStrategyTypeWinWithoutFormatting.getPossibleWinAfterTax()) : null, str), valueOf != null ? CurrencyUtilKt.formatAmount(valueOf, str) : "");
    }

    private static final TaxesTypeWinDto calculateTaxesStrategyTypeWinWithoutFormatting(ConfigTax configTax, Float f, float f2) {
        if (f != null) {
            float floatValue = f.floatValue();
            float f3 = f2 * floatValue;
            float winTaxPercent = (f3 - floatValue) * (configTax.getWinTaxPercent() / 100);
            return new TaxesTypeWinDto(f3, winTaxPercent, f3 - winTaxPercent);
        }
        return null;
    }

    private static final TaxesPresentationModel calculateDefaultTaxes(ConfigTax configTax, float f, String str) {
        if (configTax.getEnabled()) {
            if (isOddsMoreThenMin(configTax, f)) {
                Integer strategyType = configTax.getStrategyType();
                return (strategyType != null && strategyType.intValue() == 1) ? calculateTaxesDefaultStrategyTypeBet(configTax, str) : calculateTaxesDefaultStrategyTypeWin(configTax, str);
            }
            return TaxesPresentationModel.Hide.INSTANCE;
        }
        return TaxesPresentationModel.NotEnabled.INSTANCE;
    }

    private static final TaxesPresentationModel.WinTaxPresentationModel calculateTaxesDefaultStrategyTypeWin(ConfigTax configTax, String str) {
        return new TaxesPresentationModel.WinTaxPresentationModel(CurrencyUtilKt.formatAmount(0, str), String.valueOf(configTax.getWinTaxPercent()), CurrencyUtilKt.formatAmount(0, str), CurrencyUtilKt.formatAmount(0, str), "");
    }

    private static final TaxesPresentationModel.BetAndWinTaxPresentationModel calculateTaxesDefaultStrategyTypeBet(ConfigTax configTax, String str) {
        return new TaxesPresentationModel.BetAndWinTaxPresentationModel(CurrencyUtilKt.formatAmount(0, str), CurrencyUtilKt.formatAmount(Float.valueOf(configTax.getExciseTaxPercent()), str), CurrencyUtilKt.formatAmount(0, str), CurrencyUtilKt.formatAmount(0, str), CurrencyUtilKt.formatAmount(0, str), String.valueOf(configTax.getWinTaxPercent()), CurrencyUtilKt.formatAmount(0, str), CurrencyUtilKt.formatAmount(0, str));
    }
}
