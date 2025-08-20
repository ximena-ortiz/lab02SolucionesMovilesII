package com.softlabs.bet20.architecture.core.view.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ViewUtils.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/utils/ViewBottomMargins;", "", "margin", "", "(Ljava/lang/String;II)V", "getMargin", "()I", "SNACK_MARGINS_WITH_FAB", "SNACK_MARGINS", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
final class ViewBottomMargins {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ViewBottomMargins[] $VALUES;
    private final int margin;
    public static final ViewBottomMargins SNACK_MARGINS_WITH_FAB = new ViewBottomMargins("SNACK_MARGINS_WITH_FAB", 0, 88);
    public static final ViewBottomMargins SNACK_MARGINS = new ViewBottomMargins("SNACK_MARGINS", 1, 24);

    private static final /* synthetic */ ViewBottomMargins[] $values() {
        return new ViewBottomMargins[]{SNACK_MARGINS_WITH_FAB, SNACK_MARGINS};
    }

    public static EnumEntries<ViewBottomMargins> getEntries() {
        return $ENTRIES;
    }

    public static ViewBottomMargins valueOf(String str) {
        return (ViewBottomMargins) Enum.valueOf(ViewBottomMargins.class, str);
    }

    public static ViewBottomMargins[] values() {
        return (ViewBottomMargins[]) $VALUES.clone();
    }

    private ViewBottomMargins(String str, int i, int i2) {
        this.margin = i2;
    }

    public final int getMargin() {
        return this.margin;
    }

    static {
        ViewBottomMargins[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
