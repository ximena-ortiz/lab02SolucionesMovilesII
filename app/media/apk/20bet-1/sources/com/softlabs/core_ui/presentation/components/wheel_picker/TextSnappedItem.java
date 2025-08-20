package com.softlabs.core_ui.presentation.components.wheel_picker;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SnappedItem.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/core_ui/presentation/components/wheel_picker/TextSnappedItem;", "Lcom/softlabs/core_ui/presentation/components/wheel_picker/BaseSnappedItem;", "text", "", "id", "", "(Ljava/lang/String;I)V", "getId", "()I", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "core-ui_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TextSnappedItem implements BaseSnappedItem {
    public static final int $stable = 0;
    private final int id;
    private final String text;

    public static /* synthetic */ TextSnappedItem copy$default(TextSnappedItem textSnappedItem, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = textSnappedItem.text;
        }
        if ((i2 & 2) != 0) {
            i = textSnappedItem.id;
        }
        return textSnappedItem.copy(str, i);
    }

    public final String component1() {
        return this.text;
    }

    public final int component2() {
        return this.id;
    }

    public final TextSnappedItem copy(String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new TextSnappedItem(text, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextSnappedItem) {
            TextSnappedItem textSnappedItem = (TextSnappedItem) obj;
            return Intrinsics.areEqual(this.text, textSnappedItem.text) && this.id == textSnappedItem.id;
        }
        return false;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.id;
    }

    public String toString() {
        String str = this.text;
        int i = this.id;
        return "TextSnappedItem(text=" + str + ", id=" + i + ")";
    }

    public TextSnappedItem(String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.id = i;
    }

    public final int getId() {
        return this.id;
    }

    @Override // com.softlabs.core_ui.presentation.components.wheel_picker.BaseSnappedItem
    public String getText() {
        return this.text;
    }
}
