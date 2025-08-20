package com.softlabs.userinfo.domain.common.data;

import com.softlabs.network.api.userinfo.UserInfoApi;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.common.Countries;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* compiled from: UserRemoteRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/common/Countries;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.userinfo.domain.common.data.CountriesRemoteRepositoryImpl$getCountries$2", f = "UserRemoteRepository.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class CountriesRemoteRepositoryImpl$getCountries$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<Countries>>, Object> {
    int label;
    final /* synthetic */ CountriesRemoteRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountriesRemoteRepositoryImpl$getCountries$2(CountriesRemoteRepositoryImpl countriesRemoteRepositoryImpl, Continuation<? super CountriesRemoteRepositoryImpl$getCountries$2> continuation) {
        super(1, continuation);
        this.this$0 = countriesRemoteRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CountriesRemoteRepositoryImpl$getCountries$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<Countries>> continuation) {
        return ((CountriesRemoteRepositoryImpl$getCountries$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserInfoApi userInfoApi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userInfoApi = this.this$0.api;
            this.label = 1;
            obj = UserInfoApi.DefaultImpls.loadCountries$default(userInfoApi, null, this, 1, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
