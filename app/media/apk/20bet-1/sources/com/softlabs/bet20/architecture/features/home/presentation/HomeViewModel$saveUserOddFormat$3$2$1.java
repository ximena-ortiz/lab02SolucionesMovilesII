package com.softlabs.bet20.architecture.features.home.presentation;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.core.domain.enums.OddsFormatType;
import com.softlabs.network.model.response.userSettings.UserRemotePreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$saveUserOddFormat$3$2$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class HomeViewModel$saveUserOddFormat$3$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OddsFormatType $it;
    int label;
    final /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$saveUserOddFormat$3$2$1(HomeViewModel homeViewModel, OddsFormatType oddsFormatType, Continuation<? super HomeViewModel$saveUserOddFormat$3$2$1> continuation) {
        super(2, continuation);
        this.this$0 = homeViewModel;
        this.$it = oddsFormatType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$saveUserOddFormat$3$2$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeViewModel$saveUserOddFormat$3$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutableLiveData<UserRemotePreferences> settings = this.this$0.getSettings();
        UserRemotePreferences value = this.this$0.getSettings().getValue();
        settings.setValue(value != null ? value.copy((r26 & 1) != 0 ? value.changeLive : 0, (r26 & 2) != 0 ? value.displayBalance : 0, (r26 & 4) != 0 ? value.emailMarketingAllowed : 0, (r26 & 8) != 0 ? value.hashCode : null, (r26 & 16) != 0 ? value.madeBet : false, (r26 & 32) != 0 ? value.oddIndication : 0, (r26 & 64) != 0 ? value.oddsFormat : this.$it, (r26 & 128) != 0 ? value.phoneMarketingAllowed : 0, (r26 & 256) != 0 ? value.qrCodeUrl : null, (r26 & 512) != 0 ? value.tfa : 0, (r26 & 1024) != 0 ? value.timeFormat : 0, (r26 & 2048) != 0 ? value.timezone : null) : null);
        return Unit.INSTANCE;
    }
}
