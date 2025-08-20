package com.softlabs.bet20.architecture.features.smart_id.data;

import com.softlabs.preferences.data.RegistrationConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SmartIdData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/features/smart_id/data/SmartIdData;", "", RegistrationConstantsKt.ID_SURNAME_FIELD, "", "name", "sessionId", "idToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIdToken", "()Ljava/lang/String;", "getName", "getSessionId", "getSurname", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SmartIdData {
    public static final int $stable = 0;
    private final String idToken;
    private final String name;
    private final String sessionId;
    private final String surname;

    public static /* synthetic */ SmartIdData copy$default(SmartIdData smartIdData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = smartIdData.surname;
        }
        if ((i & 2) != 0) {
            str2 = smartIdData.name;
        }
        if ((i & 4) != 0) {
            str3 = smartIdData.sessionId;
        }
        if ((i & 8) != 0) {
            str4 = smartIdData.idToken;
        }
        return smartIdData.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.surname;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.sessionId;
    }

    public final String component4() {
        return this.idToken;
    }

    public final SmartIdData copy(String surname, String name, String sessionId, String idToken) {
        Intrinsics.checkNotNullParameter(surname, "surname");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        return new SmartIdData(surname, name, sessionId, idToken);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SmartIdData) {
            SmartIdData smartIdData = (SmartIdData) obj;
            return Intrinsics.areEqual(this.surname, smartIdData.surname) && Intrinsics.areEqual(this.name, smartIdData.name) && Intrinsics.areEqual(this.sessionId, smartIdData.sessionId) && Intrinsics.areEqual(this.idToken, smartIdData.idToken);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.surname.hashCode() * 31) + this.name.hashCode()) * 31) + this.sessionId.hashCode()) * 31) + this.idToken.hashCode();
    }

    public String toString() {
        String str = this.surname;
        String str2 = this.name;
        String str3 = this.sessionId;
        String str4 = this.idToken;
        return "SmartIdData(surname=" + str + ", name=" + str2 + ", sessionId=" + str3 + ", idToken=" + str4 + ")";
    }

    public SmartIdData(String surname, String name, String sessionId, String idToken) {
        Intrinsics.checkNotNullParameter(surname, "surname");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(idToken, "idToken");
        this.surname = surname;
        this.name = name;
        this.sessionId = sessionId;
        this.idToken = idToken;
    }

    public final String getSurname() {
        return this.surname;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getIdToken() {
        return this.idToken;
    }
}
