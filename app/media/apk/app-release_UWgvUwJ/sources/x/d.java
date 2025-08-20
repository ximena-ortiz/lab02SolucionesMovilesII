package X;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import i.C0576b;
import i.k;
import j0.C0585a;
import java.util.ArrayList;
import java.util.Map;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class d extends zzbz {
    public static final Parcelable.Creator<d> CREATOR = new C0867G(24);

    /* renamed from: i  reason: collision with root package name */
    public static final C0576b f2217i;

    /* renamed from: a  reason: collision with root package name */
    public final int f2218a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f2219b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f2220c;
    public ArrayList d;

    /* renamed from: e  reason: collision with root package name */
    public ArrayList f2221e;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList f2222f;

    /* JADX WARN: Type inference failed for: r0v1, types: [i.k, i.b] */
    static {
        ?? kVar = new k();
        f2217i = kVar;
        kVar.put("registered", C0585a.h(2, "registered"));
        kVar.put("in_progress", C0585a.h(3, "in_progress"));
        kVar.put("success", C0585a.h(4, "success"));
        kVar.put("failed", C0585a.h(5, "failed"));
        kVar.put("escrowed", C0585a.h(6, "escrowed"));
    }

    public d(int i3, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5) {
        this.f2218a = i3;
        this.f2219b = arrayList;
        this.f2220c = arrayList2;
        this.d = arrayList3;
        this.f2221e = arrayList4;
        this.f2222f = arrayList5;
    }

    @Override // j0.AbstractC0586b
    public final Map getFieldMappings() {
        return f2217i;
    }

    @Override // j0.AbstractC0586b
    public final Object getFieldValue(C0585a c0585a) {
        switch (c0585a.f5274i) {
            case 1:
                return Integer.valueOf(this.f2218a);
            case 2:
                return this.f2219b;
            case 3:
                return this.f2220c;
            case 4:
                return this.d;
            case 5:
                return this.f2221e;
            case 6:
                return this.f2222f;
            default:
                throw new IllegalStateException("Unknown SafeParcelable id=" + c0585a.f5274i);
        }
    }

    @Override // j0.AbstractC0586b
    public final boolean isFieldSet(C0585a c0585a) {
        return true;
    }

    @Override // j0.AbstractC0586b
    public final void setStringsInternal(C0585a c0585a, String str, ArrayList arrayList) {
        int i3 = c0585a.f5274i;
        if (i3 != 2) {
            if (i3 != 3) {
                if (i3 != 4) {
                    if (i3 != 5) {
                        if (i3 == 6) {
                            this.f2222f = arrayList;
                            return;
                        }
                        throw new IllegalArgumentException(String.format("Field with id=%d is not known to be a string list.", Integer.valueOf(i3)));
                    }
                    this.f2221e = arrayList;
                    return;
                }
                this.d = arrayList;
                return;
            }
            this.f2220c = arrayList;
            return;
        }
        this.f2219b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f2218a);
        AbstractC0822g.E(parcel, 2, this.f2219b);
        AbstractC0822g.E(parcel, 3, this.f2220c);
        AbstractC0822g.E(parcel, 4, this.d);
        AbstractC0822g.E(parcel, 5, this.f2221e);
        AbstractC0822g.E(parcel, 6, this.f2222f);
        AbstractC0822g.L(H2, parcel);
    }
}
