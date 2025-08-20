package com.softlabs.network.model.response.language;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Translations.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012.\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u0003j\u0002`\u0005¢\u0006\u0002\u0010\u0006J1\u0010\t\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u0003j\u0002`\u0005HÆ\u0003J;\u0010\n\u001a\u00020\u000020\b\u0002\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u0003j\u0002`\u0005HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R9\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u0003j\u0002`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/softlabs/network/model/response/language/Translations;", "", "data", "Ljava/util/HashMap;", "", "Lcom/softlabs/network/model/response/language/AppTranslations;", "(Ljava/util/HashMap;)V", "getData", "()Ljava/util/HashMap;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Translations {
    private final HashMap<String, HashMap<String, HashMap<String, String>>> data;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Translations copy$default(Translations translations, HashMap hashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            hashMap = translations.data;
        }
        return translations.copy(hashMap);
    }

    public final HashMap<String, HashMap<String, HashMap<String, String>>> component1() {
        return this.data;
    }

    public final Translations copy(HashMap<String, HashMap<String, HashMap<String, String>>> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new Translations(data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Translations) && Intrinsics.areEqual(this.data, ((Translations) obj).data);
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        HashMap<String, HashMap<String, HashMap<String, String>>> hashMap = this.data;
        return "Translations(data=" + hashMap + ")";
    }

    public Translations(HashMap<String, HashMap<String, HashMap<String, String>>> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    public final HashMap<String, HashMap<String, HashMap<String, String>>> getData() {
        return this.data;
    }
}
