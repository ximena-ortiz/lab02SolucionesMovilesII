package androidx.constraintlayout.compose;

import androidx.compose.animation.core.Animatable;
import androidx.constraintlayout.compose.MotionAnimationCommand;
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
import kotlinx.coroutines.channels.Channel;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MotionLayoutState.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "androidx.constraintlayout.compose.MotionLayoutStateImpl$channel$1$1", f = "MotionLayoutState.kt", i = {0}, l = {118}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class MotionLayoutStateImpl$channel$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Channel<MotionAnimationCommand> $it;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MotionLayoutStateImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotionLayoutStateImpl$channel$1$1(Channel<MotionAnimationCommand> channel, MotionLayoutStateImpl motionLayoutStateImpl, Continuation<? super MotionLayoutStateImpl$channel$1$1> continuation) {
        super(2, continuation);
        this.$it = channel;
        this.this$0 = motionLayoutStateImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionLayoutStateImpl$channel$1$1 motionLayoutStateImpl$channel$1$1 = new MotionLayoutStateImpl$channel$1$1(this.$it, this.this$0, continuation);
        motionLayoutStateImpl$channel$1$1.L$0 = obj;
        return motionLayoutStateImpl$channel$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionLayoutStateImpl$channel$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0041 -> B:15:0x0045). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 1
            if (r1 == 0) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r1 = r10.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r11)
            r9 = r1
            r1 = r0
            r0 = r10
            goto L45
        L16:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1e:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.CoroutineScope r11 = (kotlinx.coroutines.CoroutineScope) r11
            r1 = r11
            r11 = r10
        L27:
            kotlin.coroutines.CoroutineContext r3 = r1.getCoroutineContext()
            boolean r3 = kotlinx.coroutines.JobKt.isActive(r3)
            if (r3 == 0) goto L5e
            kotlinx.coroutines.channels.Channel<androidx.constraintlayout.compose.MotionAnimationCommand> r3 = r11.$it
            r4 = r11
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r11.L$0 = r1
            r11.label = r2
            java.lang.Object r3 = r3.receive(r4)
            if (r3 != r0) goto L41
            return r0
        L41:
            r9 = r1
            r1 = r0
            r0 = r11
            r11 = r3
        L45:
            androidx.constraintlayout.compose.MotionAnimationCommand r11 = (androidx.constraintlayout.compose.MotionAnimationCommand) r11
            r4 = 0
            r5 = 0
            androidx.constraintlayout.compose.MotionLayoutStateImpl$channel$1$1$1 r3 = new androidx.constraintlayout.compose.MotionLayoutStateImpl$channel$1$1$1
            androidx.constraintlayout.compose.MotionLayoutStateImpl r6 = r0.this$0
            r7 = 0
            r3.<init>(r11, r6, r7)
            r6 = r3
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r3 = r9
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            r11 = r0
            r0 = r1
            r1 = r9
            goto L27
        L5e:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.compose.MotionLayoutStateImpl$channel$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MotionLayoutState.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "androidx.constraintlayout.compose.MotionLayoutStateImpl$channel$1$1$1", f = "MotionLayoutState.kt", i = {}, l = {126, Opcodes.IINC}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.constraintlayout.compose.MotionLayoutStateImpl$channel$1$1$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionAnimationCommand $stateCommand;
        int label;
        final /* synthetic */ MotionLayoutStateImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MotionAnimationCommand motionAnimationCommand, MotionLayoutStateImpl motionLayoutStateImpl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$stateCommand = motionAnimationCommand;
            this.this$0 = motionLayoutStateImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$stateCommand, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Animatable animatable;
            Animatable animatable2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MotionAnimationCommand motionAnimationCommand = this.$stateCommand;
                if (motionAnimationCommand instanceof MotionAnimationCommand.Animate) {
                    animatable2 = this.this$0.animatableProgress;
                    this.label = 1;
                    if (Animatable.animateTo$default(animatable2, Boxing.boxFloat(((MotionAnimationCommand.Animate) this.$stateCommand).getNewProgress()), ((MotionAnimationCommand.Animate) this.$stateCommand).getAnimationSpec(), null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (motionAnimationCommand instanceof MotionAnimationCommand.Snap) {
                    animatable = this.this$0.animatableProgress;
                    this.label = 2;
                    if (animatable.snapTo(Boxing.boxFloat(((MotionAnimationCommand.Snap) this.$stateCommand).getNewProgress()), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1 || i == 2) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }
}
