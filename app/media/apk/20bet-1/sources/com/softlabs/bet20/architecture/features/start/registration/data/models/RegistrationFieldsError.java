package com.softlabs.bet20.architecture.features.start.registration.data.models;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RegistrationFieldsError.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J%\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\tHÆ\u0003JX\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032$\b\u0002\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\tHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR-\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationFieldsError;", "", "status", "", "code", "", "message", "data", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/HashMap;)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getData", "()Ljava/util/HashMap;", "getMessage", "()Ljava/lang/String;", "getStatus", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/HashMap;)Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationFieldsError;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RegistrationFieldsError {
    public static final int $stable = 8;
    private final Integer code;
    private final HashMap<String, String> data;
    private final String message;
    private final String status;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RegistrationFieldsError copy$default(RegistrationFieldsError registrationFieldsError, String str, Integer num, String str2, HashMap hashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = registrationFieldsError.status;
        }
        if ((i & 2) != 0) {
            num = registrationFieldsError.code;
        }
        if ((i & 4) != 0) {
            str2 = registrationFieldsError.message;
        }
        if ((i & 8) != 0) {
            hashMap = registrationFieldsError.data;
        }
        return registrationFieldsError.copy(str, num, str2, hashMap);
    }

    public final String component1() {
        return this.status;
    }

    public final Integer component2() {
        return this.code;
    }

    public final String component3() {
        return this.message;
    }

    public final HashMap<String, String> component4() {
        return this.data;
    }

    public final RegistrationFieldsError copy(String str, Integer num, String str2, HashMap<String, String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new RegistrationFieldsError(str, num, str2, data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RegistrationFieldsError) {
            RegistrationFieldsError registrationFieldsError = (RegistrationFieldsError) obj;
            return Intrinsics.areEqual(this.status, registrationFieldsError.status) && Intrinsics.areEqual(this.code, registrationFieldsError.code) && Intrinsics.areEqual(this.message, registrationFieldsError.message) && Intrinsics.areEqual(this.data, registrationFieldsError.data);
        }
        return false;
    }

    public int hashCode() {
        String str = this.status;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.code;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.message;
        return ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.data.hashCode();
    }

    public String toString() {
        String str = this.status;
        Integer num = this.code;
        String str2 = this.message;
        HashMap<String, String> hashMap = this.data;
        return "RegistrationFieldsError(status=" + str + ", code=" + num + ", message=" + str2 + ", data=" + hashMap + ")";
    }

    public RegistrationFieldsError(String str, Integer num, String str2, HashMap<String, String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.status = str;
        this.code = num;
        this.message = str2;
        this.data = data;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final HashMap<String, String> getData() {
        return this.data;
    }
}
