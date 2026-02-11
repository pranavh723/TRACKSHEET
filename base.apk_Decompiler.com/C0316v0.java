package O4;

import A.d;
import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import n.C2477s;

/* renamed from: O4.v0  reason: case insensitive filesystem */
public abstract class C0316v0 {

    /* renamed from: a  reason: collision with root package name */
    public static final long f4280a = TimeUnit.SECONDS.toNanos(1);

    public static void a(List list) {
        int i6 = 0;
        while (i6 < list.size()) {
            if (list.get(i6) instanceof Map) {
                i6++;
            } else {
                throw new ClassCastException(String.format(Locale.US, "value %s for idx %d in %s is not object", new Object[]{list.get(i6), Integer.valueOf(i6), list}));
            }
        }
    }

    public static Boolean b(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", new Object[]{obj, str, map}));
    }

    public static List c(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof List) {
            return (List) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not List", new Object[]{obj, str, map}));
    }

    public static List d(String str, Map map) {
        List c2 = c(str, map);
        if (c2 == null) {
            return null;
        }
        int i6 = 0;
        while (i6 < c2.size()) {
            if (c2.get(i6) instanceof String) {
                i6++;
            } else {
                throw new ClassCastException(String.format(Locale.US, "value '%s' for idx %d in '%s' is not string", new Object[]{c2.get(i6), Integer.valueOf(i6), c2}));
            }
        }
        return c2;
    }

    public static Double e(String str, Map map) {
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
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not a double", new Object[]{obj, str}));
            }
        } else {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' in '%s' is not a number", new Object[]{obj, str, map}));
        }
    }

    public static Integer f(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Double) {
            Double d6 = (Double) obj;
            int intValue = d6.intValue();
            if (((double) intValue) == d6.doubleValue()) {
                return Integer.valueOf(intValue);
            }
            throw new ClassCastException("Number expected to be integer: " + d6);
        } else if (obj instanceof String) {
            try {
                return Integer.valueOf(Integer.parseInt((String) obj));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", new Object[]{obj, str}));
            }
        } else {
            throw new IllegalArgumentException(String.format("value '%s' for key '%s' is not an integer", new Object[]{obj, str}));
        }
    }

    public static Map g(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not object", new Object[]{obj, str, map}));
    }

    public static String h(String str, Map map) {
        if (!map.containsKey(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not String", new Object[]{obj, str, map}));
    }

    public static Long i(String str, Map map) {
        String h6 = h(str, map);
        if (h6 == null) {
            return null;
        }
        try {
            return Long.valueOf(k(h6));
        } catch (ParseException e4) {
            throw new RuntimeException(e4);
        }
    }

    public static long j(long j, int i6) {
        long j5;
        int i7;
        int i8;
        boolean z3;
        boolean z6;
        boolean z7;
        long j6 = j;
        int i9 = i6;
        long j7 = (long) i9;
        long j8 = f4280a;
        boolean z8 = true;
        if (j7 <= (-j8) || j7 >= j8) {
            long j9 = j7 / j8;
            j5 = j6 + j9;
            if ((j6 ^ j9) < 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if ((j6 ^ j5) >= 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z6 || z7) {
                i7 = (int) (j7 % j8);
            } else {
                throw new ArithmeticException(d.m(C2477s.j(j6, "overflow: checkedAdd(", ", "), j9, ")"));
            }
        } else {
            j5 = j6;
            i7 = i9;
        }
        if (j5 > 0 && i7 < 0) {
            i7 = (int) (((long) i7) + j8);
            j5--;
        }
        if (j5 < 0 && i7 > 0) {
            i7 = (int) (((long) i7) - j8);
            j5++;
        }
        if (j5 >= -315576000000L && j5 <= 315576000000L) {
            long j10 = (long) i7;
            if (j10 >= -999999999 && j10 < j8 && ((j5 >= 0 && i7 >= 0) || (i8 <= 0 && i7 <= 0))) {
                long nanos = TimeUnit.SECONDS.toNanos(j5);
                long j11 = (long) i7;
                long j12 = nanos + j11;
                if ((j11 ^ nanos) < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((nanos ^ j12) < 0) {
                    z8 = false;
                }
                if (z3 || z8) {
                    return j12;
                }
                return ((j12 >>> 63) ^ 1) + Long.MAX_VALUE;
            }
        }
        throw new IllegalArgumentException("Duration is not valid. See proto definition for valid values. Seconds (" + j5 + ") must be in range [-315,576,000,000, +315,576,000,000]. Nanos (" + i7 + ") must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds");
    }

    public static long k(String str) {
        boolean z3;
        String str2;
        int i6;
        if (str.isEmpty() || str.charAt(str.length() - 1) != 's') {
            throw new ParseException("Invalid duration string: ".concat(str), 0);
        }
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
            i6 = 0;
        } else {
            i6 = 0;
            for (int i7 = 0; i7 < 9; i7++) {
                i6 *= 10;
                if (i7 < str2.length()) {
                    if (str2.charAt(i7) < '0' || str2.charAt(i7) > '9') {
                        throw new ParseException("Invalid nanoseconds.", 0);
                    }
                    i6 = (str2.charAt(i7) - '0') + i6;
                }
            }
        }
        if (parseLong >= 0) {
            if (z3) {
                parseLong = -parseLong;
                i6 = -i6;
            }
            try {
                return j(parseLong, i6);
            } catch (IllegalArgumentException unused) {
                throw new ParseException("Duration value is out of range.", 0);
            }
        } else {
            throw new ParseException("Invalid duration string: ".concat(str), 0);
        }
    }
}
