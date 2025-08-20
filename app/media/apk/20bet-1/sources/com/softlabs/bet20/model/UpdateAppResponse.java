package com.softlabs.bet20.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UpdateAppResponse.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/model/UpdateAppResponse;", "", "latest", "", "urlApp", "(Ljava/lang/String;Ljava/lang/String;)V", "getLatest", "()Ljava/lang/String;", "setLatest", "(Ljava/lang/String;)V", "getUrlApp", "setUrlApp", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UpdateAppResponse {
    public static final int $stable = 8;
    @SerializedName("latest")
    @Expose
    private String latest;
    @SerializedName("url_app")
    @Expose
    private String urlApp;

    public UpdateAppResponse() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ UpdateAppResponse copy$default(UpdateAppResponse updateAppResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateAppResponse.latest;
        }
        if ((i & 2) != 0) {
            str2 = updateAppResponse.urlApp;
        }
        return updateAppResponse.copy(str, str2);
    }

    public final String component1() {
        return this.latest;
    }

    public final String component2() {
        return this.urlApp;
    }

    public final UpdateAppResponse copy(String latest, String urlApp) {
        Intrinsics.checkNotNullParameter(latest, "latest");
        Intrinsics.checkNotNullParameter(urlApp, "urlApp");
        return new UpdateAppResponse(latest, urlApp);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UpdateAppResponse) {
            UpdateAppResponse updateAppResponse = (UpdateAppResponse) obj;
            return Intrinsics.areEqual(this.latest, updateAppResponse.latest) && Intrinsics.areEqual(this.urlApp, updateAppResponse.urlApp);
        }
        return false;
    }

    public int hashCode() {
        return (this.latest.hashCode() * 31) + this.urlApp.hashCode();
    }

    public String toString() {
        String str = this.latest;
        String str2 = this.urlApp;
        return "UpdateAppResponse(latest=" + str + ", urlApp=" + str2 + ")";
    }

    public UpdateAppResponse(String latest, String urlApp) {
        Intrinsics.checkNotNullParameter(latest, "latest");
        Intrinsics.checkNotNullParameter(urlApp, "urlApp");
        this.latest = latest;
        this.urlApp = urlApp;
    }

    public /* synthetic */ UpdateAppResponse(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }

    public final String getLatest() {
        return this.latest;
    }

    public final void setLatest(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.latest = str;
    }

    public final String getUrlApp() {
        return this.urlApp;
    }

    public final void setUrlApp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.urlApp = str;
    }
}
