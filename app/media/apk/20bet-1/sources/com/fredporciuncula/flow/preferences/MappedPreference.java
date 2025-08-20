package com.fredporciuncula.flow.preferences;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
/* compiled from: MappedPreferences.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u0003B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011H\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0011\u0010\u0019\u001a\u00020\u0016H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\r\u0010\u001b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u000bJ\b\u0010\u001c\u001a\u00020\u0016H\u0016J\b\u0010\u001d\u001a\u00020\u0016H\u0016J\u0015\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010 J\u0019\u0010!\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00028\u0001H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\"R\u0014\u0010\t\u001a\u00028\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006#"}, d2 = {"Lcom/fredporciuncula/flow/preferences/MappedPreference;", ExifInterface.GPS_DIRECTION_TRUE, "R", "Lcom/fredporciuncula/flow/preferences/Preference;", "preference", "mapper", "Lkotlin/Function1;", "reverse", "(Lcom/fredporciuncula/flow/preferences/Preference;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "defaultValue", "getDefaultValue", "()Ljava/lang/Object;", "key", "", "getKey", "()Ljava/lang/String;", "asCollector", "Lkotlinx/coroutines/flow/FlowCollector;", "asFlow", "Lkotlinx/coroutines/flow/Flow;", "asSyncCollector", "throwOnFailure", "", "delete", "", "deleteAndCommit", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "isNotSet", "isSet", "set", "value", "(Ljava/lang/Object;)V", "setAndCommit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flow-preferences_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class MappedPreference<T, R> implements Preference<R> {
    private final Function1<T, R> mapper;
    private final Preference<T> preference;
    private final Function1<R, T> reverse;

    /* JADX WARN: Multi-variable type inference failed */
    public MappedPreference(Preference<T> preference, Function1<? super T, ? extends R> mapper, Function1<? super R, ? extends T> reverse) {
        Intrinsics.checkNotNullParameter(preference, "preference");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(reverse, "reverse");
        this.preference = preference;
        this.mapper = mapper;
        this.reverse = reverse;
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public String getKey() {
        return this.preference.getKey();
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public R getDefaultValue() {
        return this.mapper.invoke(this.preference.getDefaultValue());
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public R get() {
        return this.mapper.invoke(this.preference.get());
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public void set(R r) {
        this.preference.set(this.reverse.invoke(r));
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public Object setAndCommit(R r, Continuation<? super Boolean> continuation) {
        return this.preference.setAndCommit(this.reverse.invoke(r), continuation);
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public boolean isSet() {
        return this.preference.isSet();
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public boolean isNotSet() {
        return this.preference.isNotSet();
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public void delete() {
        this.preference.delete();
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public Object deleteAndCommit(Continuation<? super Boolean> continuation) {
        return this.preference.deleteAndCommit(continuation);
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public Flow<R> asFlow() {
        final Flow<T> asFlow = this.preference.asFlow();
        return new Flow<R>() { // from class: com.fredporciuncula.flow.preferences.MappedPreference$asFlow$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 8, 0}, xi = 48)
            /* renamed from: com.fredporciuncula.flow.preferences.MappedPreference$asFlow$$inlined$map$1$2  reason: invalid class name */
            /* loaded from: classes4.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ MappedPreference this$0;

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "com.fredporciuncula.flow.preferences.MappedPreference$asFlow$$inlined$map$1$2", f = "MappedPreferences.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                /* renamed from: com.fredporciuncula.flow.preferences.MappedPreference$asFlow$$inlined$map$1$2$1  reason: invalid class name */
                /* loaded from: classes4.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, MappedPreference mappedPreference) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = mappedPreference;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.fredporciuncula.flow.preferences.MappedPreference$asFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r6
                        com.fredporciuncula.flow.preferences.MappedPreference$asFlow$$inlined$map$1$2$1 r0 = (com.fredporciuncula.flow.preferences.MappedPreference$asFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r6 = r0.label
                        int r6 = r6 - r2
                        r0.label = r6
                        goto L19
                    L14:
                        com.fredporciuncula.flow.preferences.MappedPreference$asFlow$$inlined$map$1$2$1 r0 = new com.fredporciuncula.flow.preferences.MappedPreference$asFlow$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L19:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L4d
                    L2a:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L32:
                        kotlin.ResultKt.throwOnFailure(r6)
                        kotlinx.coroutines.flow.FlowCollector r6 = r4.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        com.fredporciuncula.flow.preferences.MappedPreference r2 = r4.this$0
                        kotlin.jvm.functions.Function1 r2 = com.fredporciuncula.flow.preferences.MappedPreference.access$getMapper$p(r2)
                        java.lang.Object r5 = r2.invoke(r5)
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L4d
                        return r1
                    L4d:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.fredporciuncula.flow.preferences.MappedPreference$asFlow$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public FlowCollector<R> asCollector() {
        return new FlowCollector(this) { // from class: com.fredporciuncula.flow.preferences.MappedPreference$asCollector$1
            final /* synthetic */ MappedPreference<T, R> this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = this;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(R r, Continuation<? super Unit> continuation) {
                Preference preference;
                Function1 function1;
                preference = ((MappedPreference) this.this$0).preference;
                FlowCollector<T> asCollector = preference.asCollector();
                function1 = ((MappedPreference) this.this$0).reverse;
                Object emit = asCollector.emit((T) function1.invoke(r), continuation);
                return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
            }
        };
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public FlowCollector<R> asSyncCollector(final boolean z) {
        return new FlowCollector(this) { // from class: com.fredporciuncula.flow.preferences.MappedPreference$asSyncCollector$1
            final /* synthetic */ MappedPreference<T, R> this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = this;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(R r, Continuation<? super Unit> continuation) {
                Preference preference;
                Function1 function1;
                preference = ((MappedPreference) this.this$0).preference;
                FlowCollector<T> asSyncCollector = preference.asSyncCollector(z);
                function1 = ((MappedPreference) this.this$0).reverse;
                Object emit = asSyncCollector.emit((T) function1.invoke(r), continuation);
                return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
            }
        };
    }
}
