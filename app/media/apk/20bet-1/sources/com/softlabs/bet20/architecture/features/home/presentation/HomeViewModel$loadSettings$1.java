package com.softlabs.bet20.architecture.features.home.presentation;

import com.fredporciuncula.flow.preferences.Preference;
import com.softlabs.bet20.architecture.features.settings.domain.GetRemotePreferencesUseCase;
import com.softlabs.core.domain.enums.OddsFormatType;
import com.softlabs.network.model.response.userSettings.UserRemotePreferences;
import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$loadSettings$1", f = "HomeViewModel.kt", i = {}, l = {428}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HomeViewModel$loadSettings$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$loadSettings$1(HomeViewModel homeViewModel, Continuation<? super HomeViewModel$loadSettings$1> continuation) {
        super(2, continuation);
        this.this$0 = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$loadSettings$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeViewModel$loadSettings$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GetRemotePreferencesUseCase getRemotePreferencesUseCase;
        AppPrefs appPrefs;
        OddsFormatType oddsFormatType;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            getRemotePreferencesUseCase = this.this$0.getRemotePreferencesUseCase;
            this.label = 1;
            obj = getRemotePreferencesUseCase.execute(Unit.INSTANCE, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        UserRemotePreferences userRemotePreferences = (UserRemotePreferences) obj;
        appPrefs = this.this$0.appPrefs;
        Preference<OddsFormatType> oddsFormat = appPrefs.getOddsFormat();
        if (userRemotePreferences == null || (oddsFormatType = userRemotePreferences.getOddsFormat()) == null) {
            oddsFormatType = OddsFormatType.ODDS_FORMAT_DECIMAL;
        }
        oddsFormat.set(oddsFormatType);
        if (userRemotePreferences != null) {
            this.this$0.getSettings().postValue(userRemotePreferences);
        }
        return Unit.INSTANCE;
    }
}
