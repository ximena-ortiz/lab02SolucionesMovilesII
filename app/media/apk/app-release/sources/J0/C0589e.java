package j0;

import android.os.Parcel;
import android.os.Parcelable;
import i0.C0579b;
import n1.H0;
import p0.AbstractC0708h;
/* renamed from: j0.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0589e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int Y2 = AbstractC0708h.Y(parcel);
        int i3 = 0;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        boolean z4 = false;
        int i6 = 0;
        String str = null;
        String str2 = null;
        C0579b c0579b = null;
        while (parcel.dataPosition() < Y2) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    i3 = AbstractC0708h.M(readInt, parcel);
                    break;
                case 2:
                    i4 = AbstractC0708h.M(readInt, parcel);
                    break;
                case 3:
                    z3 = AbstractC0708h.F(readInt, parcel);
                    break;
                case 4:
                    i5 = AbstractC0708h.M(readInt, parcel);
                    break;
                case 5:
                    z4 = AbstractC0708h.F(readInt, parcel);
                    break;
                case 6:
                    str = AbstractC0708h.l(readInt, parcel);
                    break;
                case 7:
                    i6 = AbstractC0708h.M(readInt, parcel);
                    break;
                case '\b':
                    str2 = AbstractC0708h.l(readInt, parcel);
                    break;
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    c0579b = (C0579b) AbstractC0708h.k(parcel, readInt, C0579b.CREATOR);
                    break;
                default:
                    AbstractC0708h.U(readInt, parcel);
                    break;
            }
        }
        AbstractC0708h.q(Y2, parcel);
        return new C0585a(i3, i4, z3, i5, z4, str, i6, str2, c0579b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new C0585a[i3];
    }
}
