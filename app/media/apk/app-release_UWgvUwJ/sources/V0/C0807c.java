package v0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import w0.AbstractC0822g;
/* renamed from: v0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0807c extends AbstractC0557a {
    public static final Parcelable.Creator<C0807c> CREATOR = new u0.i(9);

    /* renamed from: e  reason: collision with root package name */
    public static final t f5856e = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final List f5857a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5858b;

    /* renamed from: c  reason: collision with root package name */
    public final List f5859c;
    public String d;

    public C0807c(ArrayList arrayList, String str, ArrayList arrayList2, String str2) {
        boolean z3;
        List unmodifiableList;
        F.i(arrayList, "transitions can't be null");
        if (arrayList.size() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.a("transitions can't be empty.", z3);
        TreeSet treeSet = new TreeSet(f5856e);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0806b c0806b = (C0806b) it.next();
            boolean add = treeSet.add(c0806b);
            F.a("Found duplicated transition: " + c0806b + ".", add);
        }
        this.f5857a = Collections.unmodifiableList(arrayList);
        this.f5858b = str;
        if (arrayList2 == null) {
            unmodifiableList = Collections.emptyList();
        } else {
            unmodifiableList = Collections.unmodifiableList(arrayList2);
        }
        this.f5859c = unmodifiableList;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0807c.class == obj.getClass()) {
            C0807c c0807c = (C0807c) obj;
            if (F.k(this.f5857a, c0807c.f5857a) && F.k(this.f5858b, c0807c.f5858b) && F.k(this.d, c0807c.d) && F.k(this.f5859c, c0807c.f5859c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3;
        int i4;
        int hashCode = this.f5857a.hashCode() * 31;
        int i5 = 0;
        String str = this.f5858b;
        if (str != null) {
            i3 = str.hashCode();
        } else {
            i3 = 0;
        }
        int i6 = (hashCode + i3) * 31;
        List list = this.f5859c;
        if (list != null) {
            i4 = list.hashCode();
        } else {
            i4 = 0;
        }
        int i7 = (i6 + i4) * 31;
        String str2 = this.d;
        if (str2 != null) {
            i5 = str2.hashCode();
        }
        return i7 + i5;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f5857a);
        String valueOf2 = String.valueOf(this.f5859c);
        String str = this.d;
        return "ActivityTransitionRequest [mTransitions=" + valueOf + ", mTag='" + this.f5858b + "', mClients=" + valueOf2 + ", mAttributionTag=" + str + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        F.h(parcel);
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.G(parcel, 1, this.f5857a, false);
        AbstractC0822g.C(parcel, 2, this.f5858b, false);
        AbstractC0822g.G(parcel, 3, this.f5859c, false);
        AbstractC0822g.C(parcel, 4, this.d, false);
        AbstractC0822g.L(H2, parcel);
    }
}
