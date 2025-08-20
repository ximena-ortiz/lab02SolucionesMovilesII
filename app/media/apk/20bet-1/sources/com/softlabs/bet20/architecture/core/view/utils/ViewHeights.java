package com.softlabs.bet20.architecture.core.view.utils;

import io.sentry.protocol.ViewHierarchyNode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ViewUtils.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/utils/ViewHeights;", "", ViewHierarchyNode.JsonKeys.HEIGHT, "", "(Ljava/lang/String;II)V", "getHeight", "()I", "BOTTOM_BAR_HEIGHT", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
final class ViewHeights {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ViewHeights[] $VALUES;
    public static final ViewHeights BOTTOM_BAR_HEIGHT = new ViewHeights("BOTTOM_BAR_HEIGHT", 0, 66);
    private final int height;

    private static final /* synthetic */ ViewHeights[] $values() {
        return new ViewHeights[]{BOTTOM_BAR_HEIGHT};
    }

    public static EnumEntries<ViewHeights> getEntries() {
        return $ENTRIES;
    }

    public static ViewHeights valueOf(String str) {
        return (ViewHeights) Enum.valueOf(ViewHeights.class, str);
    }

    public static ViewHeights[] values() {
        return (ViewHeights[]) $VALUES.clone();
    }

    private ViewHeights(String str, int i, int i2) {
        this.height = i2;
    }

    public final int getHeight() {
        return this.height;
    }

    static {
        ViewHeights[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
