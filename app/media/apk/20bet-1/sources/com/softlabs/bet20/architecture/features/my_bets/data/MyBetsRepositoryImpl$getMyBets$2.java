package com.softlabs.bet20.architecture.features.my_bets.data;

import com.softlabs.network.api.myBets.MyBetsApi;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.MyBetsResponseDataModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* compiled from: MyBetsRemoteRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/MyBetsResponseDataModel;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.my_bets.data.MyBetsRepositoryImpl$getMyBets$2", f = "MyBetsRemoteRepository.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class MyBetsRepositoryImpl$getMyBets$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<MyBetsResponseDataModel>>, Object> {
    final /* synthetic */ int $from;
    final /* synthetic */ String $lang;
    final /* synthetic */ int $limit;
    final /* synthetic */ int $page;
    final /* synthetic */ String $status;
    final /* synthetic */ int $till;
    int label;
    final /* synthetic */ MyBetsRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyBetsRepositoryImpl$getMyBets$2(MyBetsRepositoryImpl myBetsRepositoryImpl, int i, int i2, int i3, int i4, String str, String str2, Continuation<? super MyBetsRepositoryImpl$getMyBets$2> continuation) {
        super(1, continuation);
        this.this$0 = myBetsRepositoryImpl;
        this.$page = i;
        this.$from = i2;
        this.$till = i3;
        this.$limit = i4;
        this.$status = str;
        this.$lang = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MyBetsRepositoryImpl$getMyBets$2(this.this$0, this.$page, this.$from, this.$till, this.$limit, this.$status, this.$lang, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<MyBetsResponseDataModel>> continuation) {
        return ((MyBetsRepositoryImpl$getMyBets$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MyBetsApi myBetsApi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            myBetsApi = this.this$0.api;
            this.label = 1;
            obj = myBetsApi.getMyBets(Boxing.boxInt(this.$page), this.$from, this.$till, this.$limit, this.$status, this.$lang, this);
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
