package com.softlabs.bet20.architecture.features.fullLeague.data;

import com.softlabs.network.api.full_league.FullLeagueApi;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.full_league.FullLeagueDataModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullLeagueRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/full_league/FullLeagueDataModel;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepository$getOutright$2", f = "FullLeagueRepository.kt", i = {}, l = {20}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FullLeagueRepository$getOutright$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<FullLeagueDataModel>>, Object> {
    final /* synthetic */ String $lang;
    final /* synthetic */ long $leagueId;
    int label;
    final /* synthetic */ FullLeagueRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullLeagueRepository$getOutright$2(FullLeagueRepository fullLeagueRepository, long j, String str, Continuation<? super FullLeagueRepository$getOutright$2> continuation) {
        super(1, continuation);
        this.this$0 = fullLeagueRepository;
        this.$leagueId = j;
        this.$lang = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FullLeagueRepository$getOutright$2(this.this$0, this.$leagueId, this.$lang, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<FullLeagueDataModel>> continuation) {
        return ((FullLeagueRepository$getOutright$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FullLeagueApi fullLeagueApi;
        List<String> list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            fullLeagueApi = this.this$0.api;
            long j = this.$leagueId;
            list = this.this$0.relationListFull;
            this.label = 1;
            obj = fullLeagueApi.getOutright(j, list, this.$lang, this);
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
