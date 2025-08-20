package a2;

import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* renamed from: a2.z0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0323z0 {

    /* renamed from: a  reason: collision with root package name */
    public static final long f3341a = TimeUnit.SECONDS.toNanos(1);

    public static void a(List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!(list.get(i3) instanceof Map)) {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", list.get(i3), Integer.valueOf(i3), list));
            }
        }
    }

    public static Boolean b(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, str, map));
    }

    public static List c(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", obj, str, map));
    }

    public static List d(Map map, String str) {
        List c3 = c(map, str);
        if (c3 == null) {
            return null;
        }
        for (int i3 = 0; i3 < c3.size(); i3++) {
            if (!(c3.get(i3) instanceof String)) {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", c3.get(i3), Integer.valueOf(i3), c3));
            }
        }
        return c3;
    }

    public static Double e(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof String) {
            try {
                return Double.valueOf(Double.parseDouble((String) obj));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a double", obj, str));
            }
        }
        throw new IllegalArgumentException(String.format("value '%s' for key '%s' in '%s' is not a number", obj, str, map));
    }

    public static Integer f(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            Double d = (Double) obj;
            int intValue = d.intValue();
            if (intValue == d.doubleValue()) {
                return Integer.valueOf(intValue);
            }
            throw new ClassCastException("Number expected to be integer: " + d);
        } else if (obj instanceof String) {
            try {
                return Integer.valueOf(Integer.parseInt((String) obj));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
            }
        } else {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", obj, str));
        }
    }

    public static Map g(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", obj, str, map));
    }

    public static String h(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", obj, str, map));
    }

    public static Long i(Map map, String str) {
        String h3 = h(map, str);
        if (h3 == null) {
            return null;
        }
        try {
            return Long.valueOf(k(h3));
        } catch (ParseException e3) {
            throw new RuntimeException(e3);
        }
    }

    public static long j(int i3, long j3) {
        long j4;
        boolean z3;
        boolean z4;
        int i4;
        boolean z5;
        int i5 = i3;
        long j5 = i5;
        long j6 = f3341a;
        boolean z6 = true;
        if (j5 > (-j6) && j5 < j6) {
            j4 = j3;
        } else {
            long j7 = j5 / j6;
            j4 = j3 + j7;
            if ((j3 ^ j7) < 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((j3 ^ j4) >= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z3 | z4) {
                i5 = (int) (j5 % j6);
            } else {
                throw new ArithmeticException("overflow: checkedAdd(" + j3 + ", " + j7 + ")");
            }
        }
        if (j4 > 0 && i5 < 0) {
            i5 = (int) (i5 + j6);
            j4--;
        }
        if (j4 < 0 && i5 > 0) {
            i5 = (int) (i5 - j6);
            j4++;
        }
        if (j4 >= -315576000000L && j4 <= 315576000000L) {
            long j8 = i5;
            if (j8 >= -999999999 && j8 < j6 && ((j4 >= 0 && i5 >= 0) || (i4 <= 0 && i5 <= 0))) {
                long nanos = TimeUnit.SECONDS.toNanos(j4);
                long j9 = i5;
                long j10 = nanos + j9;
                if ((j9 ^ nanos) < 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((nanos ^ j10) < 0) {
                    z6 = false;
                }
                if (!(z5 | z6)) {
                    return ((j10 >>> 63) ^ 1) + Long.MAX_VALUE;
                }
                return j10;
            }
        }
        throw new IllegalArgumentException("Duration is not valid. See proto definition for valid values. Seconds (" + j4 + ") must be in range [-315,576,000,000, +315,576,000,000]. Nanos (" + i5 + ") must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds");
    }

    public static long k(String str) {
        boolean z3;
        String str2;
        int i3;
        if (!str.isEmpty() && str.charAt(str.length() - 1) == 's') {
            if (str.charAt(0) == '-') {
                str = str.substring(1);
                z3 = true;
            } else {
                z3 = false;
            }
            String substring = str.substring(0, str.length() - 1);
            int indexOf = substring.indexOf(46);
            if (indexOf != -1) {
                str2 = substring.substring(indexOf + 1);
                substring = substring.substring(0, indexOf);
            } else {
                str2 = "";
            }
            long parseLong = Long.parseLong(substring);
            if (str2.isEmpty()) {
                i3 = 0;
            } else {
                i3 = 0;
                for (int i4 = 0; i4 < 9; i4++) {
                    i3 *= 10;
                    if (i4 < str2.length()) {
                        if (str2.charAt(i4) >= '0' && str2.charAt(i4) <= '9') {
                            i3 = (str2.charAt(i4) - '0') + i3;
                        } else {
                            throw new ParseException("Invalid nanoseconds.", 0);
                        }
                    }
                }
            }
            if (parseLong >= 0) {
                if (z3) {
                    parseLong = -parseLong;
                    i3 = -i3;
                }
                try {
                    return j(i3, parseLong);
                } catch (IllegalArgumentException unused) {
                    throw new ParseException("Duration value is out of range.", 0);
                }
            }
            throw new ParseException("Invalid duration string: ".concat(str), 0);
        }
        throw new ParseException("Invalid duration string: ".concat(str), 0);
    }
}
