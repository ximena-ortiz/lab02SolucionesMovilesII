package com.softlabs.bet20.architecture.features.settings.presentation;

import androidx.compose.foundation.lazy.LazyListState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* compiled from: OddFormatPicker.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.settings.presentation.OddFormatPickerKt$OddFormatPicker$2$1$1", f = "OddFormatPicker.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class OddFormatPickerKt$OddFormatPicker$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $disabledListHeight;
    final /* synthetic */ int $disabledListRowCount;
    final /* synthetic */ float $enabledListHeight;
    final /* synthetic */ int $enabledListRowCount;
    final /* synthetic */ int $firstVisibleItemIndex;
    final /* synthetic */ int $firstVisibleItemScrollOffset;
    final /* synthetic */ LazyListState $lazyDisabledListState;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OddFormatPickerKt$OddFormatPicker$2$1$1(float f, int i, float f2, int i2, int i3, LazyListState lazyListState, int i4, Continuation<? super OddFormatPickerKt$OddFormatPicker$2$1$1> continuation) {
        super(2, continuation);
        this.$disabledListHeight = f;
        this.$disabledListRowCount = i;
        this.$enabledListHeight = f2;
        this.$enabledListRowCount = i2;
        this.$firstVisibleItemScrollOffset = i3;
        this.$lazyDisabledListState = lazyListState;
        this.$firstVisibleItemIndex = i4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OddFormatPickerKt$OddFormatPicker$2$1$1(this.$disabledListHeight, this.$disabledListRowCount, this.$enabledListHeight, this.$enabledListRowCount, this.$firstVisibleItemScrollOffset, this.$lazyDisabledListState, this.$firstVisibleItemIndex, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OddFormatPickerKt$OddFormatPicker$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int i2 = (int) (this.$firstVisibleItemScrollOffset * ((this.$disabledListHeight / this.$disabledListRowCount) / (this.$enabledListHeight / this.$enabledListRowCount)));
            this.label = 1;
            if (this.$lazyDisabledListState.scrollToItem(this.$firstVisibleItemIndex, i2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
