package com.softlabs.bet20.architecture.features.start.splash.data;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.SentryStackFrame;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UpdateAppPackage.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/splash/data/UpdateAppPackage;", "Ljava/io/Serializable;", RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, "", "url", "(Ljava/lang/String;Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UpdateAppPackage implements Serializable {
    public static final int $stable = 0;
    @SerializedName(SentryStackFrame.JsonKeys.PACKAGE)
    private final String packageName;
    private final String url;

    public UpdateAppPackage() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ UpdateAppPackage copy$default(UpdateAppPackage updateAppPackage, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateAppPackage.packageName;
        }
        if ((i & 2) != 0) {
            str2 = updateAppPackage.url;
        }
        return updateAppPackage.copy(str, str2);
    }

    public final String component1() {
        return this.packageName;
    }

    public final String component2() {
        return this.url;
    }

    public final UpdateAppPackage copy(String str, String str2) {
        return new UpdateAppPackage(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UpdateAppPackage) {
            UpdateAppPackage updateAppPackage = (UpdateAppPackage) obj;
            return Intrinsics.areEqual(this.packageName, updateAppPackage.packageName) && Intrinsics.areEqual(this.url, updateAppPackage.url);
        }
        return false;
    }

    public int hashCode() {
        String str = this.packageName;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.packageName;
        String str2 = this.url;
        return "UpdateAppPackage(packageName=" + str + ", url=" + str2 + ")";
    }

    public UpdateAppPackage(String str, String str2) {
        this.packageName = str;
        this.url = str2;
    }

    public /* synthetic */ UpdateAppPackage(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getUrl() {
        return this.url;
    }
}
