package com.softlabs.bet20.architecture.features.casino.presentation.fragments;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.common.base.PlaceHoldersUIData;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoGameViewModel;
import com.softlabs.bet20.databinding.ActivityGameBinding;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GameActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/utlis/ErrorMessageResourceType;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.fragments.GameActivity$observe$2", f = "GameActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class GameActivity$observe$2 extends SuspendLambda implements Function2<ErrorMessageResourceType, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GameActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameActivity$observe$2(GameActivity gameActivity, Continuation<? super GameActivity$observe$2> continuation) {
        super(2, continuation);
        this.this$0 = gameActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GameActivity$observe$2 gameActivity$observe$2 = new GameActivity$observe$2(this.this$0, continuation);
        gameActivity$observe$2.L$0 = obj;
        return gameActivity$observe$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrorMessageResourceType errorMessageResourceType, Continuation<? super Unit> continuation) {
        return ((GameActivity$observe$2) create(errorMessageResourceType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActivityGameBinding activityGameBinding;
        ActivityGameBinding activityGameBinding2;
        ActivityGameBinding activityGameBinding3;
        ActivityGameBinding activityGameBinding4;
        ActivityGameBinding activityGameBinding5;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ErrorMessageResourceType errorMessageResourceType = (ErrorMessageResourceType) this.L$0;
            activityGameBinding = this.this$0.binding;
            ActivityGameBinding activityGameBinding6 = null;
            if (activityGameBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityGameBinding = null;
            }
            activityGameBinding.progressBar.setVisibility(8);
            activityGameBinding2 = this.this$0.binding;
            if (activityGameBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityGameBinding2 = null;
            }
            activityGameBinding2.placeHolder.setVisibility(0);
            String text = errorMessageResourceType.getText();
            if (Intrinsics.areEqual(text, "4")) {
                PlaceHoldersUIData placeHoldersUIData = PlaceHoldersUIData.ACCOUNT_SUSPENDED_PLACEHOLDER;
                Integer boxInt = Boxing.boxInt(R.string.support);
                final GameActivity gameActivity = this.this$0;
                Integer boxInt2 = Boxing.boxInt(R.string.close);
                final GameActivity gameActivity2 = this.this$0;
                PlaceHolderModel placeHolderModel = new PlaceHolderModel(placeHoldersUIData, null, boxInt, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.GameActivity$observe$2$model$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        GameActivity.this.setResult(GlobalKt.RESULT_OPEN_SUPPORT);
                        GameActivity.this.finish();
                    }
                }, boxInt2, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.GameActivity$observe$2$model$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        GameActivity.this.finish();
                    }
                }, 2, null);
                activityGameBinding5 = this.this$0.binding;
                if (activityGameBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityGameBinding6 = activityGameBinding5;
                }
                activityGameBinding6.placeHolder.setData(placeHolderModel);
            } else if (Intrinsics.areEqual(text, "2")) {
                PlaceHoldersUIData placeHoldersUIData2 = PlaceHoldersUIData.ACCOUNT_COOLING_OFF_PLACEHOLDER;
                Integer boxInt3 = Boxing.boxInt(R.string.support);
                final GameActivity gameActivity3 = this.this$0;
                Integer boxInt4 = Boxing.boxInt(R.string.close);
                final GameActivity gameActivity4 = this.this$0;
                PlaceHolderModel placeHolderModel2 = new PlaceHolderModel(placeHoldersUIData2, null, boxInt3, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.GameActivity$observe$2$model$3
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        GameActivity.this.setResult(GlobalKt.RESULT_OPEN_SUPPORT);
                        GameActivity.this.finish();
                    }
                }, boxInt4, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.GameActivity$observe$2$model$4
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        GameActivity.this.finish();
                    }
                }, 2, null);
                activityGameBinding4 = this.this$0.binding;
                if (activityGameBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityGameBinding6 = activityGameBinding4;
                }
                activityGameBinding6.placeHolder.setData(placeHolderModel2);
            } else {
                PlaceHoldersUIData placeHoldersUIData3 = PlaceHoldersUIData.DEFAULT_ERROR_PLACEHOLDER;
                Integer boxInt5 = Boxing.boxInt(R.string.tryAgain);
                final GameActivity gameActivity5 = this.this$0;
                Integer boxInt6 = Boxing.boxInt(R.string.close);
                final GameActivity gameActivity6 = this.this$0;
                PlaceHolderModel placeHolderModel3 = new PlaceHolderModel(placeHoldersUIData3, null, boxInt5, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.GameActivity$observe$2$model$5
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        CasinoGameViewModel viewModel;
                        String stringExtra = GameActivity.this.getIntent().getStringExtra("identifier");
                        viewModel = GameActivity.this.getViewModel();
                        viewModel.startGameSession(stringExtra);
                    }
                }, boxInt6, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.GameActivity$observe$2$model$6
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        GameActivity.this.finish();
                    }
                }, 2, null);
                activityGameBinding3 = this.this$0.binding;
                if (activityGameBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityGameBinding6 = activityGameBinding3;
                }
                activityGameBinding6.placeHolder.setData(placeHolderModel3);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
