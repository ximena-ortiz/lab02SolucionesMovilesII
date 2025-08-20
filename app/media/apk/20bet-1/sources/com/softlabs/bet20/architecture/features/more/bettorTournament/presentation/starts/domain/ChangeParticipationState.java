package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain;

import kotlin.Metadata;
/* compiled from: ChangeParticipationUseCaseImpl.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/domain/ChangeParticipationState;", "", "Error", "Success", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/domain/ChangeParticipationState$Error;", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/domain/ChangeParticipationState$Success;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface ChangeParticipationState {

    /* compiled from: ChangeParticipationUseCaseImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/domain/ChangeParticipationState$Success;", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/domain/ChangeParticipationState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Success implements ChangeParticipationState {
        public static final int $stable = 0;
        public static final Success INSTANCE = new Success();

        private Success() {
        }
    }

    /* compiled from: ChangeParticipationUseCaseImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/domain/ChangeParticipationState$Error;", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/domain/ChangeParticipationState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Error implements ChangeParticipationState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
        }
    }
}
