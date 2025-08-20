package com.softlabs.bet20.architecture.features.home.presentation;

import com.softlabs.bet20.architecture.features.settings.domain.LoadUserRemotePreferencesUseCase;
import com.softlabs.network.model.response.userSettings.UserRemotePreferences;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$updateRemotePreferences$1", f = "HomeViewModel.kt", i = {}, l = {428, 335}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HomeViewModel$updateRemotePreferences$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$updateRemotePreferences$1(HomeViewModel homeViewModel, Continuation<? super HomeViewModel$updateRemotePreferences$1> continuation) {
        super(2, continuation);
        this.this$0 = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HomeViewModel$updateRemotePreferences$1 homeViewModel$updateRemotePreferences$1 = new HomeViewModel$updateRemotePreferences$1(this.this$0, continuation);
        homeViewModel$updateRemotePreferences$1.L$0 = obj;
        return homeViewModel$updateRemotePreferences$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeViewModel$updateRemotePreferences$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m7703constructorimpl;
        UserRemotePreferences userRemotePreferences;
        LoadUserRemotePreferencesUseCase loadUserRemotePreferencesUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.Companion;
            m7703constructorimpl = Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            HomeViewModel homeViewModel = this.this$0;
            Result.Companion companion2 = Result.Companion;
            loadUserRemotePreferencesUseCase = homeViewModel.loadUserRemotePreferencesUseCase;
            Unit unit = Unit.INSTANCE;
            this.label = 1;
            obj = loadUserRemotePreferencesUseCase.execute(unit, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        m7703constructorimpl = Result.m7703constructorimpl((UserRemotePreferences) obj);
        HomeViewModel homeViewModel2 = this.this$0;
        if (Result.m7710isSuccessimpl(m7703constructorimpl) && (userRemotePreferences = (UserRemotePreferences) m7703constructorimpl) != null) {
            this.L$0 = m7703constructorimpl;
            this.label = 2;
            if (BuildersKt.withContext(Dispatchers.getMain(), new HomeViewModel$updateRemotePreferences$1$2$1(homeViewModel2, userRemotePreferences, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
