package com.softlabs.userinfo.domain.user.domain.getInfo.domain;

import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.userinfo.domain.common.data.UserInfoRemoteRepository;
import com.softlabs.userinfo.domain.counries.domain.LoadCountriesUseCase;
import com.softlabs.userinfo.domain.user.domain.BanData;
import com.softlabs.userinfo.domain.user.domain.disableStatusCode.UserDisableStatusCodeManager;
import com.softlabs.userinfo.domain.user.domain.userAvailableForWithdrawal.UserAvailableForWithdrawalAmountManager;
import com.softlabs.userinfo.domain.user.domain.userBalanceAmount.UserBalanceAmountManager;
import com.softlabs.userinfo.domain.user.domain.userBalanceWithBonusBalance.UserBalanceWithBonusBalanceManager;
import com.softlabs.userinfo.domain.user.domain.userBonusAmounts.UserBonusAmountsManager;
import com.softlabs.userinfo.domain.user.domain.userComPointsData.UserComPointsDataManager;
import com.softlabs.userinfo.domain.user.domain.userContactData.UserContactDataManager;
import com.softlabs.userinfo.domain.user.domain.userCountryData.UserCountryDataManager;
import com.softlabs.userinfo.domain.user.domain.userCurrencyCode.UserCurrencyCodeManager;
import com.softlabs.userinfo.domain.user.domain.userHasPassword.UserHasPasswordManager;
import com.softlabs.userinfo.domain.user.domain.userId.UserIdManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
/* compiled from: LoadUserInfoUseCase.kt */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0002\u0010\u001cJ\u0019\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u0004\u0018\u00010,H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010-J)\u0010.\u001a\u00020(2\f\u0010/\u001a\b\u0012\u0004\u0012\u000201002\b\u00102\u001a\u0004\u0018\u00010,H\u0082@ø\u0001\u0000¢\u0006\u0002\u00103R\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/getInfo/domain/LoadUserInfoUseCaseImpl;", "Lcom/softlabs/userinfo/domain/user/domain/getInfo/domain/LoadUserInfoUseCase;", "remoteRepository", "Lcom/softlabs/userinfo/domain/common/data/UserInfoRemoteRepository;", "loadCountriesUseCase", "Lcom/softlabs/userinfo/domain/counries/domain/LoadCountriesUseCase;", "userAvailableForWithdrawalAmountManager", "Lcom/softlabs/userinfo/domain/user/domain/userAvailableForWithdrawal/UserAvailableForWithdrawalAmountManager;", "userBalanceAmountManager", "Lcom/softlabs/userinfo/domain/user/domain/userBalanceAmount/UserBalanceAmountManager;", "userBonusAmountsManager", "Lcom/softlabs/userinfo/domain/user/domain/userBonusAmounts/UserBonusAmountsManager;", "userComPointsDataManager", "Lcom/softlabs/userinfo/domain/user/domain/userComPointsData/UserComPointsDataManager;", "userContactDataManager", "Lcom/softlabs/userinfo/domain/user/domain/userContactData/UserContactDataManager;", "userDisableStatusCodeManager", "Lcom/softlabs/userinfo/domain/user/domain/disableStatusCode/UserDisableStatusCodeManager;", "userIdManager", "Lcom/softlabs/userinfo/domain/user/domain/userId/UserIdManager;", "userBalanceWithBonusBalanceManager", "Lcom/softlabs/userinfo/domain/user/domain/userBalanceWithBonusBalance/UserBalanceWithBonusBalanceManager;", "userCurrencyCodeManager", "Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/UserCurrencyCodeManager;", "userCountryDataManager", "Lcom/softlabs/userinfo/domain/user/domain/userCountryData/UserCountryDataManager;", "userHasPasswordManager", "Lcom/softlabs/userinfo/domain/user/domain/userHasPassword/UserHasPasswordManager;", "(Lcom/softlabs/userinfo/domain/common/data/UserInfoRemoteRepository;Lcom/softlabs/userinfo/domain/counries/domain/LoadCountriesUseCase;Lcom/softlabs/userinfo/domain/user/domain/userAvailableForWithdrawal/UserAvailableForWithdrawalAmountManager;Lcom/softlabs/userinfo/domain/user/domain/userBalanceAmount/UserBalanceAmountManager;Lcom/softlabs/userinfo/domain/user/domain/userBonusAmounts/UserBonusAmountsManager;Lcom/softlabs/userinfo/domain/user/domain/userComPointsData/UserComPointsDataManager;Lcom/softlabs/userinfo/domain/user/domain/userContactData/UserContactDataManager;Lcom/softlabs/userinfo/domain/user/domain/disableStatusCode/UserDisableStatusCodeManager;Lcom/softlabs/userinfo/domain/user/domain/userId/UserIdManager;Lcom/softlabs/userinfo/domain/user/domain/userBalanceWithBonusBalance/UserBalanceWithBonusBalanceManager;Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/UserCurrencyCodeManager;Lcom/softlabs/userinfo/domain/user/domain/userCountryData/UserCountryDataManager;Lcom/softlabs/userinfo/domain/user/domain/userHasPassword/UserHasPasswordManager;)V", "_apiErrorCodeFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "_banCodeFlow", "Lcom/softlabs/userinfo/domain/user/domain/BanData;", "apiErrorCodeFlow", "getApiErrorCodeFlow", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "banCodeFlow", "getBanCodeFlow", "execute", "", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadGetInfo", "Lcom/softlabs/network/model/response/userInfo/GetInfo;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapData", "countries", "", "Lcom/softlabs/network/model/response/common/Country;", "userInfo", "(Ljava/util/List;Lcom/softlabs/network/model/response/userInfo/GetInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoadUserInfoUseCaseImpl implements LoadUserInfoUseCase {
    private final MutableSharedFlow<String> _apiErrorCodeFlow;
    private final MutableSharedFlow<BanData> _banCodeFlow;
    private final LoadCountriesUseCase loadCountriesUseCase;
    private final UserInfoRemoteRepository remoteRepository;
    private final UserAvailableForWithdrawalAmountManager userAvailableForWithdrawalAmountManager;
    private final UserBalanceAmountManager userBalanceAmountManager;
    private final UserBalanceWithBonusBalanceManager userBalanceWithBonusBalanceManager;
    private final UserBonusAmountsManager userBonusAmountsManager;
    private final UserComPointsDataManager userComPointsDataManager;
    private final UserContactDataManager userContactDataManager;
    private final UserCountryDataManager userCountryDataManager;
    private final UserCurrencyCodeManager userCurrencyCodeManager;
    private final UserDisableStatusCodeManager userDisableStatusCodeManager;
    private final UserHasPasswordManager userHasPasswordManager;
    private final UserIdManager userIdManager;

    /* compiled from: LoadUserInfoUseCase.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApiResult.Error.Type.values().length];
            try {
                iArr[ApiResult.Error.Type.BANNED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ApiResult.Error.Type.UNAUTHORIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ApiResult.Error.Type.FORBIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ApiResult.Error.Type.CANCELLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LoadUserInfoUseCaseImpl(UserInfoRemoteRepository remoteRepository, LoadCountriesUseCase loadCountriesUseCase, UserAvailableForWithdrawalAmountManager userAvailableForWithdrawalAmountManager, UserBalanceAmountManager userBalanceAmountManager, UserBonusAmountsManager userBonusAmountsManager, UserComPointsDataManager userComPointsDataManager, UserContactDataManager userContactDataManager, UserDisableStatusCodeManager userDisableStatusCodeManager, UserIdManager userIdManager, UserBalanceWithBonusBalanceManager userBalanceWithBonusBalanceManager, UserCurrencyCodeManager userCurrencyCodeManager, UserCountryDataManager userCountryDataManager, UserHasPasswordManager userHasPasswordManager) {
        Intrinsics.checkNotNullParameter(remoteRepository, "remoteRepository");
        Intrinsics.checkNotNullParameter(loadCountriesUseCase, "loadCountriesUseCase");
        Intrinsics.checkNotNullParameter(userAvailableForWithdrawalAmountManager, "userAvailableForWithdrawalAmountManager");
        Intrinsics.checkNotNullParameter(userBalanceAmountManager, "userBalanceAmountManager");
        Intrinsics.checkNotNullParameter(userBonusAmountsManager, "userBonusAmountsManager");
        Intrinsics.checkNotNullParameter(userComPointsDataManager, "userComPointsDataManager");
        Intrinsics.checkNotNullParameter(userContactDataManager, "userContactDataManager");
        Intrinsics.checkNotNullParameter(userDisableStatusCodeManager, "userDisableStatusCodeManager");
        Intrinsics.checkNotNullParameter(userIdManager, "userIdManager");
        Intrinsics.checkNotNullParameter(userBalanceWithBonusBalanceManager, "userBalanceWithBonusBalanceManager");
        Intrinsics.checkNotNullParameter(userCurrencyCodeManager, "userCurrencyCodeManager");
        Intrinsics.checkNotNullParameter(userCountryDataManager, "userCountryDataManager");
        Intrinsics.checkNotNullParameter(userHasPasswordManager, "userHasPasswordManager");
        this.remoteRepository = remoteRepository;
        this.loadCountriesUseCase = loadCountriesUseCase;
        this.userAvailableForWithdrawalAmountManager = userAvailableForWithdrawalAmountManager;
        this.userBalanceAmountManager = userBalanceAmountManager;
        this.userBonusAmountsManager = userBonusAmountsManager;
        this.userComPointsDataManager = userComPointsDataManager;
        this.userContactDataManager = userContactDataManager;
        this.userDisableStatusCodeManager = userDisableStatusCodeManager;
        this.userIdManager = userIdManager;
        this.userBalanceWithBonusBalanceManager = userBalanceWithBonusBalanceManager;
        this.userCurrencyCodeManager = userCurrencyCodeManager;
        this.userCountryDataManager = userCountryDataManager;
        this.userHasPasswordManager = userHasPasswordManager;
        this._banCodeFlow = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 4, null);
        this._apiErrorCodeFlow = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadGetInfo(kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.userInfo.GetInfo> r13) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl.loadGetInfo(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0123 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0153 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0185 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mapData(java.util.List<com.softlabs.network.model.response.common.Country> r6, com.softlabs.network.model.response.userInfo.GetInfo r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl.mapData(java.util.List, com.softlabs.network.model.response.userInfo.GetInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCase
    public MutableSharedFlow<BanData> getBanCodeFlow() {
        return this._banCodeFlow;
    }

    @Override // com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCase
    public MutableSharedFlow<String> getApiErrorCodeFlow() {
        return this._apiErrorCodeFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(kotlin.Unit r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r7 = r8 instanceof com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl$execute$1
            if (r7 == 0) goto L14
            r7 = r8
            com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl$execute$1 r7 = (com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl$execute$1) r7
            int r0 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r8 = r7.label
            int r8 = r8 - r1
            r7.label = r8
            goto L19
        L14:
            com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl$execute$1 r7 = new com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl$execute$1
            r7.<init>(r6, r8)
        L19:
            java.lang.Object r8 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L4c
            if (r1 == r4) goto L44
            if (r1 == r3) goto L38
            if (r1 != r2) goto L30
            kotlin.ResultKt.throwOnFailure(r8)
            goto L86
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            java.lang.Object r1 = r7.L$1
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r3 = r7.L$0
            com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl r3 = (com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl) r3
            kotlin.ResultKt.throwOnFailure(r8)
            goto L74
        L44:
            java.lang.Object r1 = r7.L$0
            com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl r1 = (com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L61
        L4c:
            kotlin.ResultKt.throwOnFailure(r8)
            com.softlabs.userinfo.domain.counries.domain.LoadCountriesUseCase r8 = r6.loadCountriesUseCase
            com.softlabs.core.domain.UseCase r8 = (com.softlabs.core.domain.UseCase) r8
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r7.L$0 = r6
            r7.label = r4
            java.lang.Object r8 = r8.execute(r1, r7)
            if (r8 != r0) goto L60
            return r0
        L60:
            r1 = r6
        L61:
            java.util.List r8 = (java.util.List) r8
            r7.L$0 = r1
            r7.L$1 = r8
            r7.label = r3
            java.lang.Object r3 = r1.loadGetInfo(r7)
            if (r3 != r0) goto L70
            return r0
        L70:
            r5 = r1
            r1 = r8
            r8 = r3
            r3 = r5
        L74:
            com.softlabs.network.model.response.userInfo.GetInfo r8 = (com.softlabs.network.model.response.userInfo.GetInfo) r8
            if (r8 == 0) goto L89
            r4 = 0
            r7.L$0 = r4
            r7.L$1 = r4
            r7.label = r2
            java.lang.Object r7 = r3.mapData(r1, r8, r7)
            if (r7 != r0) goto L86
            return r0
        L86:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L89:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl.execute(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
