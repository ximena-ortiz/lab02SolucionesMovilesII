package com.softlabs.bet20.architecture.features.transactionHistory.domain;

import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerKt;
import com.softlabs.core.data.models.ApplicationLanguageData;
import com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel;
import io.sentry.protocol.Device;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MapToPresentation.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0001H\u0002\u001a4\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"DIRECTION_MINUS", "", "DIRECTION_PLUS", "S_CANCELED", "S_DURING", "S_ORDERED", "S_PENDING", "S_REPAID", "S_RESOLVED", "S_RETURN", "T_BALANCE_CORRECTION", "T_DEPOSIT", "T_REFUND", "T_REVERSAL_DEPOSIT", "T_REVERSAL_WITHDRAWAL", "T_WITHDRAWAL", "T_WITHHOLDING_TAX", "getAmountColor", "", "paymentStatus", "Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryStatus;", "paymentType", "direction", "getArrowImage", "mapToPresentation", "", "Lcom/softlabs/bet20/architecture/features/transactionHistory/domain/TransactionHistoryPresentationModel;", Device.JsonKeys.MODEL, "Lcom/softlabs/network/model/response/transactionHistory/TransactionHistoryDataModel;", "canceledTransactionId", AppLanguageManagerKt.ARG_APPLICATION_LANGUAGE_DATA, "Lcom/softlabs/core/data/models/ApplicationLanguageData;", AppLanguageManagerKt.ARG_LANGUAGE_LOCALE, "Ljava/util/Locale;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MapToPresentationKt {
    public static final String DIRECTION_MINUS = "0";
    public static final String DIRECTION_PLUS = "1";
    public static final String S_CANCELED = "6";
    public static final String S_DURING = "5";
    public static final String S_ORDERED = "1";
    public static final String S_PENDING = "0";
    public static final String S_REPAID = "3";
    public static final String S_RESOLVED = "2";
    public static final String S_RETURN = "4";
    public static final String T_BALANCE_CORRECTION = "4";
    public static final String T_DEPOSIT = "1";
    public static final String T_REFUND = "3";
    public static final String T_REVERSAL_DEPOSIT = "5";
    public static final String T_REVERSAL_WITHDRAWAL = "6";
    public static final String T_WITHDRAWAL = "2";
    public static final String T_WITHHOLDING_TAX = "8";

    /* compiled from: MapToPresentation.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TransactionHistoryStatus.values().length];
            try {
                iArr[TransactionHistoryStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransactionHistoryStatus.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransactionHistoryStatus.CANCELED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ List mapToPresentation$default(TransactionHistoryDataModel transactionHistoryDataModel, String str, ApplicationLanguageData applicationLanguageData, Locale locale, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return mapToPresentation(transactionHistoryDataModel, str, applicationLanguageData, locale);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x015f, code lost:
        r2 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005b, code lost:
        if (r7.equals("5") == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
        if (r7.equals("4") == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
        if (r7.equals("3") == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
        if (r7.equals("2") == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
        r7 = com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryStatus.SUCCESS;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007a, code lost:
        if (r7.equals("1") == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
        if (r7.equals("0") == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        r7 = com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryStatus.PENDING;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ad, code lost:
        if (r8.equals("6") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b4, code lost:
        if (r8.equals("5") == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0101, code lost:
        if (r8.equals(com.softlabs.bet20.architecture.features.transactionHistory.domain.MapToPresentationKt.T_WITHHOLDING_TAX) == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0113, code lost:
        if (com.softlabs.bet20.architecture.features.transactionHistory.domain.MapToPresentationKt.WhenMappings.$EnumSwitchMapping$0[r7.ordinal()] == 1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0125, code lost:
        if (com.softlabs.bet20.architecture.features.transactionHistory.domain.MapToPresentationKt.WhenMappings.$EnumSwitchMapping$0[r7.ordinal()] == 1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0137, code lost:
        if (com.softlabs.bet20.architecture.features.transactionHistory.domain.MapToPresentationKt.WhenMappings.$EnumSwitchMapping$0[r7.ordinal()] == 1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x013e, code lost:
        if (r8.equals("2") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0145, code lost:
        if (r8.equals("1") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0148, code lost:
        r2 = "+";
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x015c, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, "1") != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryPresentationModel> mapToPresentation(com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel r28, java.lang.String r29, com.softlabs.core.data.models.ApplicationLanguageData r30, java.util.Locale r31) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.transactionHistory.domain.MapToPresentationKt.mapToPresentation(com.softlabs.network.model.response.transactionHistory.TransactionHistoryDataModel, java.lang.String, com.softlabs.core.data.models.ApplicationLanguageData, java.util.Locale):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        if (r3.equals("6") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
        if (r3.equals("5") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
        if (r3.equals("4") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, "1") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
        return com.softlabs.bet20.R.color.salmon;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final int getAmountColor(com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryStatus r2, java.lang.String r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "8"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            r1 = 2131100465(0x7f060331, float:1.7813312E38)
            if (r0 != 0) goto L62
            int[] r0 = com.softlabs.bet20.architecture.features.transactionHistory.domain.MapToPresentationKt.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L2a
            r3 = 2
            if (r2 == r3) goto L26
            r3 = 3
            if (r2 != r3) goto L20
            r1 = 2131099777(0x7f060081, float:1.7811917E38)
            goto L62
        L20:
            kotlin.NoWhenBranchMatchedException r2 = new kotlin.NoWhenBranchMatchedException
            r2.<init>()
            throw r2
        L26:
            r1 = 2131099789(0x7f06008d, float:1.7811941E38)
            goto L62
        L2a:
            int r2 = r3.hashCode()
            r0 = 2131099811(0x7f0600a3, float:1.7811986E38)
            switch(r2) {
                case 50: goto L59;
                case 51: goto L34;
                case 52: goto L47;
                case 53: goto L3e;
                case 54: goto L35;
                default: goto L34;
            }
        L34:
            goto L61
        L35:
            java.lang.String r2 = "6"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L50
            goto L61
        L3e:
            java.lang.String r2 = "5"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L50
            goto L61
        L47:
            java.lang.String r2 = "4"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L50
            goto L61
        L50:
            java.lang.String r2 = "1"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r2 == 0) goto L62
            goto L61
        L59:
            java.lang.String r2 = "2"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L62
        L61:
            r1 = r0
        L62:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.transactionHistory.domain.MapToPresentationKt.getAmountColor(com.softlabs.bet20.architecture.features.transactionHistory.domain.TransactionHistoryStatus, java.lang.String, java.lang.String):int");
    }

    private static final int getArrowImage(String str) {
        return Intrinsics.areEqual(str, "1") ? R.drawable.ic_arrow_up : R.drawable.ic_arrow_down;
    }
}
