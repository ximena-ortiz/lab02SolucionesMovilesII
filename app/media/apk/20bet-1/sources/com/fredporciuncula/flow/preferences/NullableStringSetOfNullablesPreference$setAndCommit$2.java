package com.fredporciuncula.flow.preferences;

import android.content.SharedPreferences;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NullableStringSetOfNullablesPreference.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.fredporciuncula.flow.preferences.NullableStringSetOfNullablesPreference$setAndCommit$2", f = "NullableStringSetOfNullablesPreference.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class NullableStringSetOfNullablesPreference$setAndCommit$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Set<String> $value;
    int label;
    final /* synthetic */ NullableStringSetOfNullablesPreference this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NullableStringSetOfNullablesPreference$setAndCommit$2(NullableStringSetOfNullablesPreference nullableStringSetOfNullablesPreference, Set<String> set, Continuation<? super NullableStringSetOfNullablesPreference$setAndCommit$2> continuation) {
        super(2, continuation);
        this.this$0 = nullableStringSetOfNullablesPreference;
        this.$value = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NullableStringSetOfNullablesPreference$setAndCommit$2(this.this$0, this.$value, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((NullableStringSetOfNullablesPreference$setAndCommit$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SharedPreferences sharedPreferences;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            sharedPreferences = this.this$0.sharedPreferences;
            return Boxing.boxBoolean(sharedPreferences.edit().putStringSet(this.this$0.getKey(), this.$value).commit());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
