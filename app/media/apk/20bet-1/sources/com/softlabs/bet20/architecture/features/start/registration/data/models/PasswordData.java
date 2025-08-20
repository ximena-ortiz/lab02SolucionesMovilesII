package com.softlabs.bet20.architecture.features.start.registration.data.models;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RegistrationPresentationModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\u001d\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JQ\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010%\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\bHÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R.\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014¨\u0006)"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/data/models/PasswordData;", "", "passwordEnabled", "", HintConstants.AUTOFILL_HINT_NEW_PASSWORD, "", "repeatPassword", "invalidPasswordAttempt", "", "onPasswordChange", "Lkotlin/Function2;", "", "(ZLjava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function2;)V", "getInvalidPasswordAttempt", "()I", "setInvalidPasswordAttempt", "(I)V", "getNewPassword", "()Ljava/lang/String;", "setNewPassword", "(Ljava/lang/String;)V", "getOnPasswordChange", "()Lkotlin/jvm/functions/Function2;", "setOnPasswordChange", "(Lkotlin/jvm/functions/Function2;)V", "getPasswordEnabled", "()Z", "setPasswordEnabled", "(Z)V", "getRepeatPassword", "setRepeatPassword", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PasswordData {
    public static final int $stable = 8;
    private int invalidPasswordAttempt;
    private String newPassword;
    private Function2<? super String, ? super String, Unit> onPasswordChange;
    private boolean passwordEnabled;
    private String repeatPassword;

    public PasswordData() {
        this(false, null, null, 0, null, 31, null);
    }

    public static /* synthetic */ PasswordData copy$default(PasswordData passwordData, boolean z, String str, String str2, int i, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = passwordData.passwordEnabled;
        }
        if ((i2 & 2) != 0) {
            str = passwordData.newPassword;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            str2 = passwordData.repeatPassword;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            i = passwordData.invalidPasswordAttempt;
        }
        int i3 = i;
        Function2<? super String, ? super String, Unit> function22 = function2;
        if ((i2 & 16) != 0) {
            function22 = passwordData.onPasswordChange;
        }
        return passwordData.copy(z, str3, str4, i3, function22);
    }

    public final boolean component1() {
        return this.passwordEnabled;
    }

    public final String component2() {
        return this.newPassword;
    }

    public final String component3() {
        return this.repeatPassword;
    }

    public final int component4() {
        return this.invalidPasswordAttempt;
    }

    public final Function2<String, String, Unit> component5() {
        return this.onPasswordChange;
    }

    public final PasswordData copy(boolean z, String str, String repeatPassword, int i, Function2<? super String, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(repeatPassword, "repeatPassword");
        return new PasswordData(z, str, repeatPassword, i, function2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PasswordData) {
            PasswordData passwordData = (PasswordData) obj;
            return this.passwordEnabled == passwordData.passwordEnabled && Intrinsics.areEqual(this.newPassword, passwordData.newPassword) && Intrinsics.areEqual(this.repeatPassword, passwordData.repeatPassword) && this.invalidPasswordAttempt == passwordData.invalidPasswordAttempt && Intrinsics.areEqual(this.onPasswordChange, passwordData.onPasswordChange);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z = this.passwordEnabled;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.newPassword;
        int hashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + this.repeatPassword.hashCode()) * 31) + this.invalidPasswordAttempt) * 31;
        Function2<? super String, ? super String, Unit> function2 = this.onPasswordChange;
        return hashCode + (function2 != null ? function2.hashCode() : 0);
    }

    public String toString() {
        boolean z = this.passwordEnabled;
        String str = this.newPassword;
        String str2 = this.repeatPassword;
        int i = this.invalidPasswordAttempt;
        Function2<? super String, ? super String, Unit> function2 = this.onPasswordChange;
        return "PasswordData(passwordEnabled=" + z + ", newPassword=" + str + ", repeatPassword=" + str2 + ", invalidPasswordAttempt=" + i + ", onPasswordChange=" + function2 + ")";
    }

    public PasswordData(boolean z, String str, String repeatPassword, int i, Function2<? super String, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(repeatPassword, "repeatPassword");
        this.passwordEnabled = z;
        this.newPassword = str;
        this.repeatPassword = repeatPassword;
        this.invalidPasswordAttempt = i;
        this.onPasswordChange = function2;
    }

    public /* synthetic */ PasswordData(boolean z, String str, String str2, int i, Function2 function2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) == 0 ? i : 0, (i2 & 16) != 0 ? null : function2);
    }

    public final boolean getPasswordEnabled() {
        return this.passwordEnabled;
    }

    public final void setPasswordEnabled(boolean z) {
        this.passwordEnabled = z;
    }

    public final String getNewPassword() {
        return this.newPassword;
    }

    public final void setNewPassword(String str) {
        this.newPassword = str;
    }

    public final String getRepeatPassword() {
        return this.repeatPassword;
    }

    public final void setRepeatPassword(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.repeatPassword = str;
    }

    public final int getInvalidPasswordAttempt() {
        return this.invalidPasswordAttempt;
    }

    public final void setInvalidPasswordAttempt(int i) {
        this.invalidPasswordAttempt = i;
    }

    public final Function2<String, String, Unit> getOnPasswordChange() {
        return this.onPasswordChange;
    }

    public final void setOnPasswordChange(Function2<? super String, ? super String, Unit> function2) {
        this.onPasswordChange = function2;
    }
}
