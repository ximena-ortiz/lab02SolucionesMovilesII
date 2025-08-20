package com.softlabs.bet20.architecture.features.userInfo.domain;

import com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository;
import com.softlabs.bet20.architecture.features.userInfo.domain.WithdrawalFieldsState;
import com.softlabs.network.model.response.userSettings.UserInfoModel;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserInfoUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase$getWithdrawalRequireFields$1", f = "UserInfoUseCase.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class UserInfoUseCase$getWithdrawalRequireFields$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ UserInfoUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoUseCase$getWithdrawalRequireFields$1(UserInfoUseCase userInfoUseCase, Continuation<? super UserInfoUseCase$getWithdrawalRequireFields$1> continuation) {
        super(2, continuation);
        this.this$0 = userInfoUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserInfoUseCase$getWithdrawalRequireFields$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserInfoUseCase$getWithdrawalRequireFields$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserInfoRepository userInfoRepository;
        MutableStateFlow<WithdrawalFieldsState> mutableStateFlow;
        WithdrawalFieldsState.Error error;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<WithdrawalFieldsState> withdrawalFieldsFlow = this.this$0.getWithdrawalFieldsFlow();
            userInfoRepository = this.this$0.userInfoRepository;
            this.L$0 = withdrawalFieldsFlow;
            this.label = 1;
            Object withdrawalRequireFields = userInfoRepository.getWithdrawalRequireFields(this);
            if (withdrawalRequireFields == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableStateFlow = withdrawalFieldsFlow;
            obj = withdrawalRequireFields;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            mutableStateFlow = (MutableStateFlow) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ApiResult apiResult = (ApiResult) obj;
        if (apiResult instanceof ApiResult.Success) {
            ApiResult.Success success = (ApiResult.Success) apiResult;
            this.this$0.getUserInfoFields().setValue(success.getValue());
            error = new WithdrawalFieldsState.Success((UserInfoModel) success.getValue());
        } else if (apiResult instanceof ApiResult.Error) {
            error = WithdrawalFieldsState.Error.INSTANCE;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        mutableStateFlow.setValue(error);
        return Unit.INSTANCE;
    }
}
