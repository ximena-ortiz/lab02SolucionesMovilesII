package com.softlabs.bet20.architecture.features.live.presentation;

import com.softlabs.bet20.architecture.features.live.data.models.LiveSport;
import com.softlabs.bet20.architecture.features.live.domain.LiveUseCase;
import com.softlabs.bet20.architecture.features.preMatch.data.models.Sport;
import com.softlabs.network.model.response.events.EventStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LiveViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.live.presentation.LiveViewModel$getSports$1", f = "LiveViewModel.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LiveViewModel$getSports$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LiveViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveViewModel$getSports$1(LiveViewModel liveViewModel, Continuation<? super LiveViewModel$getSports$1> continuation) {
        super(2, continuation);
        this.this$0 = liveViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveViewModel$getSports$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LiveViewModel$getSports$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LiveUseCase liveUseCase;
        Sport sport;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            liveUseCase = this.this$0.liveUseCase;
            this.label = 1;
            obj = liveUseCase.getLiveSport(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        LiveSport liveSport = (LiveSport) obj;
        this.this$0.getData().postValue(liveSport);
        this.this$0.setSportListIsLoaded(true);
        List<Sport> filteredSportList = liveSport.getFilteredSportList();
        long id = (filteredSportList == null || (sport = (Sport) CollectionsKt.firstOrNull((List<? extends Object>) filteredSportList)) == null) ? 1L : sport.getId();
        if (this.this$0.getSportId() != id) {
            this.this$0.setSportId(id);
            this.this$0.getEvent(EventStatus.ONLINE, true);
        }
        return Unit.INSTANCE;
    }
}
