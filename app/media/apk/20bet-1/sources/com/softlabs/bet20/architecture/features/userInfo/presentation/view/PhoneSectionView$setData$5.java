package com.softlabs.bet20.architecture.features.userInfo.presentation.view;

import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.start.registration.data.models.PhoneData;
import com.softlabs.bet20.databinding.ItemUserInfoPhoneBinding;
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
/* compiled from: PhoneSectionView.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.userInfo.presentation.view.PhoneSectionView$setData$5", f = "PhoneSectionView.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PhoneSectionView$setData$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PhoneData $data;
    int label;
    final /* synthetic */ PhoneSectionView this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneSectionView$setData$5(PhoneSectionView phoneSectionView, PhoneData phoneData, Continuation<? super PhoneSectionView$setData$5> continuation) {
        super(2, continuation);
        this.this$0 = phoneSectionView;
        this.$data = phoneData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhoneSectionView$setData$5(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PhoneSectionView$setData$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ItemUserInfoPhoneBinding itemUserInfoPhoneBinding;
        ItemUserInfoPhoneBinding itemUserInfoPhoneBinding2;
        ItemUserInfoPhoneBinding itemUserInfoPhoneBinding3;
        ItemUserInfoPhoneBinding itemUserInfoPhoneBinding4;
        ItemUserInfoPhoneBinding itemUserInfoPhoneBinding5;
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
        itemUserInfoPhoneBinding = this.this$0.binding;
        itemUserInfoPhoneBinding.phoneView.inputText.setText(this.$data.getPhone());
        itemUserInfoPhoneBinding2 = this.this$0.binding;
        itemUserInfoPhoneBinding2.smsView.inputLayout.setHint(R.string.smsCode);
        itemUserInfoPhoneBinding3 = this.this$0.binding;
        itemUserInfoPhoneBinding3.smsView.inputText.setInputType(2);
        itemUserInfoPhoneBinding4 = this.this$0.binding;
        itemUserInfoPhoneBinding4.phoneView.inputLayout.setHint(R.string.phoneNumber);
        itemUserInfoPhoneBinding5 = this.this$0.binding;
        itemUserInfoPhoneBinding5.phoneView.inputText.setInputType(3);
        return Unit.INSTANCE;
    }
}
