package d2;

import W0.z;
import java.util.Locale;
/* renamed from: d2.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0527g {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f4717a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f4718b = new String[64];

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f4719c = new String[256];

    static {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            String[] strArr = f4719c;
            if (i4 >= strArr.length) {
                break;
            }
            strArr[i4] = String.format("%8s", Integer.toBinaryString(i4)).replace(' ', '0');
            i4++;
        }
        String[] strArr2 = f4718b;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i5 = iArr[0];
        strArr2[i5 | 8] = z.h(new StringBuilder(), strArr2[i5], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i6 = 0; i6 < 3; i6++) {
            int i7 = iArr2[i6];
            int i8 = iArr[0];
            String[] strArr3 = f4718b;
            int i9 = i8 | i7;
            strArr3[i9] = strArr3[i8] + '|' + strArr3[i7];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i8]);
            sb.append('|');
            strArr3[i9 | 8] = z.h(sb, strArr3[i7], "|PADDED");
        }
        while (true) {
            String[] strArr4 = f4718b;
            if (i3 < strArr4.length) {
                if (strArr4[i3] == null) {
                    strArr4[i3] = f4719c[i3];
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public static String a(boolean z3, int i3, int i4, byte b3, byte b4) {
        String format;
        String str;
        String str2;
        String str3;
        if (b3 < 10) {
            format = f4717a[b3];
        } else {
            format = String.format("0x%02x", Byte.valueOf(b3));
        }
        if (b4 == 0) {
            str = "";
        } else {
            String[] strArr = f4719c;
            if (b3 != 2 && b3 != 3) {
                if (b3 != 4 && b3 != 6) {
                    if (b3 != 7 && b3 != 8) {
                        if (b4 < 64) {
                            str2 = f4718b[b4];
                        } else {
                            str2 = strArr[b4];
                        }
                        if (b3 == 5 && (b4 & 4) != 0) {
                            str = str2.replace("HEADERS", "PUSH_PROMISE");
                        } else if (b3 == 0 && (b4 & 32) != 0) {
                            str = str2.replace("PRIORITY", "COMPRESSED");
                        } else {
                            str = str2;
                        }
                    }
                } else if (b4 == 1) {
                    str = "ACK";
                } else {
                    str = strArr[b4];
                }
            }
            str = strArr[b4];
        }
        Locale locale = Locale.US;
        if (z3) {
            str3 = "<<";
        } else {
            str3 = ">>";
        }
        return String.format(locale, "%s 0x%08x %5d %-13s %s", str3, Integer.valueOf(i3), Integer.valueOf(i4), format, str);
    }
}
