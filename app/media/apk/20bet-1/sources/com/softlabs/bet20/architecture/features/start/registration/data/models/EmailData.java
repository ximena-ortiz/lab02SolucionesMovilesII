package com.softlabs.bet20.architecture.features.start.registration.data.models;

import androidx.core.app.FrameMetricsAggregator;
import com.softlabs.preferences.data.RegistrationConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RegistrationPresentationModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b¢\u0006\u0002\u0010\u0011J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0017\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u000fHÆ\u0003J\u0017\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bHÆ\u0003J\u008b\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bHÆ\u0001J\u0013\u00103\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u000fHÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u001d\"\u0004\b \u0010\u001fR(\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\u001bR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u00067"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/data/models/EmailData;", "", "email", "", "isEmailEnabled", "", "isEmailCodeEnabled", "onSendButtonClick", "Lkotlin/Function0;", "", "emailCodeChanged", "Lkotlin/Function1;", RegistrationConstantsKt.ID_EMAIL_CODE_FIELD, "errorString", "timer", "", "onEmailChanged", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "getEmail", "()Ljava/lang/String;", "setEmail", "(Ljava/lang/String;)V", "getEmailCode", "setEmailCode", "getEmailCodeChanged", "()Lkotlin/jvm/functions/Function1;", "setEmailCodeChanged", "(Lkotlin/jvm/functions/Function1;)V", "getErrorString", "()Z", "setEmailCodeEnabled", "(Z)V", "setEmailEnabled", "getOnEmailChanged", "setOnEmailChanged", "getOnSendButtonClick", "()Lkotlin/jvm/functions/Function0;", "setOnSendButtonClick", "(Lkotlin/jvm/functions/Function0;)V", "getTimer", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EmailData {
    public static final int $stable = 8;
    private String email;
    private String emailCode;
    private Function1<? super String, Unit> emailCodeChanged;
    private final String errorString;
    private boolean isEmailCodeEnabled;
    private boolean isEmailEnabled;
    private Function1<? super String, Unit> onEmailChanged;
    private Function0<Unit> onSendButtonClick;
    private final int timer;

    public EmailData() {
        this(null, false, false, null, null, null, null, 0, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public final String component1() {
        return this.email;
    }

    public final boolean component2() {
        return this.isEmailEnabled;
    }

    public final boolean component3() {
        return this.isEmailCodeEnabled;
    }

    public final Function0<Unit> component4() {
        return this.onSendButtonClick;
    }

    public final Function1<String, Unit> component5() {
        return this.emailCodeChanged;
    }

    public final String component6() {
        return this.emailCode;
    }

    public final String component7() {
        return this.errorString;
    }

    public final int component8() {
        return this.timer;
    }

    public final Function1<String, Unit> component9() {
        return this.onEmailChanged;
    }

    public final EmailData copy(String str, boolean z, boolean z2, Function0<Unit> function0, Function1<? super String, Unit> function1, String str2, String errorString, int i, Function1<? super String, Unit> function12) {
        Intrinsics.checkNotNullParameter(errorString, "errorString");
        return new EmailData(str, z, z2, function0, function1, str2, errorString, i, function12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EmailData) {
            EmailData emailData = (EmailData) obj;
            return Intrinsics.areEqual(this.email, emailData.email) && this.isEmailEnabled == emailData.isEmailEnabled && this.isEmailCodeEnabled == emailData.isEmailCodeEnabled && Intrinsics.areEqual(this.onSendButtonClick, emailData.onSendButtonClick) && Intrinsics.areEqual(this.emailCodeChanged, emailData.emailCodeChanged) && Intrinsics.areEqual(this.emailCode, emailData.emailCode) && Intrinsics.areEqual(this.errorString, emailData.errorString) && this.timer == emailData.timer && Intrinsics.areEqual(this.onEmailChanged, emailData.onEmailChanged);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.email;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.isEmailEnabled;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        boolean z2 = this.isEmailCodeEnabled;
        int i3 = (i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        Function0<Unit> function0 = this.onSendButtonClick;
        int hashCode2 = (i3 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function1<? super String, Unit> function1 = this.emailCodeChanged;
        int hashCode3 = (hashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        String str2 = this.emailCode;
        int hashCode4 = (((((hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.errorString.hashCode()) * 31) + this.timer) * 31;
        Function1<? super String, Unit> function12 = this.onEmailChanged;
        return hashCode4 + (function12 != null ? function12.hashCode() : 0);
    }

    public String toString() {
        String str = this.email;
        boolean z = this.isEmailEnabled;
        boolean z2 = this.isEmailCodeEnabled;
        Function0<Unit> function0 = this.onSendButtonClick;
        Function1<? super String, Unit> function1 = this.emailCodeChanged;
        String str2 = this.emailCode;
        String str3 = this.errorString;
        int i = this.timer;
        Function1<? super String, Unit> function12 = this.onEmailChanged;
        return "EmailData(email=" + str + ", isEmailEnabled=" + z + ", isEmailCodeEnabled=" + z2 + ", onSendButtonClick=" + function0 + ", emailCodeChanged=" + function1 + ", emailCode=" + str2 + ", errorString=" + str3 + ", timer=" + i + ", onEmailChanged=" + function12 + ")";
    }

    public EmailData(String str, boolean z, boolean z2, Function0<Unit> function0, Function1<? super String, Unit> function1, String str2, String errorString, int i, Function1<? super String, Unit> function12) {
        Intrinsics.checkNotNullParameter(errorString, "errorString");
        this.email = str;
        this.isEmailEnabled = z;
        this.isEmailCodeEnabled = z2;
        this.onSendButtonClick = function0;
        this.emailCodeChanged = function1;
        this.emailCode = str2;
        this.errorString = errorString;
        this.timer = i;
        this.onEmailChanged = function12;
    }

    public /* synthetic */ EmailData(String str, boolean z, boolean z2, Function0 function0, Function1 function1, String str2, String str3, int i, Function1 function12, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? null : function0, (i2 & 16) != 0 ? null : function1, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? "" : str3, (i2 & 128) == 0 ? i : 0, (i2 & 256) == 0 ? function12 : null);
    }

    public final String getEmail() {
        return this.email;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final boolean isEmailEnabled() {
        return this.isEmailEnabled;
    }

    public final void setEmailEnabled(boolean z) {
        this.isEmailEnabled = z;
    }

    public final boolean isEmailCodeEnabled() {
        return this.isEmailCodeEnabled;
    }

    public final void setEmailCodeEnabled(boolean z) {
        this.isEmailCodeEnabled = z;
    }

    public final Function0<Unit> getOnSendButtonClick() {
        return this.onSendButtonClick;
    }

    public final void setOnSendButtonClick(Function0<Unit> function0) {
        this.onSendButtonClick = function0;
    }

    public final Function1<String, Unit> getEmailCodeChanged() {
        return this.emailCodeChanged;
    }

    public final void setEmailCodeChanged(Function1<? super String, Unit> function1) {
        this.emailCodeChanged = function1;
    }

    public final String getEmailCode() {
        return this.emailCode;
    }

    public final void setEmailCode(String str) {
        this.emailCode = str;
    }

    public final String getErrorString() {
        return this.errorString;
    }

    public final int getTimer() {
        return this.timer;
    }

    public final Function1<String, Unit> getOnEmailChanged() {
        return this.onEmailChanged;
    }

    public final void setOnEmailChanged(Function1<? super String, Unit> function1) {
        this.onEmailChanged = function1;
    }
}
