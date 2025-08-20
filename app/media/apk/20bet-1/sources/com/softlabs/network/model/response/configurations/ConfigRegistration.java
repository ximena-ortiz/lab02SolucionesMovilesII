package com.softlabs.network.model.response.configurations;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConfigRegistration.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/network/model/response/configurations/ConfigRegistration;", "", "registration", "Lcom/softlabs/network/model/response/configurations/ConfigRegistrationChild;", "(Lcom/softlabs/network/model/response/configurations/ConfigRegistrationChild;)V", "getRegistration", "()Lcom/softlabs/network/model/response/configurations/ConfigRegistrationChild;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ConfigRegistration {
    @SerializedName("registration")
    private final ConfigRegistrationChild registration;

    public static /* synthetic */ ConfigRegistration copy$default(ConfigRegistration configRegistration, ConfigRegistrationChild configRegistrationChild, int i, Object obj) {
        if ((i & 1) != 0) {
            configRegistrationChild = configRegistration.registration;
        }
        return configRegistration.copy(configRegistrationChild);
    }

    public final ConfigRegistrationChild component1() {
        return this.registration;
    }

    public final ConfigRegistration copy(ConfigRegistrationChild registration) {
        Intrinsics.checkNotNullParameter(registration, "registration");
        return new ConfigRegistration(registration);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ConfigRegistration) && Intrinsics.areEqual(this.registration, ((ConfigRegistration) obj).registration);
    }

    public int hashCode() {
        return this.registration.hashCode();
    }

    public String toString() {
        ConfigRegistrationChild configRegistrationChild = this.registration;
        return "ConfigRegistration(registration=" + configRegistrationChild + ")";
    }

    public ConfigRegistration(ConfigRegistrationChild registration) {
        Intrinsics.checkNotNullParameter(registration, "registration");
        this.registration = registration;
    }

    public final ConfigRegistrationChild getRegistration() {
        return this.registration;
    }
}
