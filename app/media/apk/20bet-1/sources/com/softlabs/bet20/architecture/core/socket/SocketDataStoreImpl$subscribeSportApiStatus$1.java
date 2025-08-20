package com.softlabs.bet20.architecture.core.socket;

import com.softlabs.socket.SocketMessage;
import com.softlabs.socket.domain.events.SocketEvent;
import com.softlabs.socket.domain.model.SportApiStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.MutableStateFlow;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SocketDataStore.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/socket/SocketMessage;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeSportApiStatus$1", f = "SocketDataStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SocketDataStoreImpl$subscribeSportApiStatus$1 extends SuspendLambda implements Function2<SocketMessage, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SocketDataStoreImpl this$0;

    /* compiled from: SocketDataStore.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SocketEvent.values().length];
            try {
                iArr[SocketEvent.FEED_IS_UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SocketEvent.FEED_IS_DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SocketEvent.LIVE_ODDS_ENABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SocketEvent.LIVE_ODDS_DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SocketEvent.LIVE_BETS_ENABLED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SocketEvent.LIVE_BETS_DISABLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocketDataStoreImpl$subscribeSportApiStatus$1(SocketDataStoreImpl socketDataStoreImpl, Continuation<? super SocketDataStoreImpl$subscribeSportApiStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = socketDataStoreImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SocketDataStoreImpl$subscribeSportApiStatus$1 socketDataStoreImpl$subscribeSportApiStatus$1 = new SocketDataStoreImpl$subscribeSportApiStatus$1(this.this$0, continuation);
        socketDataStoreImpl$subscribeSportApiStatus$1.L$0 = obj;
        return socketDataStoreImpl$subscribeSportApiStatus$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SocketMessage socketMessage, Continuation<? super Unit> continuation) {
        return ((SocketDataStoreImpl$subscribeSportApiStatus$1) create(socketMessage, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        SportApiStatus copy$default;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        MutableStateFlow mutableStateFlow5;
        MutableStateFlow mutableStateFlow6;
        MutableStateFlow mutableStateFlow7;
        MutableStateFlow mutableStateFlow8;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SocketMessage socketMessage = (SocketMessage) this.L$0;
            mutableStateFlow = this.this$0._apiStatusFlow;
            SocketEvent event = socketMessage != null ? socketMessage.getEvent() : null;
            switch (event == null ? -1 : WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
                case 1:
                    mutableStateFlow2 = this.this$0._apiStatusFlow;
                    copy$default = SportApiStatus.copy$default((SportApiStatus) mutableStateFlow2.getValue(), 1, 0, 0, 6, null);
                    break;
                case 2:
                    mutableStateFlow3 = this.this$0._apiStatusFlow;
                    copy$default = SportApiStatus.copy$default((SportApiStatus) mutableStateFlow3.getValue(), 0, 0, 0, 6, null);
                    break;
                case 3:
                    mutableStateFlow4 = this.this$0._apiStatusFlow;
                    copy$default = SportApiStatus.copy$default((SportApiStatus) mutableStateFlow4.getValue(), 0, 0, 1, 3, null);
                    break;
                case 4:
                    mutableStateFlow5 = this.this$0._apiStatusFlow;
                    copy$default = SportApiStatus.copy$default((SportApiStatus) mutableStateFlow5.getValue(), 0, 0, 0, 3, null);
                    break;
                case 5:
                    mutableStateFlow6 = this.this$0._apiStatusFlow;
                    copy$default = SportApiStatus.copy$default((SportApiStatus) mutableStateFlow6.getValue(), 0, 1, 0, 5, null);
                    break;
                case 6:
                    mutableStateFlow7 = this.this$0._apiStatusFlow;
                    copy$default = SportApiStatus.copy$default((SportApiStatus) mutableStateFlow7.getValue(), 0, 0, 0, 5, null);
                    break;
                default:
                    mutableStateFlow8 = this.this$0._apiStatusFlow;
                    copy$default = (SportApiStatus) mutableStateFlow8.getValue();
                    break;
            }
            mutableStateFlow.setValue(copy$default);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
