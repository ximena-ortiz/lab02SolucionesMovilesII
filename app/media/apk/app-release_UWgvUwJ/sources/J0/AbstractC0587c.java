package j0;

import com.google.android.gms.common.internal.F;
import f0.InterfaceC0558b;
/* renamed from: j0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0587c extends AbstractC0586b implements InterfaceC0558b {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!getClass().isInstance(obj)) {
            return false;
        }
        AbstractC0586b abstractC0586b = (AbstractC0586b) obj;
        for (C0585a c0585a : getFieldMappings().values()) {
            if (isFieldSet(c0585a)) {
                if (!abstractC0586b.isFieldSet(c0585a) || !F.k(getFieldValue(c0585a), abstractC0586b.getFieldValue(c0585a))) {
                    return false;
                }
            } else if (abstractC0586b.isFieldSet(c0585a)) {
                return false;
            }
        }
        return true;
    }

    @Override // j0.AbstractC0586b
    public Object getValueObject(String str) {
        return null;
    }

    public int hashCode() {
        int i3 = 0;
        for (C0585a c0585a : getFieldMappings().values()) {
            if (isFieldSet(c0585a)) {
                Object fieldValue = getFieldValue(c0585a);
                F.h(fieldValue);
                i3 = (i3 * 31) + fieldValue.hashCode();
            }
        }
        return i3;
    }

    @Override // j0.AbstractC0586b
    public boolean isPrimitiveFieldSet(String str) {
        return false;
    }
}
