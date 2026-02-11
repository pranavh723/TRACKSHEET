package n5;

import Y4.a;
import java.util.Map;
import m5.C2402a;
import m5.l;
import m5.p;
import m5.q;
import m5.r;
import m5.t;
import n.C2477s;
import o5.C2564a;
import o5.C2565b;

public abstract class s {
    public static Map a(Object obj) {
        if (!(obj instanceof C2564a) || (obj instanceof C2565b)) {
            try {
                return (Map) obj;
            } catch (ClassCastException e4) {
                h.h(e4, s.class.getName());
                throw e4;
            }
        } else {
            f("kotlin.collections.MutableMap", obj);
            throw null;
        }
    }

    public static void b(int i6, Object obj) {
        if (obj != null && !d(i6, obj)) {
            f("kotlin.jvm.functions.Function" + i6, obj);
            throw null;
        }
    }

    public static String c(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (!str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return null;
                }
                return "kotlin.Double.Companion";
            case -2056817302:
                if (!str.equals("java.lang.Integer")) {
                    return null;
                }
                return "kotlin.Int";
            case -2034166429:
                if (!str.equals("java.lang.Cloneable")) {
                    return null;
                }
                return "kotlin.Cloneable";
            case -1979556166:
                if (!str.equals("java.lang.annotation.Annotation")) {
                    return null;
                }
                return "kotlin.Annotation";
            case -1571515090:
                if (!str.equals("java.lang.Comparable")) {
                    return null;
                }
                return "kotlin.Comparable";
            case -1383349348:
                if (!str.equals("java.util.Map")) {
                    return null;
                }
                return "kotlin.collections.Map";
            case -1383343454:
                if (!str.equals("java.util.Set")) {
                    return null;
                }
                return "kotlin.collections.Set";
            case -1325958191:
                if (!str.equals("double")) {
                    return null;
                }
                return "kotlin.Double";
            case -1182275604:
                if (!str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return null;
                }
                return "kotlin.Byte.Companion";
            case -1062240117:
                if (!str.equals("java.lang.CharSequence")) {
                    return null;
                }
                return "kotlin.CharSequence";
            case -688322466:
                if (!str.equals("java.util.Collection")) {
                    return null;
                }
                return "kotlin.collections.Collection";
            case -527879800:
                if (!str.equals("java.lang.Float")) {
                    return null;
                }
                return "kotlin.Float";
            case -515992664:
                if (!str.equals("java.lang.Short")) {
                    return null;
                }
                return "kotlin.Short";
            case -246476834:
                if (!str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return null;
                }
                return "kotlin.Char.Companion";
            case -207262728:
                if (!str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return null;
                }
                return "kotlin.Long.Companion";
            case -165139126:
                if (!str.equals("java.util.Map$Entry")) {
                    return null;
                }
                return "kotlin.collections.Map.Entry";
            case 104431:
                if (!str.equals("int")) {
                    return null;
                }
                return "kotlin.Int";
            case 3039496:
                if (!str.equals("byte")) {
                    return null;
                }
                return "kotlin.Byte";
            case 3052374:
                if (!str.equals("char")) {
                    return null;
                }
                return "kotlin.Char";
            case 3327612:
                if (!str.equals("long")) {
                    return null;
                }
                return "kotlin.Long";
            case 64711720:
                if (!str.equals("boolean")) {
                    return null;
                }
                return "kotlin.Boolean";
            case 65821278:
                if (!str.equals("java.util.List")) {
                    return null;
                }
                return "kotlin.collections.List";
            case 77230534:
                if (!str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return null;
                }
                return "kotlin.Short.Companion";
            case 97526364:
                if (!str.equals("float")) {
                    return null;
                }
                return "kotlin.Float";
            case 109413500:
                if (!str.equals("short")) {
                    return null;
                }
                return "kotlin.Short";
            case 155276373:
                if (!str.equals("java.lang.Character")) {
                    return null;
                }
                return "kotlin.Char";
            case 226173651:
                if (!str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return null;
                }
                return "kotlin.Enum.Companion";
            case 344809556:
                if (!str.equals("java.lang.Boolean")) {
                    return null;
                }
                return "kotlin.Boolean";
            case 398507100:
                if (!str.equals("java.lang.Byte")) {
                    return null;
                }
                return "kotlin.Byte";
            case 398585941:
                if (!str.equals("java.lang.Enum")) {
                    return null;
                }
                return "kotlin.Enum";
            case 398795216:
                if (!str.equals("java.lang.Long")) {
                    return null;
                }
                return "kotlin.Long";
            case 482629606:
                if (!str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return null;
                }
                return "kotlin.Float.Companion";
            case 499831342:
                if (!str.equals("java.util.Iterator")) {
                    return null;
                }
                return "kotlin.collections.Iterator";
            case 577341676:
                if (!str.equals("java.util.ListIterator")) {
                    return null;
                }
                return "kotlin.collections.ListIterator";
            case 599019395:
                if (!str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return null;
                }
                return "kotlin.String.Companion";
            case 761287205:
                if (!str.equals("java.lang.Double")) {
                    return null;
                }
                return "kotlin.Double";
            case 1052881309:
                if (!str.equals("java.lang.Number")) {
                    return null;
                }
                return "kotlin.Number";
            case 1063877011:
                if (!str.equals("java.lang.Object")) {
                    return null;
                }
                return "kotlin.Any";
            case 1195259493:
                if (!str.equals("java.lang.String")) {
                    return null;
                }
                return "kotlin.String";
            case 1275614662:
                if (!str.equals("java.lang.Iterable")) {
                    return null;
                }
                return "kotlin.collections.Iterable";
            case 1383693018:
                if (!str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return null;
                }
                return "kotlin.Boolean.Companion";
            case 1630335596:
                if (!str.equals("java.lang.Throwable")) {
                    return null;
                }
                return "kotlin.Throwable";
            case 1877171123:
                if (!str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return null;
                }
                return "kotlin.Int.Companion";
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (!str.equals("kotlin.jvm.functions.Function10")) {
                            return null;
                        }
                        return "kotlin.Function10";
                    case -1811142715:
                        if (!str.equals("kotlin.jvm.functions.Function11")) {
                            return null;
                        }
                        return "kotlin.Function11";
                    case -1811142714:
                        if (!str.equals("kotlin.jvm.functions.Function12")) {
                            return null;
                        }
                        return "kotlin.Function12";
                    case -1811142713:
                        if (!str.equals("kotlin.jvm.functions.Function13")) {
                            return null;
                        }
                        return "kotlin.Function13";
                    case -1811142712:
                        if (!str.equals("kotlin.jvm.functions.Function14")) {
                            return null;
                        }
                        return "kotlin.Function14";
                    case -1811142711:
                        if (!str.equals("kotlin.jvm.functions.Function15")) {
                            return null;
                        }
                        return "kotlin.Function15";
                    case -1811142710:
                        if (!str.equals("kotlin.jvm.functions.Function16")) {
                            return null;
                        }
                        return "kotlin.Function16";
                    case -1811142709:
                        if (!str.equals("kotlin.jvm.functions.Function17")) {
                            return null;
                        }
                        return "kotlin.Function17";
                    case -1811142708:
                        if (!str.equals("kotlin.jvm.functions.Function18")) {
                            return null;
                        }
                        return "kotlin.Function18";
                    case -1811142707:
                        if (!str.equals("kotlin.jvm.functions.Function19")) {
                            return null;
                        }
                        return "kotlin.Function19";
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (!str.equals("kotlin.jvm.functions.Function20")) {
                                    return null;
                                }
                                return "kotlin.Function20";
                            case -1811142684:
                                if (!str.equals("kotlin.jvm.functions.Function21")) {
                                    return null;
                                }
                                return "kotlin.Function21";
                            case -1811142683:
                                if (!str.equals("kotlin.jvm.functions.Function22")) {
                                    return null;
                                }
                                return "kotlin.Function22";
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (!str.equals("kotlin.jvm.functions.Function0")) {
                                            return null;
                                        }
                                        return "kotlin.Function0";
                                    case 80123372:
                                        if (!str.equals("kotlin.jvm.functions.Function1")) {
                                            return null;
                                        }
                                        return "kotlin.Function1";
                                    case 80123373:
                                        if (!str.equals("kotlin.jvm.functions.Function2")) {
                                            return null;
                                        }
                                        return "kotlin.Function2";
                                    case 80123374:
                                        if (!str.equals("kotlin.jvm.functions.Function3")) {
                                            return null;
                                        }
                                        return "kotlin.Function3";
                                    case 80123375:
                                        if (!str.equals("kotlin.jvm.functions.Function4")) {
                                            return null;
                                        }
                                        return "kotlin.Function4";
                                    case 80123376:
                                        if (!str.equals("kotlin.jvm.functions.Function5")) {
                                            return null;
                                        }
                                        return "kotlin.Function5";
                                    case 80123377:
                                        if (!str.equals("kotlin.jvm.functions.Function6")) {
                                            return null;
                                        }
                                        return "kotlin.Function6";
                                    case 80123378:
                                        if (!str.equals("kotlin.jvm.functions.Function7")) {
                                            return null;
                                        }
                                        return "kotlin.Function7";
                                    case 80123379:
                                        if (!str.equals("kotlin.jvm.functions.Function8")) {
                                            return null;
                                        }
                                        return "kotlin.Function8";
                                    case 80123380:
                                        if (!str.equals("kotlin.jvm.functions.Function9")) {
                                            return null;
                                        }
                                        return "kotlin.Function9";
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static boolean d(int i6, Object obj) {
        int i7;
        if (obj instanceof a) {
            if (obj instanceof f) {
                i7 = ((f) obj).getArity();
            } else if (obj instanceof C2402a) {
                i7 = 0;
            } else if (obj instanceof l) {
                i7 = 1;
            } else if (obj instanceof p) {
                i7 = 2;
            } else if (obj instanceof q) {
                i7 = 3;
            } else if (obj instanceof r) {
                i7 = 4;
            } else if (obj instanceof t) {
                i7 = 6;
            } else {
                i7 = -1;
            }
            if (i7 == i6) {
                return true;
            }
        }
        return false;
    }

    public static String e(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (!str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return null;
                }
                return "Companion";
            case -2056817302:
                if (!str.equals("java.lang.Integer")) {
                    return null;
                }
                return "Int";
            case -2034166429:
                if (!str.equals("java.lang.Cloneable")) {
                    return null;
                }
                return "Cloneable";
            case -1979556166:
                if (!str.equals("java.lang.annotation.Annotation")) {
                    return null;
                }
                return "Annotation";
            case -1571515090:
                if (!str.equals("java.lang.Comparable")) {
                    return null;
                }
                return "Comparable";
            case -1383349348:
                if (!str.equals("java.util.Map")) {
                    return null;
                }
                return "Map";
            case -1383343454:
                if (!str.equals("java.util.Set")) {
                    return null;
                }
                return "Set";
            case -1325958191:
                if (!str.equals("double")) {
                    return null;
                }
                return "Double";
            case -1182275604:
                if (!str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return null;
                }
                return "Companion";
            case -1062240117:
                if (!str.equals("java.lang.CharSequence")) {
                    return null;
                }
                return "CharSequence";
            case -688322466:
                if (!str.equals("java.util.Collection")) {
                    return null;
                }
                return "Collection";
            case -527879800:
                if (!str.equals("java.lang.Float")) {
                    return null;
                }
                return "Float";
            case -515992664:
                if (!str.equals("java.lang.Short")) {
                    return null;
                }
                return "Short";
            case -246476834:
                if (!str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return null;
                }
                return "Companion";
            case -207262728:
                if (!str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return null;
                }
                return "Companion";
            case -165139126:
                if (!str.equals("java.util.Map$Entry")) {
                    return null;
                }
                return "Entry";
            case 104431:
                if (!str.equals("int")) {
                    return null;
                }
                return "Int";
            case 3039496:
                if (!str.equals("byte")) {
                    return null;
                }
                return "Byte";
            case 3052374:
                if (!str.equals("char")) {
                    return null;
                }
                return "Char";
            case 3327612:
                if (!str.equals("long")) {
                    return null;
                }
                return "Long";
            case 64711720:
                if (!str.equals("boolean")) {
                    return null;
                }
                return "Boolean";
            case 65821278:
                if (!str.equals("java.util.List")) {
                    return null;
                }
                return "List";
            case 77230534:
                if (!str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return null;
                }
                return "Companion";
            case 97526364:
                if (!str.equals("float")) {
                    return null;
                }
                return "Float";
            case 109413500:
                if (!str.equals("short")) {
                    return null;
                }
                return "Short";
            case 155276373:
                if (!str.equals("java.lang.Character")) {
                    return null;
                }
                return "Char";
            case 226173651:
                if (!str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return null;
                }
                return "Companion";
            case 344809556:
                if (!str.equals("java.lang.Boolean")) {
                    return null;
                }
                return "Boolean";
            case 398507100:
                if (!str.equals("java.lang.Byte")) {
                    return null;
                }
                return "Byte";
            case 398585941:
                if (!str.equals("java.lang.Enum")) {
                    return null;
                }
                return "Enum";
            case 398795216:
                if (!str.equals("java.lang.Long")) {
                    return null;
                }
                return "Long";
            case 482629606:
                if (!str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return null;
                }
                return "Companion";
            case 499831342:
                if (!str.equals("java.util.Iterator")) {
                    return null;
                }
                return "Iterator";
            case 577341676:
                if (!str.equals("java.util.ListIterator")) {
                    return null;
                }
                return "ListIterator";
            case 599019395:
                if (!str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return null;
                }
                return "Companion";
            case 761287205:
                if (!str.equals("java.lang.Double")) {
                    return null;
                }
                return "Double";
            case 1052881309:
                if (!str.equals("java.lang.Number")) {
                    return null;
                }
                return "Number";
            case 1063877011:
                if (!str.equals("java.lang.Object")) {
                    return null;
                }
                return "Any";
            case 1195259493:
                if (!str.equals("java.lang.String")) {
                    return null;
                }
                return "String";
            case 1275614662:
                if (!str.equals("java.lang.Iterable")) {
                    return null;
                }
                return "Iterable";
            case 1383693018:
                if (!str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return null;
                }
                return "Companion";
            case 1630335596:
                if (!str.equals("java.lang.Throwable")) {
                    return null;
                }
                return "Throwable";
            case 1877171123:
                if (!str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return null;
                }
                return "Companion";
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (!str.equals("kotlin.jvm.functions.Function10")) {
                            return null;
                        }
                        return "Function10";
                    case -1811142715:
                        if (!str.equals("kotlin.jvm.functions.Function11")) {
                            return null;
                        }
                        return "Function11";
                    case -1811142714:
                        if (!str.equals("kotlin.jvm.functions.Function12")) {
                            return null;
                        }
                        return "Function12";
                    case -1811142713:
                        if (!str.equals("kotlin.jvm.functions.Function13")) {
                            return null;
                        }
                        return "Function13";
                    case -1811142712:
                        if (!str.equals("kotlin.jvm.functions.Function14")) {
                            return null;
                        }
                        return "Function14";
                    case -1811142711:
                        if (!str.equals("kotlin.jvm.functions.Function15")) {
                            return null;
                        }
                        return "Function15";
                    case -1811142710:
                        if (!str.equals("kotlin.jvm.functions.Function16")) {
                            return null;
                        }
                        return "Function16";
                    case -1811142709:
                        if (!str.equals("kotlin.jvm.functions.Function17")) {
                            return null;
                        }
                        return "Function17";
                    case -1811142708:
                        if (!str.equals("kotlin.jvm.functions.Function18")) {
                            return null;
                        }
                        return "Function18";
                    case -1811142707:
                        if (!str.equals("kotlin.jvm.functions.Function19")) {
                            return null;
                        }
                        return "Function19";
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (!str.equals("kotlin.jvm.functions.Function20")) {
                                    return null;
                                }
                                return "Function20";
                            case -1811142684:
                                if (!str.equals("kotlin.jvm.functions.Function21")) {
                                    return null;
                                }
                                return "Function21";
                            case -1811142683:
                                if (!str.equals("kotlin.jvm.functions.Function22")) {
                                    return null;
                                }
                                return "Function22";
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (!str.equals("kotlin.jvm.functions.Function0")) {
                                            return null;
                                        }
                                        return "Function0";
                                    case 80123372:
                                        if (!str.equals("kotlin.jvm.functions.Function1")) {
                                            return null;
                                        }
                                        return "Function1";
                                    case 80123373:
                                        if (!str.equals("kotlin.jvm.functions.Function2")) {
                                            return null;
                                        }
                                        return "Function2";
                                    case 80123374:
                                        if (!str.equals("kotlin.jvm.functions.Function3")) {
                                            return null;
                                        }
                                        return "Function3";
                                    case 80123375:
                                        if (!str.equals("kotlin.jvm.functions.Function4")) {
                                            return null;
                                        }
                                        return "Function4";
                                    case 80123376:
                                        if (!str.equals("kotlin.jvm.functions.Function5")) {
                                            return null;
                                        }
                                        return "Function5";
                                    case 80123377:
                                        if (!str.equals("kotlin.jvm.functions.Function6")) {
                                            return null;
                                        }
                                        return "Function6";
                                    case 80123378:
                                        if (!str.equals("kotlin.jvm.functions.Function7")) {
                                            return null;
                                        }
                                        return "Function7";
                                    case 80123379:
                                        if (!str.equals("kotlin.jvm.functions.Function8")) {
                                            return null;
                                        }
                                        return "Function8";
                                    case 80123380:
                                        if (!str.equals("kotlin.jvm.functions.Function9")) {
                                            return null;
                                        }
                                        return "Function9";
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static void f(String str, Object obj) {
        String str2;
        if (obj == null) {
            str2 = "null";
        } else {
            str2 = obj.getClass().getName();
        }
        ClassCastException classCastException = new ClassCastException(C2477s.e(str2, " cannot be cast to ", str));
        h.h(classCastException, s.class.getName());
        throw classCastException;
    }
}
