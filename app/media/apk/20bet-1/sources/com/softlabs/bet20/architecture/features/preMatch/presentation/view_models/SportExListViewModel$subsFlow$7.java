package com.softlabs.bet20.architecture.features.preMatch.presentation.view_models;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.features.preMatch.data.models.SportLeague;
import com.softlabs.bet20.architecture.features.preMatch.domain.data.TopLeagueDomainModel;
import com.softlabs.bet20.architecture.features.preMatch.presentation.data.TopLeaguePresentationModel;
import com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SportExListViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/domain/data/TopLeagueDomainModel;", "topLeagueDomainModel", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$subsFlow$7", f = "SportExListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SportExListViewModel$subsFlow$7 extends SuspendLambda implements Function2<TopLeagueDomainModel, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SportExListViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportExListViewModel$subsFlow$7(SportExListViewModel sportExListViewModel, Continuation<? super SportExListViewModel$subsFlow$7> continuation) {
        super(2, continuation);
        this.this$0 = sportExListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SportExListViewModel$subsFlow$7 sportExListViewModel$subsFlow$7 = new SportExListViewModel$subsFlow$7(this.this$0, continuation);
        sportExListViewModel$subsFlow$7.L$0 = obj;
        return sportExListViewModel$subsFlow$7;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(TopLeagueDomainModel topLeagueDomainModel, Continuation<? super Unit> continuation) {
        return ((SportExListViewModel$subsFlow$7) create(topLeagueDomainModel, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TopLeagueDomainModel topLeagueDomainModel = (TopLeagueDomainModel) this.L$0;
        if (topLeagueDomainModel != null) {
            MutableLiveData<TopLeaguePresentationModel> dataTopLeagueLiveData = this.this$0.getDataTopLeagueLiveData();
            List<SportLeague> topLeagueList = topLeagueDomainModel.getTopLeagueList();
            final SportExListViewModel sportExListViewModel = this.this$0;
            dataTopLeagueLiveData.postValue(new TopLeaguePresentationModel(topLeagueList, new Function1<SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel$subsFlow$7.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague navToEventsFragmentFromTopLeague) {
                    invoke2(navToEventsFragmentFromTopLeague);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    SportExListViewModel.this.getNavigationLiveData().setValue(it);
                }
            }, topLeagueDomainModel.getScreenState()));
        }
        return Unit.INSTANCE;
    }
}
