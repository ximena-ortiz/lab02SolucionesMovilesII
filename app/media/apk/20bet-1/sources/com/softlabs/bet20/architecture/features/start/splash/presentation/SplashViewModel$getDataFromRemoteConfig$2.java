package com.softlabs.bet20.architecture.features.start.splash.presentation;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.ktx.Firebase;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.ktx.RemoteConfigKt;
import com.google.gson.Gson;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.core.view.utils.NetworkUtil;
import com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl;
import com.softlabs.bet20.architecture.features.start.splash.data.UpdateAppPackage;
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
import kotlinx.coroutines.flow.FlowCollector;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SplashViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$getDataFromRemoteConfig$2", f = "SplashViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SplashViewModel$getDataFromRemoteConfig$2 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SplashViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashViewModel$getDataFromRemoteConfig$2(SplashViewModel splashViewModel, Continuation<? super SplashViewModel$getDataFromRemoteConfig$2> continuation) {
        super(2, continuation);
        this.this$0 = splashViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SplashViewModel$getDataFromRemoteConfig$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
        return ((SplashViewModel$getDataFromRemoteConfig$2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResourceProvider resourceProvider;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        NetworkUtil networkUtil = NetworkUtil.INSTANCE;
        resourceProvider = this.this$0.resourceProvider;
        if (networkUtil.isInternetAvailable(resourceProvider.getContext())) {
            final FirebaseRemoteConfig remoteConfig = RemoteConfigKt.getRemoteConfig(Firebase.INSTANCE);
            Task<Boolean> fetchAndActivate = remoteConfig.fetchAndActivate();
            final SplashViewModel splashViewModel = this.this$0;
            final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$getDataFromRemoteConfig$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke2(bool);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(Boolean bool) {
                    Gson gson;
                    String string = FirebaseRemoteConfig.this.getString("FORCE_UPDATE_NEW_PACKAGE");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    SplashViewModel splashViewModel2 = splashViewModel;
                    gson = splashViewModel2.gson;
                    splashViewModel2.setUpdatePackageRequired((UpdateAppPackage) gson.fromJson(string, (Class<Object>) UpdateAppPackage.class));
                }
            };
            Task<Boolean> addOnSuccessListener = fetchAndActivate.addOnSuccessListener(new OnSuccessListener() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$getDataFromRemoteConfig$2$$ExternalSyntheticLambda0
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj2) {
                    Function1.this.invoke(obj2);
                }
            });
            final SplashViewModel splashViewModel2 = this.this$0;
            addOnSuccessListener.addOnCompleteListener(new OnCompleteListener() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$getDataFromRemoteConfig$2$$ExternalSyntheticLambda1
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    SplashViewModel$getDataFromRemoteConfig$2.invokeSuspend$lambda$1(SplashViewModel.this, task);
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalAccessError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(SplashViewModel splashViewModel, Task task) {
        if (task.isSuccessful()) {
            EnvironmentControl.Companion.updateUrls();
            splashViewModel.launchInitialLoad();
            return;
        }
        splashViewModel.getErrorMessageFlow().tryEmit(new ErrorMessageResourceType.Message(String.valueOf(task.getException())));
    }
}
