package com.softlabs.bet20.architecture.features.userInfo.data;

import com.softlabs.network.api.user_settings.UserSettingsApi;
import com.softlabs.network.model.response.BaseApiResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* compiled from: UserInfoRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepositoryImpl$saveUserOddFormat$2", f = "UserInfoRepository.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class UserInfoRepositoryImpl$saveUserOddFormat$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<Object>>, Object> {
    final /* synthetic */ int $oddsFormat;
    int label;
    final /* synthetic */ UserInfoRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoRepositoryImpl$saveUserOddFormat$2(UserInfoRepositoryImpl userInfoRepositoryImpl, int i, Continuation<? super UserInfoRepositoryImpl$saveUserOddFormat$2> continuation) {
        super(1, continuation);
        this.this$0 = userInfoRepositoryImpl;
        this.$oddsFormat = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UserInfoRepositoryImpl$saveUserOddFormat$2(this.this$0, this.$oddsFormat, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<Object>> continuation) {
        return ((UserInfoRepositoryImpl$saveUserOddFormat$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserSettingsApi userSettingsApi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        userSettingsApi = this.this$0.userSettingsApi;
        this.label = 1;
        Object saveUserPreferences$default = UserSettingsApi.DefaultImpls.saveUserPreferences$default(userSettingsApi, Boxing.boxInt(this.$oddsFormat), null, null, null, null, null, null, null, this, 254, null);
        return saveUserPreferences$default == coroutine_suspended ? coroutine_suspended : saveUserPreferences$default;
    }
}
