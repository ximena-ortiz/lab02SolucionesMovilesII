package com.softlabs.bet20.architecture.features.deep_links;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DeepLinkPath.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/deep_links/DeepLinkPath;", "", "pathPrefix", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getPathPrefix", "()Ljava/lang/String;", "SharedCoupon", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DeepLinkPath {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DeepLinkPath[] $VALUES;
    public static final DeepLinkPath SharedCoupon = new DeepLinkPath("SharedCoupon", 0, "shared-coupon");
    private final String pathPrefix;

    private static final /* synthetic */ DeepLinkPath[] $values() {
        return new DeepLinkPath[]{SharedCoupon};
    }

    public static EnumEntries<DeepLinkPath> getEntries() {
        return $ENTRIES;
    }

    public static DeepLinkPath valueOf(String str) {
        return (DeepLinkPath) Enum.valueOf(DeepLinkPath.class, str);
    }

    public static DeepLinkPath[] values() {
        return (DeepLinkPath[]) $VALUES.clone();
    }

    private DeepLinkPath(String str, int i, String str2) {
        this.pathPrefix = str2;
    }

    public final String getPathPrefix() {
        return this.pathPrefix;
    }

    static {
        DeepLinkPath[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
