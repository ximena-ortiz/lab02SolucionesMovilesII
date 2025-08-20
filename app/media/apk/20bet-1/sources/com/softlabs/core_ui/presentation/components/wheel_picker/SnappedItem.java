package com.softlabs.core_ui.presentation.components.wheel_picker;

import androidx.exifinterface.media.ExifInterface;
import com.softlabs.core_ui.presentation.components.wheel_picker.BaseSnappedItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SnappedItem.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/softlabs/core_ui/presentation/components/wheel_picker/SnappedItem;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/softlabs/core_ui/presentation/components/wheel_picker/BaseSnappedItem;", "", "snappedLocalTime", "snappedIndex", "", "(Lcom/softlabs/core_ui/presentation/components/wheel_picker/BaseSnappedItem;I)V", "getSnappedIndex", "()I", "getSnappedLocalTime", "()Lcom/softlabs/core_ui/presentation/components/wheel_picker/BaseSnappedItem;", "Lcom/softlabs/core_ui/presentation/components/wheel_picker/BaseSnappedItem;", "component1", "component2", "copy", "(Lcom/softlabs/core_ui/presentation/components/wheel_picker/BaseSnappedItem;I)Lcom/softlabs/core_ui/presentation/components/wheel_picker/SnappedItem;", "equals", "", "other", "hashCode", "toString", "", "core-ui_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SnappedItem<T extends BaseSnappedItem> {
    public static final int $stable = 0;
    private final int snappedIndex;
    private final T snappedLocalTime;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SnappedItem copy$default(SnappedItem snappedItem, BaseSnappedItem baseSnappedItem, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            baseSnappedItem = snappedItem.snappedLocalTime;
        }
        if ((i2 & 2) != 0) {
            i = snappedItem.snappedIndex;
        }
        return snappedItem.copy(baseSnappedItem, i);
    }

    public final T component1() {
        return this.snappedLocalTime;
    }

    public final int component2() {
        return this.snappedIndex;
    }

    public final SnappedItem<T> copy(T snappedLocalTime, int i) {
        Intrinsics.checkNotNullParameter(snappedLocalTime, "snappedLocalTime");
        return new SnappedItem<>(snappedLocalTime, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SnappedItem) {
            SnappedItem snappedItem = (SnappedItem) obj;
            return Intrinsics.areEqual(this.snappedLocalTime, snappedItem.snappedLocalTime) && this.snappedIndex == snappedItem.snappedIndex;
        }
        return false;
    }

    public int hashCode() {
        return (this.snappedLocalTime.hashCode() * 31) + this.snappedIndex;
    }

    public String toString() {
        T t = this.snappedLocalTime;
        int i = this.snappedIndex;
        return "SnappedItem(snappedLocalTime=" + t + ", snappedIndex=" + i + ")";
    }

    public SnappedItem(T snappedLocalTime, int i) {
        Intrinsics.checkNotNullParameter(snappedLocalTime, "snappedLocalTime");
        this.snappedLocalTime = snappedLocalTime;
        this.snappedIndex = i;
    }

    public final int getSnappedIndex() {
        return this.snappedIndex;
    }

    public final T getSnappedLocalTime() {
        return this.snappedLocalTime;
    }
}
