package com.softlabs.bet20.architecture.features.userInfo.presentation.view;

import com.softlabs.bet20.architecture.features.userInfo.data.model.UserInfoFieldModel;
import com.softlabs.bet20.databinding.FieldUserInfoBinding;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserInfoFieldView.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.userInfo.presentation.view.UserInfoFieldView$setData$2", f = "UserInfoFieldView.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class UserInfoFieldView$setData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ UserInfoFieldModel.UsualField $data;
    int label;
    final /* synthetic */ UserInfoFieldView this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoFieldView$setData$2(UserInfoFieldView userInfoFieldView, UserInfoFieldModel.UsualField usualField, Continuation<? super UserInfoFieldView$setData$2> continuation) {
        super(2, continuation);
        this.this$0 = userInfoFieldView;
        this.$data = usualField;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserInfoFieldView$setData$2(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserInfoFieldView$setData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FieldUserInfoBinding fieldUserInfoBinding;
        FieldUserInfoBinding fieldUserInfoBinding2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        fieldUserInfoBinding = this.this$0.binding;
        fieldUserInfoBinding.inputLayout.setHint(this.$data.getHint());
        fieldUserInfoBinding2 = this.this$0.binding;
        fieldUserInfoBinding2.inputText.setText(this.$data.getText());
        return Unit.INSTANCE;
    }
}
