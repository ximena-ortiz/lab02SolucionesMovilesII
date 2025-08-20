package com.softlabs.bet20.architecture.features.betslip.presentation.share_code;

import com.softlabs.core_ui.presentation.ViewEvent;
import com.softlabs.core_ui.presentation.ViewSideEffect;
import com.softlabs.core_ui.presentation.ViewState;
import com.softlabs.core_ui.presentation.components.button.ButtonState;
import com.softlabs.preferences.data.RegistrationConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponByShareCodeContract.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract;", "", "()V", "Effect", "Event", "Listener", "State", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CouponByShareCodeContract {
    public static final int $stable = 0;

    /* compiled from: CouponByShareCodeContract.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Listener;", "", "onCodeTextChanged", "", "text", "", "onVerifyClicked", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface Listener {
        void onCodeTextChanged(String str);

        void onVerifyClicked();
    }

    /* compiled from: CouponByShareCodeContract.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Event;", "Lcom/softlabs/core_ui/presentation/ViewEvent;", "ChangeCodeText", "VerifyClicked", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Event$ChangeCodeText;", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Event$VerifyClicked;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface Event extends ViewEvent {

        /* compiled from: CouponByShareCodeContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Event$ChangeCodeText;", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Event;", "text", "", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes5.dex */
        public static final class ChangeCodeText implements Event {
            public static final int $stable = 0;
            private final String text;

            public static /* synthetic */ ChangeCodeText copy$default(ChangeCodeText changeCodeText, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = changeCodeText.text;
                }
                return changeCodeText.copy(str);
            }

            public final String component1() {
                return this.text;
            }

            public final ChangeCodeText copy(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                return new ChangeCodeText(text);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ChangeCodeText) && Intrinsics.areEqual(this.text, ((ChangeCodeText) obj).text);
            }

            public int hashCode() {
                return this.text.hashCode();
            }

            public String toString() {
                String str = this.text;
                return "ChangeCodeText(text=" + str + ")";
            }

            public ChangeCodeText(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                this.text = text;
            }

            public final String getText() {
                return this.text;
            }
        }

        /* compiled from: CouponByShareCodeContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Event$VerifyClicked;", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Event;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes5.dex */
        public static final class VerifyClicked implements Event {
            public static final int $stable = 0;
            public static final VerifyClicked INSTANCE = new VerifyClicked();

            private VerifyClicked() {
            }
        }
    }

    /* compiled from: CouponByShareCodeContract.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$State;", "Lcom/softlabs/core_ui/presentation/ViewState;", "code", "", "isProgress", "", "isError", RegistrationConstantsKt.REGISTRATION_SERVER_ERROR_MESSAGE, "(Ljava/lang/String;ZZLjava/lang/String;)V", "buttonState", "Lcom/softlabs/core_ui/presentation/components/button/ButtonState;", "getButtonState", "()Lcom/softlabs/core_ui/presentation/components/button/ButtonState;", "getCode", "()Ljava/lang/String;", "()Z", "getServerError", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class State implements ViewState {
        public static final int $stable = 0;
        private final String code;
        private final boolean isError;
        private final boolean isProgress;
        private final String serverError;

        public State() {
            this(null, false, false, null, 15, null);
        }

        public static /* synthetic */ State copy$default(State state, String str, boolean z, boolean z2, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = state.code;
            }
            if ((i & 2) != 0) {
                z = state.isProgress;
            }
            if ((i & 4) != 0) {
                z2 = state.isError;
            }
            if ((i & 8) != 0) {
                str2 = state.serverError;
            }
            return state.copy(str, z, z2, str2);
        }

        public final String component1() {
            return this.code;
        }

        public final boolean component2() {
            return this.isProgress;
        }

        public final boolean component3() {
            return this.isError;
        }

        public final String component4() {
            return this.serverError;
        }

        public final State copy(String code, boolean z, boolean z2, String str) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new State(code, z, z2, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof State) {
                State state = (State) obj;
                return Intrinsics.areEqual(this.code, state.code) && this.isProgress == state.isProgress && this.isError == state.isError && Intrinsics.areEqual(this.serverError, state.serverError);
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode = this.code.hashCode() * 31;
            boolean z = this.isProgress;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int i2 = (hashCode + i) * 31;
            boolean z2 = this.isError;
            int i3 = (i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
            String str = this.serverError;
            return i3 + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            String str = this.code;
            boolean z = this.isProgress;
            boolean z2 = this.isError;
            String str2 = this.serverError;
            return "State(code=" + str + ", isProgress=" + z + ", isError=" + z2 + ", serverError=" + str2 + ")";
        }

        public State(String code, boolean z, boolean z2, String str) {
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
            this.isProgress = z;
            this.isError = z2;
            this.serverError = str;
        }

        public /* synthetic */ State(String str, boolean z, boolean z2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? null : str2);
        }

        public final String getCode() {
            return this.code;
        }

        public final boolean isProgress() {
            return this.isProgress;
        }

        public final boolean isError() {
            return this.isError;
        }

        public final String getServerError() {
            return this.serverError;
        }

        public final ButtonState getButtonState() {
            if (this.isProgress) {
                return ButtonState.PROGRESS;
            }
            return this.code.length() == 0 ? ButtonState.DISABLED : ButtonState.DEFAULT;
        }
    }

    /* compiled from: CouponByShareCodeContract.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Effect;", "Lcom/softlabs/core_ui/presentation/ViewSideEffect;", "Error", "Success", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Effect$Error;", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Effect$Success;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface Effect extends ViewSideEffect {

        /* compiled from: CouponByShareCodeContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Effect$Error;", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Effect;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes5.dex */
        public static final class Error implements Effect {
            public static final int $stable = 0;
            private final String message;

            public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = error.message;
                }
                return error.copy(str);
            }

            public final String component1() {
                return this.message;
            }

            public final Error copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Error(message);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Error) && Intrinsics.areEqual(this.message, ((Error) obj).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                String str = this.message;
                return "Error(message=" + str + ")";
            }

            public Error(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }

        /* compiled from: CouponByShareCodeContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Effect$Success;", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/share_code/CouponByShareCodeContract$Effect;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes5.dex */
        public static final class Success implements Effect {
            public static final int $stable = 0;
            public static final Success INSTANCE = new Success();

            private Success() {
            }
        }
    }
}
