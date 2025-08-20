package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import com.softlabs.bet20.architecture.features.casino.data.models.GamesPaginatedData;
import com.softlabs.bet20.architecture.features.casino.domain.GetCasinoGamesPaginatedUseCase;
import com.softlabs.network.model.response.casino.CasinoGame;
import com.softlabs.network.model.response.casino.CasinoGamesResponse;
import com.softlabs.network.model.response.casino.CasinoPagination;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import timber.log.Timber;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CasinoCategoryViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoryViewModel$loadGames$1", f = "CasinoCategoryViewModel.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CasinoCategoryViewModel$loadGames$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $devId;
    final /* synthetic */ Integer $isLive;
    final /* synthetic */ boolean $reload;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CasinoCategoryViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoCategoryViewModel$loadGames$1(CasinoCategoryViewModel casinoCategoryViewModel, boolean z, String str, Integer num, Continuation<? super CasinoCategoryViewModel$loadGames$1> continuation) {
        super(2, continuation);
        this.this$0 = casinoCategoryViewModel;
        this.$reload = z;
        this.$devId = str;
        this.$isLive = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CasinoCategoryViewModel$loadGames$1 casinoCategoryViewModel$loadGames$1 = new CasinoCategoryViewModel$loadGames$1(this.this$0, this.$reload, this.$devId, this.$isLive, continuation);
        casinoCategoryViewModel$loadGames$1.L$0 = obj;
        return casinoCategoryViewModel$loadGames$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CasinoCategoryViewModel$loadGames$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m7703constructorimpl;
        Long l;
        int i;
        List<CasinoGame> value;
        Integer num;
        String str;
        GetCasinoGamesPaginatedUseCase getCasinoGamesPaginatedUseCase;
        CasinoCategoryViewModel casinoCategoryViewModel;
        CasinoPagination pagination;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                l = this.this$0.categoryId;
                i = this.this$0.page;
                if (this.$reload || (value = this.this$0.getGames().getValue()) == null) {
                    value = CollectionsKt.emptyList();
                }
                List<CasinoGame> list = value;
                num = this.this$0.providerId;
                str = this.this$0.searchString;
                GamesPaginatedData gamesPaginatedData = new GamesPaginatedData(l, this.$devId, i, list, num, str, this.$isLive);
                CasinoCategoryViewModel casinoCategoryViewModel2 = this.this$0;
                Result.Companion companion = Result.Companion;
                getCasinoGamesPaginatedUseCase = casinoCategoryViewModel2.getGamesPaginatedUseCase;
                this.L$0 = casinoCategoryViewModel2;
                this.label = 1;
                obj = getCasinoGamesPaginatedUseCase.execute(gamesPaginatedData, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                casinoCategoryViewModel = casinoCategoryViewModel2;
            } else if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                casinoCategoryViewModel = (CasinoCategoryViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            CasinoGamesResponse casinoGamesResponse = (CasinoGamesResponse) obj;
            if (casinoGamesResponse != null && (pagination = casinoGamesResponse.getPagination()) != null) {
                casinoCategoryViewModel.totalPages = pagination.getTotalPages();
            }
            casinoCategoryViewModel.getGames().postValue(casinoGamesResponse != null ? casinoGamesResponse.getGames() : null);
            m7703constructorimpl = Result.m7703constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m7703constructorimpl = Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        CasinoCategoryViewModel casinoCategoryViewModel3 = this.this$0;
        Throwable m7706exceptionOrNullimpl = Result.m7706exceptionOrNullimpl(m7703constructorimpl);
        if (m7706exceptionOrNullimpl != null) {
            Timber.Forest.e(m7706exceptionOrNullimpl);
            casinoCategoryViewModel3.getGames().postValue(null);
        }
        return Unit.INSTANCE;
    }
}
