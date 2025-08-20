package com.softlabs.network.model.response.auth;

import com.softlabs.core.domain.enums.CheckPinCodeState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CheckPinCodeResponse.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\nJ0\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/softlabs/network/model/response/auth/CheckPinCodeResponse;", "", "state", "Lcom/softlabs/core/domain/enums/CheckPinCodeState;", "secretPassword", "", "attemptsNumber", "", "(Lcom/softlabs/core/domain/enums/CheckPinCodeState;Ljava/lang/String;Ljava/lang/Integer;)V", "getAttemptsNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSecretPassword", "()Ljava/lang/String;", "getState", "()Lcom/softlabs/core/domain/enums/CheckPinCodeState;", "component1", "component2", "component3", "copy", "(Lcom/softlabs/core/domain/enums/CheckPinCodeState;Ljava/lang/String;Ljava/lang/Integer;)Lcom/softlabs/network/model/response/auth/CheckPinCodeResponse;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CheckPinCodeResponse {
    private final Integer attemptsNumber;
    private final String secretPassword;
    private final CheckPinCodeState state;

    public static /* synthetic */ CheckPinCodeResponse copy$default(CheckPinCodeResponse checkPinCodeResponse, CheckPinCodeState checkPinCodeState, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            checkPinCodeState = checkPinCodeResponse.state;
        }
        if ((i & 2) != 0) {
            str = checkPinCodeResponse.secretPassword;
        }
        if ((i & 4) != 0) {
            num = checkPinCodeResponse.attemptsNumber;
        }
        return checkPinCodeResponse.copy(checkPinCodeState, str, num);
    }

    public final CheckPinCodeState component1() {
        return this.state;
    }

    public final String component2() {
        return this.secretPassword;
    }

    public final Integer component3() {
        return this.attemptsNumber;
    }

    public final CheckPinCodeResponse copy(CheckPinCodeState state, String str, Integer num) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new CheckPinCodeResponse(state, str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CheckPinCodeResponse) {
            CheckPinCodeResponse checkPinCodeResponse = (CheckPinCodeResponse) obj;
            return this.state == checkPinCodeResponse.state && Intrinsics.areEqual(this.secretPassword, checkPinCodeResponse.secretPassword) && Intrinsics.areEqual(this.attemptsNumber, checkPinCodeResponse.attemptsNumber);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.state.hashCode() * 31;
        String str = this.secretPassword;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.attemptsNumber;
        return hashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        CheckPinCodeState checkPinCodeState = this.state;
        String str = this.secretPassword;
        Integer num = this.attemptsNumber;
        return "CheckPinCodeResponse(state=" + checkPinCodeState + ", secretPassword=" + str + ", attemptsNumber=" + num + ")";
    }

    public CheckPinCodeResponse(CheckPinCodeState state, String str, Integer num) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        this.secretPassword = str;
        this.attemptsNumber = num;
    }

    public final CheckPinCodeState getState() {
        return this.state;
    }

    public final String getSecretPassword() {
        return this.secretPassword;
    }

    public final Integer getAttemptsNumber() {
        return this.attemptsNumber;
    }
}
