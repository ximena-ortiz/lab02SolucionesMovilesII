package com.softlabs.bet20.architecture.features.home.domain.domainLocal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: GetBackgroundTimeStateImpl.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/home/domain/domainLocal/BackgroundTimeState;", "", "()V", "Continue", "OpenPin", "Lcom/softlabs/bet20/architecture/features/home/domain/domainLocal/BackgroundTimeState$Continue;", "Lcom/softlabs/bet20/architecture/features/home/domain/domainLocal/BackgroundTimeState$OpenPin;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class BackgroundTimeState {
    public static final int $stable = 0;

    public /* synthetic */ BackgroundTimeState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: GetBackgroundTimeStateImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/home/domain/domainLocal/BackgroundTimeState$OpenPin;", "Lcom/softlabs/bet20/architecture/features/home/domain/domainLocal/BackgroundTimeState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class OpenPin extends BackgroundTimeState {
        public static final int $stable = 0;
        public static final OpenPin INSTANCE = new OpenPin();

        private OpenPin() {
            super(null);
        }
    }

    private BackgroundTimeState() {
    }

    /* compiled from: GetBackgroundTimeStateImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/home/domain/domainLocal/BackgroundTimeState$Continue;", "Lcom/softlabs/bet20/architecture/features/home/domain/domainLocal/BackgroundTimeState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Continue extends BackgroundTimeState {
        public static final int $stable = 0;
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(null);
        }
    }
}
