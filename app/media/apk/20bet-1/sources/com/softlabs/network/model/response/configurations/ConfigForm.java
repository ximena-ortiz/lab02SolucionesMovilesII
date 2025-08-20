package com.softlabs.network.model.response.configurations;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConfigRegistration.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012.\u0010\u0006\u001a*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\nHÆ\u0003JO\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u000520\b\u0002\u0010\u0006\u001a*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\nHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR9\u0010\u0006\u001a*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/softlabs/network/model/response/configurations/ConfigForm;", "", "name", "", "default", "Lcom/softlabs/network/model/response/configurations/Default;", FirebaseAnalytics.Param.ITEMS, "Ljava/util/HashMap;", "", "Lcom/softlabs/network/model/response/configurations/LimitsItem;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Lcom/softlabs/network/model/response/configurations/Default;Ljava/util/HashMap;)V", "getDefault", "()Lcom/softlabs/network/model/response/configurations/Default;", "getItems", "()Ljava/util/HashMap;", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ConfigForm {

    /* renamed from: default  reason: not valid java name */
    private final Default f120default;
    private final HashMap<String, List<LimitsItem>> items;
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConfigForm copy$default(ConfigForm configForm, String str, Default r2, HashMap hashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = configForm.name;
        }
        if ((i & 2) != 0) {
            r2 = configForm.f120default;
        }
        if ((i & 4) != 0) {
            hashMap = configForm.items;
        }
        return configForm.copy(str, r2, hashMap);
    }

    public final String component1() {
        return this.name;
    }

    public final Default component2() {
        return this.f120default;
    }

    public final HashMap<String, List<LimitsItem>> component3() {
        return this.items;
    }

    public final ConfigForm copy(String name, Default r3, HashMap<String, List<LimitsItem>> items) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(r3, "default");
        Intrinsics.checkNotNullParameter(items, "items");
        return new ConfigForm(name, r3, items);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConfigForm) {
            ConfigForm configForm = (ConfigForm) obj;
            return Intrinsics.areEqual(this.name, configForm.name) && Intrinsics.areEqual(this.f120default, configForm.f120default) && Intrinsics.areEqual(this.items, configForm.items);
        }
        return false;
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.f120default.hashCode()) * 31) + this.items.hashCode();
    }

    public String toString() {
        String str = this.name;
        Default r1 = this.f120default;
        HashMap<String, List<LimitsItem>> hashMap = this.items;
        return "ConfigForm(name=" + str + ", default=" + r1 + ", items=" + hashMap + ")";
    }

    public ConfigForm(String name, Default r3, HashMap<String, List<LimitsItem>> items) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(r3, "default");
        Intrinsics.checkNotNullParameter(items, "items");
        this.name = name;
        this.f120default = r3;
        this.items = items;
    }

    public final String getName() {
        return this.name;
    }

    public final Default getDefault() {
        return this.f120default;
    }

    public final HashMap<String, List<LimitsItem>> getItems() {
        return this.items;
    }
}
