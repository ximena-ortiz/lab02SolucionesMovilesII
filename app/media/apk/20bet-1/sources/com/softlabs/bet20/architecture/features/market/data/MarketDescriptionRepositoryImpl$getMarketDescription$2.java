package com.softlabs.bet20.architecture.features.market.data;

import com.softlabs.network.api.market.MarketApi;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.ItemListResponse;
import com.softlabs.network.model.response.market.MarketDescription;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* compiled from: MarketDescriptionRepository.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/ItemListResponse;", "Lcom/softlabs/network/model/response/market/MarketDescription;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.market.data.MarketDescriptionRepositoryImpl$getMarketDescription$2", f = "MarketDescriptionRepository.kt", i = {}, l = {15}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class MarketDescriptionRepositoryImpl$getMarketDescription$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<ItemListResponse<MarketDescription>>>, Object> {
    final /* synthetic */ String $lang;
    int label;
    final /* synthetic */ MarketDescriptionRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarketDescriptionRepositoryImpl$getMarketDescription$2(MarketDescriptionRepositoryImpl marketDescriptionRepositoryImpl, String str, Continuation<? super MarketDescriptionRepositoryImpl$getMarketDescription$2> continuation) {
        super(1, continuation);
        this.this$0 = marketDescriptionRepositoryImpl;
        this.$lang = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MarketDescriptionRepositoryImpl$getMarketDescription$2(this.this$0, this.$lang, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<ItemListResponse<MarketDescription>>> continuation) {
        return ((MarketDescriptionRepositoryImpl$getMarketDescription$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MarketApi marketApi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            marketApi = this.this$0.api;
            this.label = 1;
            obj = marketApi.getMarketDescription(this.$lang, this);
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
