package com.softlabs.bet20.architecture.features.configuration.data;

import androidx.exifinterface.media.ExifInterface;
import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import com.softlabs.bet20.architecture.features.configuration.domain.LoadLoginConfigurationUseCase;
import com.softlabs.core.domain.OperationStatus;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: LoginConfigurationManagerImpl.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/features/configuration/data/LoginConfigurationManagerImpl;", "Lcom/softlabs/bet20/architecture/features/configuration/data/LoginConfigurationManager;", "loadLoginConfigurationUseCase", "Lcom/softlabs/bet20/architecture/features/configuration/domain/LoadLoginConfigurationUseCase;", "(Lcom/softlabs/bet20/architecture/features/configuration/domain/LoadLoginConfigurationUseCase;)V", "_loginConfigurationFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/configuration/data/model/LoginConfigurationModel;", "loginConfigurationFlow", "Lkotlinx/coroutines/flow/Flow;", "getLoginConfigurationFlow", "()Lkotlinx/coroutines/flow/Flow;", "transformLoginConfiguration", "", Device.JsonKeys.MODEL, "(Lcom/softlabs/core/domain/OperationStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryToLoadLoginConfiguration", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LoginConfigurationManagerImpl implements LoginConfigurationManager {
    public static final int $stable = 8;
    private final MutableStateFlow<OperationStatus<LoginConfigurationModel>> _loginConfigurationFlow;
    private final LoadLoginConfigurationUseCase loadLoginConfigurationUseCase;

    public LoginConfigurationManagerImpl(LoadLoginConfigurationUseCase loadLoginConfigurationUseCase) {
        Intrinsics.checkNotNullParameter(loadLoginConfigurationUseCase, "loadLoginConfigurationUseCase");
        this.loadLoginConfigurationUseCase = loadLoginConfigurationUseCase;
        this._loginConfigurationFlow = StateFlowKt.MutableStateFlow(null);
    }

    @Override // com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManager
    public Flow<OperationStatus<LoginConfigurationModel>> getLoginConfigurationFlow() {
        return FlowKt.filterNotNull(this._loginConfigurationFlow);
    }

    @Override // com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManager
    public Object transformLoginConfiguration(final OperationStatus<LoginConfigurationModel> operationStatus, Continuation<? super Unit> continuation) {
        final MutableStateFlow<OperationStatus<LoginConfigurationModel>> mutableStateFlow = this._loginConfigurationFlow;
        new Flow<Boolean>() { // from class: com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$transformLoginConfiguration$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation2) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, operationStatus), continuation2);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            /* renamed from: com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$transformLoginConfiguration$$inlined$map$1$2  reason: invalid class name */
            /* loaded from: classes5.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ OperationStatus $model$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$transformLoginConfiguration$$inlined$map$1$2", f = "LoginConfigurationManagerImpl.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                /* renamed from: com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$transformLoginConfiguration$$inlined$map$1$2$1  reason: invalid class name */
                /* loaded from: classes5.dex */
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

                public AnonymousClass2(FlowCollector flowCollector, OperationStatus operationStatus) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$model$inlined = operationStatus;
                }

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
                        boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$transformLoginConfiguration$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r6
                        com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$transformLoginConfiguration$$inlined$map$1$2$1 r0 = (com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$transformLoginConfiguration$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r6 = r0.label
                        int r6 = r6 - r2
                        r0.label = r6
                        goto L19
                    L14:
                        com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$transformLoginConfiguration$$inlined$map$1$2$1 r0 = new com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$transformLoginConfiguration$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L19:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L4f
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
                        com.softlabs.core.domain.OperationStatus r5 = (com.softlabs.core.domain.OperationStatus) r5
                        com.softlabs.core.domain.OperationStatus r2 = r4.$model$inlined
                        boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
                        java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L4f
                        return r1
                    L4f:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$transformLoginConfiguration$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    @Override // com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object tryToLoadLoginConfiguration(kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends com.softlabs.core.domain.OperationStatus<com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel>>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$tryToLoadLoginConfiguration$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$tryToLoadLoginConfiguration$1 r0 = (com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$tryToLoadLoginConfiguration$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$tryToLoadLoginConfiguration$1 r0 = new com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl$tryToLoadLoginConfiguration$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl r0 = (com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L82
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L39:
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.flow.MutableStateFlow r2 = (kotlinx.coroutines.flow.MutableStateFlow) r2
            java.lang.Object r4 = r0.L$0
            com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl r4 = (com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L73
        L45:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.MutableStateFlow<com.softlabs.core.domain.OperationStatus<com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel>> r7 = r6._loginConfigurationFlow
            java.lang.Object r7 = r7.getValue()
            if (r7 == 0) goto L5d
            kotlinx.coroutines.flow.MutableStateFlow<com.softlabs.core.domain.OperationStatus<com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel>> r7 = r6._loginConfigurationFlow
            java.lang.Object r7 = r7.getValue()
            boolean r7 = r7 instanceof com.softlabs.core.domain.OperationStatus.Error
            if (r7 == 0) goto L5b
            goto L5d
        L5b:
            r0 = r6
            goto L82
        L5d:
            kotlinx.coroutines.flow.MutableStateFlow<com.softlabs.core.domain.OperationStatus<com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel>> r2 = r6._loginConfigurationFlow
            com.softlabs.bet20.architecture.features.configuration.domain.LoadLoginConfigurationUseCase r7 = r6.loadLoginConfigurationUseCase
            com.softlabs.core.domain.UseCase r7 = (com.softlabs.core.domain.UseCase) r7
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            r0.L$0 = r6
            r0.L$1 = r2
            r0.label = r4
            java.lang.Object r7 = r7.execute(r5, r0)
            if (r7 != r1) goto L72
            return r1
        L72:
            r4 = r6
        L73:
            r0.L$0 = r4
            r5 = 0
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r7 = r2.emit(r7, r0)
            if (r7 != r1) goto L81
            return r1
        L81:
            r0 = r4
        L82:
            kotlinx.coroutines.flow.Flow r7 = r0.getLoginConfigurationFlow()
            kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.filterNotNull(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManagerImpl.tryToLoadLoginConfiguration(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
