package com.softlabs.bet20.architecture.features.userInfo.domain;

import com.softlabs.bet20.architecture.core.common.coroutines.RootCoroutineScope;
import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository;
import com.softlabs.bet20.architecture.features.userInfo.data.model.SaveUserInfoError;
import com.softlabs.bet20.architecture.features.userInfo.data.model.WithdrawalErrorModel;
import com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState;
import com.softlabs.bet20.architecture.features.userInfo.domain.WithdrawalFieldsState;
import com.softlabs.bet20.architecture.features.userInfo.domain.WithdrawalState;
import com.softlabs.network.model.response.userSettings.UserInfoModel;
import io.sentry.protocol.Response;
import java.util.ArrayList;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import timber.log.Timber;
/* compiled from: UserInfoUseCase.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u0018J\u0011\u0010\u001e\u001a\u00020\u0018H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010#J&\u0010$\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0%*\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/domain/UserInfoUseCase;", "", "userInfoRepository", "Lcom/softlabs/bet20/architecture/features/userInfo/data/UserInfoRepository;", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "(Lcom/softlabs/bet20/architecture/features/userInfo/data/UserInfoRepository;Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;)V", "coroutineScope", "Lcom/softlabs/bet20/architecture/core/common/coroutines/RootCoroutineScope;", "saveUserInfoFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState;", "getSaveUserInfoFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "userInfoFields", "Lcom/softlabs/network/model/response/userSettings/UserInfoModel;", "getUserInfoFields", "withdrawalFieldsFlow", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalFieldsState;", "getWithdrawalFieldsFlow", "withdrawalState", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalState;", "getWithdrawalState", "collectResponseFromCanWithdrawal", "", Response.TYPE, "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/WithdrawalErrorModel;", "collectResponseFromSaveUser", "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/SaveUserInfoError;", "getWithdrawalRequireFields", "isUserCanWithdrawal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserInfo", "userInfoBody", "Lcom/softlabs/network/model/request/user/SaveRequestBody;", "(Lcom/softlabs/network/model/request/user/SaveRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translateAllErrors", "", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserInfoUseCase {
    public static final int $stable = 8;
    private final AppTranslationsManager appTranslationsManager;
    private final RootCoroutineScope coroutineScope;
    private final MutableStateFlow<SaveUserInfoState> saveUserInfoFlow;
    private final MutableStateFlow<UserInfoModel> userInfoFields;
    private final UserInfoRepository userInfoRepository;
    private final MutableStateFlow<WithdrawalFieldsState> withdrawalFieldsFlow;
    private final MutableStateFlow<WithdrawalState> withdrawalState;

    public UserInfoUseCase(UserInfoRepository userInfoRepository, AppTranslationsManager appTranslationsManager) {
        Intrinsics.checkNotNullParameter(userInfoRepository, "userInfoRepository");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        this.userInfoRepository = userInfoRepository;
        this.appTranslationsManager = appTranslationsManager;
        this.withdrawalFieldsFlow = StateFlowKt.MutableStateFlow(WithdrawalFieldsState.Loading.INSTANCE);
        this.userInfoFields = StateFlowKt.MutableStateFlow(null);
        this.saveUserInfoFlow = StateFlowKt.MutableStateFlow(null);
        this.withdrawalState = StateFlowKt.MutableStateFlow(null);
        Intrinsics.checkNotNullExpressionValue("UserInfoUseCase", "getSimpleName(...)");
        this.coroutineScope = new RootCoroutineScope("UserInfoUseCase", null, new Function1<Throwable, Unit>() { // from class: com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase$coroutineScope$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Timber.Forest.tag(RootCoroutineScope.COROUTINE_SCOPE_EXCEPTION).i(it, ExceptionsKt.stackTraceToString(it), new Object[0]);
            }
        });
    }

    public final MutableStateFlow<WithdrawalFieldsState> getWithdrawalFieldsFlow() {
        return this.withdrawalFieldsFlow;
    }

    public final MutableStateFlow<UserInfoModel> getUserInfoFields() {
        return this.userInfoFields;
    }

    public final MutableStateFlow<SaveUserInfoState> getSaveUserInfoFlow() {
        return this.saveUserInfoFlow;
    }

    public final MutableStateFlow<WithdrawalState> getWithdrawalState() {
        return this.withdrawalState;
    }

    public final void getWithdrawalRequireFields() {
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new UserInfoUseCase$getWithdrawalRequireFields$1(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isUserCanWithdrawal(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase$isUserCanWithdrawal$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase$isUserCanWithdrawal$1 r0 = (com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase$isUserCanWithdrawal$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase$isUserCanWithdrawal$1 r0 = new com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase$isUserCanWithdrawal$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase r0 = (com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L47
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository r7 = r6.userInfoRepository
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.isUserCanWithdrawal(r0)
            if (r7 != r1) goto L46
            return r1
        L46:
            r0 = r6
        L47:
            com.softlabs.network.retrofit.ApiResult r7 = (com.softlabs.network.retrofit.ApiResult) r7
            boolean r1 = r7 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r1 == 0) goto L55
            kotlinx.coroutines.flow.MutableStateFlow<com.softlabs.bet20.architecture.features.userInfo.domain.WithdrawalState> r7 = r0.withdrawalState
            com.softlabs.bet20.architecture.features.userInfo.domain.WithdrawalState$Success r0 = com.softlabs.bet20.architecture.features.userInfo.domain.WithdrawalState.Success.INSTANCE
            r7.setValue(r0)
            goto L87
        L55:
            boolean r1 = r7 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r1 == 0) goto L87
            com.softlabs.network.retrofit.ApiResult$Error r7 = (com.softlabs.network.retrofit.ApiResult.Error) r7
            java.lang.Integer r1 = r7.getApiErrorCode()
            r2 = 0
            if (r1 != 0) goto L63
            goto L82
        L63:
            int r1 = r1.intValue()
            r3 = 69
            if (r1 != r3) goto L82
            kotlinx.coroutines.flow.MutableStateFlow<com.softlabs.bet20.architecture.features.userInfo.domain.WithdrawalState> r1 = r0.withdrawalState
            com.softlabs.bet20.architecture.features.userInfo.domain.WithdrawalState$OpenPaymentPermissionDialog r3 = new com.softlabs.bet20.architecture.features.userInfo.domain.WithdrawalState$OpenPaymentPermissionDialog
            com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager r0 = r0.appTranslationsManager
            java.lang.String r7 = r7.getMessage()
            r4 = 0
            r5 = 2
            java.lang.String r7 = com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager.DefaultImpls.translate$default(r0, r7, r4, r5, r2)
            r3.<init>(r7)
            r1.setValue(r3)
            goto L87
        L82:
            com.softlabs.bet20.architecture.features.userInfo.domain.WithdrawalState$Error r7 = new com.softlabs.bet20.architecture.features.userInfo.domain.WithdrawalState$Error
            r7.<init>(r2)
        L87:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase.isUserCanWithdrawal(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void collectResponseFromCanWithdrawal(WithdrawalErrorModel withdrawalErrorModel) {
        if ((withdrawalErrorModel != null ? withdrawalErrorModel.getData() : null) != null) {
            Integer code = withdrawalErrorModel.getCode();
            if (code != null && code.intValue() == 200) {
                this.withdrawalState.setValue(WithdrawalState.Success.INSTANCE);
                return;
            } else if (code != null && code.intValue() == 35) {
                getWithdrawalRequireFields();
                MutableStateFlow<WithdrawalState> mutableStateFlow = this.withdrawalState;
                AppTranslationsManager appTranslationsManager = this.appTranslationsManager;
                String message = withdrawalErrorModel.getData().getMessage();
                if (message == null) {
                    message = "";
                }
                mutableStateFlow.setValue(new WithdrawalState.OpenPaymentPermissionDialog(AppTranslationsManager.DefaultImpls.translate$default(appTranslationsManager, message, false, 2, null)));
                return;
            } else {
                getWithdrawalRequireFields();
                this.withdrawalState.setValue(new WithdrawalState.Error(withdrawalErrorModel.getData().getMessage() != null ? AppTranslationsManager.DefaultImpls.translate$default(this.appTranslationsManager, withdrawalErrorModel.getData().getMessage(), false, 2, null) : null));
                return;
            }
        }
        this.withdrawalState.setValue(new WithdrawalState.Error(null));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object saveUserInfo(com.softlabs.network.model.request.user.SaveRequestBody r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase$saveUserInfo$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase$saveUserInfo$1 r0 = (com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase$saveUserInfo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase$saveUserInfo$1 r0 = new com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase$saveUserInfo$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r5 = r0.L$1
            com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase r5 = (com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase) r5
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase r0 = (com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L32
            goto L55
        L32:
            r5 = move-exception
            goto L7d
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L7b
            r6 = r4
            com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase r6 = (com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase) r6     // Catch: java.lang.Throwable -> L7b
            com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository r6 = r4.userInfoRepository     // Catch: java.lang.Throwable -> L7b
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L7b
            r0.L$1 = r4     // Catch: java.lang.Throwable -> L7b
            r0.label = r3     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r6 = r6.saveUserInfo(r5, r0)     // Catch: java.lang.Throwable -> L7b
            if (r6 != r1) goto L53
            return r1
        L53:
            r5 = r4
            r0 = r5
        L55:
            com.softlabs.network.model.response.BaseApiResponse r6 = (com.softlabs.network.model.response.BaseApiResponse) r6     // Catch: java.lang.Throwable -> L32
            kotlinx.coroutines.flow.MutableStateFlow<com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState> r5 = r5.saveUserInfoFlow     // Catch: java.lang.Throwable -> L32
            java.lang.Integer r6 = r6.getCode()     // Catch: java.lang.Throwable -> L32
            if (r6 != 0) goto L60
            goto L6d
        L60:
            int r6 = r6.intValue()     // Catch: java.lang.Throwable -> L32
            r1 = 200(0xc8, float:2.8E-43)
            if (r6 != r1) goto L6d
            com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState$Success r6 = com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState.Success.INSTANCE     // Catch: java.lang.Throwable -> L32
            com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState r6 = (com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState) r6     // Catch: java.lang.Throwable -> L32
            goto L71
        L6d:
            com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState$DefaultError r6 = com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState.DefaultError.INSTANCE     // Catch: java.lang.Throwable -> L32
            com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState r6 = (com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState) r6     // Catch: java.lang.Throwable -> L32
        L71:
            r5.setValue(r6)     // Catch: java.lang.Throwable -> L32
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L32
            java.lang.Object r5 = kotlin.Result.m7703constructorimpl(r5)     // Catch: java.lang.Throwable -> L32
            goto L87
        L7b:
            r5 = move-exception
            r0 = r4
        L7d:
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m7703constructorimpl(r5)
        L87:
            java.lang.Throwable r5 = kotlin.Result.m7706exceptionOrNullimpl(r5)
            if (r5 == 0) goto L99
            timber.log.Timber$Forest r6 = timber.log.Timber.Forest
            r6.e(r5)
            kotlinx.coroutines.flow.MutableStateFlow<com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState> r5 = r0.saveUserInfoFlow
            com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState$DefaultError r6 = com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState.DefaultError.INSTANCE
            r5.setValue(r6)
        L99:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase.saveUserInfo(com.softlabs.network.model.request.user.SaveRequestBody, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void collectResponseFromSaveUser(SaveUserInfoError response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getData() != null) {
            Integer code = response.getCode();
            if (code != null && code.intValue() == 200) {
                this.saveUserInfoFlow.setValue(SaveUserInfoState.Success.INSTANCE);
                return;
            } else if (code != null && code.intValue() == 400) {
                this.saveUserInfoFlow.setValue(new SaveUserInfoState.ErrorWithFields(translateAllErrors(response.getData())));
                return;
            } else if (code != null && code.intValue() == 403) {
                this.saveUserInfoFlow.setValue(new SaveUserInfoState.ErrorWithMessage(AppTranslationsManager.DefaultImpls.translate$default(this.appTranslationsManager, String.valueOf(response.getMessage()), false, 2, null)));
                return;
            } else if (code != null && code.intValue() == 500) {
                this.saveUserInfoFlow.setValue(SaveUserInfoState.DefaultError.INSTANCE);
                return;
            } else {
                return;
            }
        }
        this.saveUserInfoFlow.setValue(SaveUserInfoState.DefaultError.INSTANCE);
    }

    private final Map<String, String> translateAllErrors(Map<String, String> map) {
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(TuplesKt.to(entry.getKey(), AppTranslationsManager.DefaultImpls.translate$default(this.appTranslationsManager, entry.getValue(), false, 2, null)));
            }
            Map<String, String> map2 = MapsKt.toMap(arrayList);
            if (map2 != null) {
                return map2;
            }
        }
        return MapsKt.emptyMap();
    }
}
