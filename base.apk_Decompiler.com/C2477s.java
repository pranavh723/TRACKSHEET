package n;

import L3.a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import n5.h;

/* renamed from: n.s  reason: case insensitive filesystem */
public abstract /* synthetic */ class C2477s {
    public static /* synthetic */ int a(int i6) {
        int i7 = 1;
        if (i6 != 1) {
            i7 = 2;
            if (i6 != 2) {
                i7 = 3;
                if (i6 != 3) {
                    if (i6 == 4) {
                        return 4;
                    }
                    throw null;
                }
            }
        }
        return i7;
    }

    public static int b(long j, int i6, int i7) {
        return (Long.hashCode(j) + i6) * i7;
    }

    public static String c(int i6, String str) {
        return str + i6;
    }

    public static String d(String str, String str2) {
        return str + str2;
    }

    public static String e(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String f(String str, StringBuilder sb) {
        return str + sb;
    }

    public static String g(StringBuilder sb, int i6, String str) {
        sb.append(i6);
        sb.append(str);
        return sb.toString();
    }

    public static String h(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder i(int i6, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i6);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder j(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder k(String str, int i6, String str2, int i7, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i6);
        sb.append(str2);
        sb.append(i7);
        sb.append(str3);
        return sb;
    }

    public static HashMap l(Class cls, a aVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, aVar);
        return hashMap;
    }

    public static Map m(HashMap hashMap) {
        return Collections.unmodifiableMap(new HashMap(hashMap));
    }

    public static /* synthetic */ void n(int i6) {
        if (i6 == 0) {
            NullPointerException nullPointerException = new NullPointerException();
            h.h(nullPointerException, h.class.getName());
            throw nullPointerException;
        }
    }

    public static /* synthetic */ void o(int i6, String str) {
        if (i6 == 0) {
            NullPointerException nullPointerException = new NullPointerException(h.g(str));
            h.h(nullPointerException, h.class.getName());
            throw nullPointerException;
        }
    }

    public static /* synthetic */ String p(int i6) {
        switch (i6) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String q(int i6) {
        switch (i6) {
            case 1:
                return "NULL_VALUE";
            case 2:
                return "BOOLEAN_VALUE";
            case 3:
                return "INTEGER_VALUE";
            case 4:
                return "DOUBLE_VALUE";
            case 5:
                return "TIMESTAMP_VALUE";
            case 6:
                return "STRING_VALUE";
            case 7:
                return "BYTES_VALUE";
            case 8:
                return "REFERENCE_VALUE";
            case 9:
                return "GEO_POINT_VALUE";
            case 10:
                return "ARRAY_VALUE";
            case 11:
                return "MAP_VALUE";
            case 12:
                return "VALUETYPE_NOT_SET";
            default:
                return "null";
        }
    }
}
