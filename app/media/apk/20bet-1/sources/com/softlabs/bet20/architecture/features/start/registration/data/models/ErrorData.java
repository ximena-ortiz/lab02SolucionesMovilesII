package com.softlabs.bet20.architecture.features.start.registration.data.models;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RegistrationFieldModel.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/data/models/ErrorData;", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "errorAttempt", "", "(Ljava/lang/Object;I)V", "getError", "()Ljava/lang/Object;", "setError", "(Ljava/lang/Object;)V", "getErrorAttempt", "()I", "setErrorAttempt", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ErrorData {
    public static final int $stable = 8;
    private Object error;
    private int errorAttempt;

    public ErrorData() {
        this(null, 0, 3, null);
    }

    public static /* synthetic */ ErrorData copy$default(ErrorData errorData, Object obj, int i, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = errorData.error;
        }
        if ((i2 & 2) != 0) {
            i = errorData.errorAttempt;
        }
        return errorData.copy(obj, i);
    }

    public final Object component1() {
        return this.error;
    }

    public final int component2() {
        return this.errorAttempt;
    }

    public final ErrorData copy(Object obj, int i) {
        return new ErrorData(obj, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ErrorData) {
            ErrorData errorData = (ErrorData) obj;
            return Intrinsics.areEqual(this.error, errorData.error) && this.errorAttempt == errorData.errorAttempt;
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.error;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.errorAttempt;
    }

    public String toString() {
        Object obj = this.error;
        int i = this.errorAttempt;
        return "ErrorData(error=" + obj + ", errorAttempt=" + i + ")";
    }

    public ErrorData(Object obj, int i) {
        this.error = obj;
        this.errorAttempt = i;
    }

    public /* synthetic */ ErrorData(Object obj, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : obj, (i2 & 2) != 0 ? 0 : i);
    }

    public final Object getError() {
        return this.error;
    }

    public final void setError(Object obj) {
        this.error = obj;
    }

    public final int getErrorAttempt() {
        return this.errorAttempt;
    }

    public final void setErrorAttempt(int i) {
        this.errorAttempt = i;
    }
}
