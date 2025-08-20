package com.fredporciuncula.flow.preferences;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlinx.coroutines.flow.FlowCollector;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BasePreference.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class BasePreference$asSyncCollector$1<T> implements FlowCollector {
    final /* synthetic */ boolean $throwOnFailure;
    final /* synthetic */ BasePreference<T> this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePreference$asSyncCollector$1(BasePreference<T> basePreference, boolean z) {
        this.this$0 = basePreference;
        this.$throwOnFailure = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.fredporciuncula.flow.preferences.BasePreference$asSyncCollector$1$emit$1
            if (r0 == 0) goto L14
            r0 = r6
            com.fredporciuncula.flow.preferences.BasePreference$asSyncCollector$1$emit$1 r0 = (com.fredporciuncula.flow.preferences.BasePreference$asSyncCollector$1$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.fredporciuncula.flow.preferences.BasePreference$asSyncCollector$1$emit$1 r0 = new com.fredporciuncula.flow.preferences.BasePreference$asSyncCollector$1$emit$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$1
            java.lang.Object r0 = r0.L$0
            com.fredporciuncula.flow.preferences.BasePreference$asSyncCollector$1 r0 = (com.fredporciuncula.flow.preferences.BasePreference$asSyncCollector$1) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            com.fredporciuncula.flow.preferences.BasePreference<T> r6 = r4.this$0
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r6.setAndCommit(r5, r0)
            if (r6 != r1) goto L4a
            return r1
        L4a:
            r0 = r4
        L4b:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L7f
            boolean r6 = r0.$throwOnFailure
            if (r6 != 0) goto L58
            goto L7f
        L58:
            com.fredporciuncula.flow.preferences.BasePreference$ValueNotPersistedException r6 = new com.fredporciuncula.flow.preferences.BasePreference$ValueNotPersistedException
            com.fredporciuncula.flow.preferences.BasePreference<T> r0 = r0.this$0
            java.lang.String r0 = r0.getKey()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Value ["
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = "] for key ["
            r1.append(r5)
            r1.append(r0)
            java.lang.String r5 = "] failed to be written to persistent storage."
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r6.<init>(r5)
            throw r6
        L7f:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fredporciuncula.flow.preferences.BasePreference$asSyncCollector$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
