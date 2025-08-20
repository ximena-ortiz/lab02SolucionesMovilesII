package com.fredporciuncula.flow.preferences;

import android.content.SharedPreferences;
import androidx.exifinterface.media.ExifInterface;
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
/* compiled from: NullableObjectPreference.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.fredporciuncula.flow.preferences.NullableObjectPreference$setAndCommit$2", f = "NullableObjectPreference.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class NullableObjectPreference$setAndCommit$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ T $value;
    int label;
    final /* synthetic */ NullableObjectPreference<T> this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NullableObjectPreference$setAndCommit$2(NullableObjectPreference<T> nullableObjectPreference, T t, Continuation<? super NullableObjectPreference$setAndCommit$2> continuation) {
        super(2, continuation);
        this.this$0 = nullableObjectPreference;
        this.$value = t;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NullableObjectPreference$setAndCommit$2(this.this$0, this.$value, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((NullableObjectPreference$setAndCommit$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SharedPreferences sharedPreferences;
        NullableSerializer nullableSerializer;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            sharedPreferences = ((NullableObjectPreference) this.this$0).sharedPreferences;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String key = this.this$0.getKey();
            nullableSerializer = ((NullableObjectPreference) this.this$0).serializer;
            return Boxing.boxBoolean(edit.putString(key, nullableSerializer.serialize(this.$value)).commit());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
