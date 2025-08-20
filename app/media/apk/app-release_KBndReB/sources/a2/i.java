package A2;

import W0.z;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public abstract class i extends h {
    public static final int M(CharSequence charSequence) {
        kotlin.jvm.internal.i.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int N(int i3, String str, String string, boolean z3) {
        boolean regionMatches;
        kotlin.jvm.internal.i.e(str, "<this>");
        kotlin.jvm.internal.i.e(string, "string");
        if (!z3) {
            return str.indexOf(string, i3);
        }
        int length = str.length();
        if (i3 < 0) {
            i3 = 0;
        }
        int length2 = str.length();
        if (length > length2) {
            length = length2;
        }
        x2.d dVar = new x2.d(i3, length, 1);
        int i4 = dVar.f5957c;
        int i5 = dVar.f5956b;
        if ((i4 > 0 && i3 <= i5) || (i4 < 0 && i5 <= i3)) {
            while (true) {
                int length3 = string.length();
                if (!z3) {
                    regionMatches = string.regionMatches(0, str, i3, length3);
                } else {
                    regionMatches = string.regionMatches(z3, 0, str, i3, length3);
                }
                if (!regionMatches) {
                    if (i3 == i5) {
                        break;
                    }
                    i3 += i4;
                } else {
                    return i3;
                }
            }
        }
        return -1;
    }

    public static /* synthetic */ int O(int i3, String str, String str2, boolean z3) {
        if ((i3 & 4) != 0) {
            z3 = false;
        }
        return N(0, str, str2, z3);
    }

    public static boolean P(CharSequence charSequence) {
        kotlin.jvm.internal.i.e(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        x2.d dVar = new x2.d(0, charSequence.length() - 1, 1);
        if ((dVar instanceof Collection) && ((Collection) dVar).isEmpty()) {
            return true;
        }
        Iterator it = dVar.iterator();
        while (((x2.e) it).f5960c) {
            char charAt = charSequence.charAt(((x2.e) it).a());
            if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                return false;
            }
        }
        return true;
    }

    public static String Q(int i3, String str) {
        boolean z3;
        CharSequence charSequence;
        kotlin.jvm.internal.i.e(str, "<this>");
        if (i3 >= 0) {
            if (i3 <= str.length()) {
                charSequence = str.subSequence(0, str.length());
            } else {
                StringBuilder sb = new StringBuilder(i3);
                sb.append((CharSequence) str);
                int length = i3 - str.length();
                int i4 = 1;
                x2.d dVar = new x2.d(1, length, 1);
                int i5 = dVar.f5957c;
                int i6 = dVar.f5956b;
                if (i5 <= 0 ? 1 >= i6 : 1 <= i6) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    i4 = i6;
                }
                while (z3) {
                    if (i4 == i6) {
                        if (z3) {
                            z3 = false;
                        } else {
                            throw new NoSuchElementException();
                        }
                    } else {
                        i4 += i5;
                    }
                    sb.append(' ');
                }
                charSequence = sb;
            }
            return charSequence.toString();
        }
        throw new IllegalArgumentException(z.e("Desired length ", i3, " is less than zero."));
    }

    public static String R(String str, String str2, String newValue) {
        kotlin.jvm.internal.i.e(str, "<this>");
        kotlin.jvm.internal.i.e(newValue, "newValue");
        int N2 = N(0, str, str2, false);
        if (N2 >= 0) {
            int length = str2.length();
            int i3 = 1;
            if (length >= 1) {
                i3 = length;
            }
            int length2 = newValue.length() + (str.length() - length);
            if (length2 >= 0) {
                StringBuilder sb = new StringBuilder(length2);
                int i4 = 0;
                do {
                    sb.append((CharSequence) str, i4, N2);
                    sb.append(newValue);
                    i4 = N2 + length;
                    if (N2 >= str.length()) {
                        break;
                    }
                    N2 = N(N2 + i3, str, str2, false);
                } while (N2 > 0);
                sb.append((CharSequence) str, i4, str.length());
                String sb2 = sb.toString();
                kotlin.jvm.internal.i.d(sb2, "toString(...)");
                return sb2;
            }
            throw new OutOfMemoryError();
        }
        return str;
    }

    public static boolean S(String str, String prefix) {
        kotlin.jvm.internal.i.e(str, "<this>");
        kotlin.jvm.internal.i.e(prefix, "prefix");
        return str.startsWith(prefix);
    }

    public static String T(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.i.e(delimiter, "delimiter");
        kotlin.jvm.internal.i.e(missingDelimiterValue, "missingDelimiterValue");
        int O2 = O(6, str, delimiter, false);
        if (O2 != -1) {
            String substring = str.substring(delimiter.length() + O2, str.length());
            kotlin.jvm.internal.i.d(substring, "substring(...)");
            return substring;
        }
        return missingDelimiterValue;
    }

    public static String U(String missingDelimiterValue) {
        kotlin.jvm.internal.i.e(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.i.e(missingDelimiterValue, "missingDelimiterValue");
        int lastIndexOf = missingDelimiterValue.lastIndexOf(46, M(missingDelimiterValue));
        if (lastIndexOf != -1) {
            String substring = missingDelimiterValue.substring(lastIndexOf + 1, missingDelimiterValue.length());
            kotlin.jvm.internal.i.d(substring, "substring(...)");
            return substring;
        }
        return missingDelimiterValue;
    }
}
