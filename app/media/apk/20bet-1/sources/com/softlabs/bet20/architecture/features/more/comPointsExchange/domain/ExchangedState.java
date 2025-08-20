package com.softlabs.bet20.architecture.features.more.comPointsExchange.domain;

import kotlin.Metadata;
/* compiled from: ExchangeUseCase.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangedState;", "", "DefaultError", "Error", "Success", "Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangedState$DefaultError;", "Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangedState$Error;", "Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangedState$Success;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface ExchangedState {

    /* compiled from: ExchangeUseCase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangedState$Success;", "Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangedState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Success implements ExchangedState {
        public static final int $stable = 0;
        public static final Success INSTANCE = new Success();

        private Success() {
        }
    }

    /* compiled from: ExchangeUseCase.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangedState$Error;", "Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangedState;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Error implements ExchangedState {
        public static final int $stable = 0;
        private final String message;

        public Error(String str) {
            this.message = str;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* compiled from: ExchangeUseCase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangedState$DefaultError;", "Lcom/softlabs/bet20/architecture/features/more/comPointsExchange/domain/ExchangedState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultError implements ExchangedState {
        public static final int $stable = 0;
        public static final DefaultError INSTANCE = new DefaultError();

        private DefaultError() {
        }
    }
}
