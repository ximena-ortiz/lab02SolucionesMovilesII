package com.softlabs.network.model.request.changePassword;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ChangePasswordRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/network/model/request/changePassword/ChangePasswordRequest;", "", "password", "", "currentPassword", "confirmPassword", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConfirmPassword", "()Ljava/lang/String;", "getCurrentPassword", "getPassword", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ChangePasswordRequest {
    @SerializedName("password_confirm")
    private final String confirmPassword;
    @SerializedName("password_current")
    private final String currentPassword;
    @SerializedName("password")
    private final String password;

    public static /* synthetic */ ChangePasswordRequest copy$default(ChangePasswordRequest changePasswordRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = changePasswordRequest.password;
        }
        if ((i & 2) != 0) {
            str2 = changePasswordRequest.currentPassword;
        }
        if ((i & 4) != 0) {
            str3 = changePasswordRequest.confirmPassword;
        }
        return changePasswordRequest.copy(str, str2, str3);
    }

    public final String component1() {
        return this.password;
    }

    public final String component2() {
        return this.currentPassword;
    }

    public final String component3() {
        return this.confirmPassword;
    }

    public final ChangePasswordRequest copy(String password, String str, String confirmPassword) {
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(confirmPassword, "confirmPassword");
        return new ChangePasswordRequest(password, str, confirmPassword);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChangePasswordRequest) {
            ChangePasswordRequest changePasswordRequest = (ChangePasswordRequest) obj;
            return Intrinsics.areEqual(this.password, changePasswordRequest.password) && Intrinsics.areEqual(this.currentPassword, changePasswordRequest.currentPassword) && Intrinsics.areEqual(this.confirmPassword, changePasswordRequest.confirmPassword);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.password.hashCode() * 31;
        String str = this.currentPassword;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.confirmPassword.hashCode();
    }

    public String toString() {
        String str = this.password;
        String str2 = this.currentPassword;
        String str3 = this.confirmPassword;
        return "ChangePasswordRequest(password=" + str + ", currentPassword=" + str2 + ", confirmPassword=" + str3 + ")";
    }

    public ChangePasswordRequest(String password, String str, String confirmPassword) {
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(confirmPassword, "confirmPassword");
        this.password = password;
        this.currentPassword = str;
        this.confirmPassword = confirmPassword;
    }

    public /* synthetic */ ChangePasswordRequest(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, str3);
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getCurrentPassword() {
        return this.currentPassword;
    }

    public final String getConfirmPassword() {
        return this.confirmPassword;
    }
}
