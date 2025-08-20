package com.softlabs.bet20.architecture.features.web.presentation;

import com.softlabs.bet20.architecture.features.web.domain.CashType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: WebContentType.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType;", "Ljava/io/Serializable;", "()V", "ABOUT", "BETTORS_TOURNAMENT", "CASH", "EPARAKSTS", "LATROBET", "OTHER", "PROMOTION", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$ABOUT;", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$BETTORS_TOURNAMENT;", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$CASH;", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$EPARAKSTS;", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$LATROBET;", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$OTHER;", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$PROMOTION;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class WebContentType implements Serializable {
    public static final int $stable = 0;

    public /* synthetic */ WebContentType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: WebContentType.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$CASH;", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType;", "type", "Lcom/softlabs/bet20/architecture/features/web/domain/CashType;", "(Lcom/softlabs/bet20/architecture/features/web/domain/CashType;)V", "getType", "()Lcom/softlabs/bet20/architecture/features/web/domain/CashType;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class CASH extends WebContentType {
        public static final int $stable = 0;
        private final CashType type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CASH(CashType type) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }

        public final CashType getType() {
            return this.type;
        }
    }

    private WebContentType() {
    }

    /* compiled from: WebContentType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$OTHER;", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class OTHER extends WebContentType {
        public static final int $stable = 0;
        public static final OTHER INSTANCE = new OTHER();

        private OTHER() {
            super(null);
        }
    }

    /* compiled from: WebContentType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$BETTORS_TOURNAMENT;", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class BETTORS_TOURNAMENT extends WebContentType {
        public static final int $stable = 0;
        public static final BETTORS_TOURNAMENT INSTANCE = new BETTORS_TOURNAMENT();

        private BETTORS_TOURNAMENT() {
            super(null);
        }
    }

    /* compiled from: WebContentType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$ABOUT;", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class ABOUT extends WebContentType {
        public static final int $stable = 0;
        public static final ABOUT INSTANCE = new ABOUT();

        private ABOUT() {
            super(null);
        }
    }

    /* compiled from: WebContentType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$PROMOTION;", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class PROMOTION extends WebContentType {
        public static final int $stable = 0;
        public static final PROMOTION INSTANCE = new PROMOTION();

        private PROMOTION() {
            super(null);
        }
    }

    /* compiled from: WebContentType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$EPARAKSTS;", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class EPARAKSTS extends WebContentType {
        public static final int $stable = 0;
        public static final EPARAKSTS INSTANCE = new EPARAKSTS();

        private EPARAKSTS() {
            super(null);
        }
    }

    /* compiled from: WebContentType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType$LATROBET;", "Lcom/softlabs/bet20/architecture/features/web/presentation/WebContentType;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class LATROBET extends WebContentType {
        public static final int $stable = 0;
        public static final LATROBET INSTANCE = new LATROBET();

        private LATROBET() {
            super(null);
        }
    }
}
