package androidx.core.graphics.drawable;

import I.a;
import I.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        int i3 = iconCompat.f3351a;
        if (aVar.e(1)) {
            i3 = ((b) aVar).f696e.readInt();
        }
        iconCompat.f3351a = i3;
        byte[] bArr = iconCompat.f3353c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f696e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f3353c = bArr;
        iconCompat.d = aVar.f(iconCompat.d, 3);
        int i4 = iconCompat.f3354e;
        if (aVar.e(4)) {
            i4 = ((b) aVar).f696e.readInt();
        }
        iconCompat.f3354e = i4;
        int i5 = iconCompat.f3355f;
        if (aVar.e(5)) {
            i5 = ((b) aVar).f696e.readInt();
        }
        iconCompat.f3355f = i5;
        iconCompat.f3356g = (ColorStateList) aVar.f(iconCompat.f3356g, 6);
        String str = iconCompat.f3358i;
        if (aVar.e(7)) {
            str = ((b) aVar).f696e.readString();
        }
        iconCompat.f3358i = str;
        String str2 = iconCompat.f3359j;
        if (aVar.e(8)) {
            str2 = ((b) aVar).f696e.readString();
        }
        iconCompat.f3359j = str2;
        iconCompat.f3357h = PorterDuff.Mode.valueOf(iconCompat.f3358i);
        switch (iconCompat.f3351a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable != null) {
                    iconCompat.f3352b = parcelable;
                    break;
                } else {
                    throw new IllegalArgumentException("Invalid icon");
                }
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.f3352b = parcelable2;
                    break;
                } else {
                    byte[] bArr3 = iconCompat.f3353c;
                    iconCompat.f3352b = bArr3;
                    iconCompat.f3351a = 3;
                    iconCompat.f3354e = 0;
                    iconCompat.f3355f = bArr3.length;
                    break;
                }
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.f3353c, Charset.forName("UTF-16"));
                iconCompat.f3352b = str3;
                if (iconCompat.f3351a == 2 && iconCompat.f3359j == null) {
                    iconCompat.f3359j = str3.split(":", -1)[0];
                    break;
                }
                break;
            case 3:
                iconCompat.f3352b = iconCompat.f3353c;
                break;
        }
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f3358i = iconCompat.f3357h.name();
        switch (iconCompat.f3351a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.f3352b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.f3352b;
                break;
            case 2:
                iconCompat.f3353c = ((String) iconCompat.f3352b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f3353c = (byte[]) iconCompat.f3352b;
                break;
            case 4:
            case 6:
                iconCompat.f3353c = iconCompat.f3352b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i3 = iconCompat.f3351a;
        if (-1 != i3) {
            aVar.h(1);
            ((b) aVar).f696e.writeInt(i3);
        }
        byte[] bArr = iconCompat.f3353c;
        if (bArr != null) {
            aVar.h(2);
            int length = bArr.length;
            Parcel parcel = ((b) aVar).f696e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            aVar.h(3);
            ((b) aVar).f696e.writeParcelable(parcelable, 0);
        }
        int i4 = iconCompat.f3354e;
        if (i4 != 0) {
            aVar.h(4);
            ((b) aVar).f696e.writeInt(i4);
        }
        int i5 = iconCompat.f3355f;
        if (i5 != 0) {
            aVar.h(5);
            ((b) aVar).f696e.writeInt(i5);
        }
        ColorStateList colorStateList = iconCompat.f3356g;
        if (colorStateList != null) {
            aVar.h(6);
            ((b) aVar).f696e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f3358i;
        if (str != null) {
            aVar.h(7);
            ((b) aVar).f696e.writeString(str);
        }
        String str2 = iconCompat.f3359j;
        if (str2 != null) {
            aVar.h(8);
            ((b) aVar).f696e.writeString(str2);
        }
    }
}
