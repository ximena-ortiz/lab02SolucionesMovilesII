package o2;

import C1.AbstractC0046i;
import java.io.Serializable;
import k2.AbstractC0600c;
import kotlin.jvm.internal.i;
/* loaded from: classes.dex */
public final class b extends AbstractC0600c implements a, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Enum[] f5552a;

    public b(Enum[] entries) {
        i.e(entries, "entries");
        this.f5552a = entries;
    }

    @Override // k2.AbstractC0600c, java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        Enum r02;
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum element = (Enum) obj;
        i.e(element, "element");
        int ordinal = element.ordinal();
        Enum[] enumArr = this.f5552a;
        i.e(enumArr, "<this>");
        if (ordinal >= 0 && ordinal <= enumArr.length - 1) {
            r02 = enumArr[ordinal];
        } else {
            r02 = null;
        }
        if (r02 != element) {
            return false;
        }
        return true;
    }

    @Override // k2.AbstractC0600c
    public final int f() {
        return this.f5552a.length;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        Enum[] enumArr = this.f5552a;
        int length = enumArr.length;
        if (i3 >= 0 && i3 < length) {
            return enumArr[i3];
        }
        throw new IndexOutOfBoundsException(AbstractC0046i.d("index: ", i3, length, ", size: "));
    }

    @Override // k2.AbstractC0600c, java.util.List
    public final int indexOf(Object obj) {
        Enum r22;
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        i.e(element, "element");
        int ordinal = element.ordinal();
        Enum[] enumArr = this.f5552a;
        i.e(enumArr, "<this>");
        if (ordinal >= 0 && ordinal <= enumArr.length - 1) {
            r22 = enumArr[ordinal];
        } else {
            r22 = null;
        }
        if (r22 != element) {
            return -1;
        }
        return ordinal;
    }

    @Override // k2.AbstractC0600c, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        i.e(element, "element");
        return indexOf(element);
    }
}
