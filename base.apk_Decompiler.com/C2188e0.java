package com.google.protobuf;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.protobuf.e0  reason: case insensitive filesystem */
public abstract class C2188e0 {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f19028a;

    static {
        char[] cArr = new char[80];
        f19028a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(int i6, StringBuilder sb) {
        while (i6 > 0) {
            int i7 = 80;
            if (i6 <= 80) {
                i7 = i6;
            }
            sb.append(f19028a, 0, i7);
            i6 -= i7;
        }
    }

    public static void b(StringBuilder sb, int i6, String str, Object obj) {
        if (obj instanceof List) {
            for (Object b6 : (List) obj) {
                b(sb, i6, str, b6);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry b7 : ((Map) obj).entrySet()) {
                b(sb, i6, str, b7);
            }
        } else {
            sb.append(10);
            a(i6, sb);
            if (!str.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Character.toLowerCase(str.charAt(0)));
                for (int i7 = 1; i7 < str.length(); i7++) {
                    char charAt = str.charAt(i7);
                    if (Character.isUpperCase(charAt)) {
                        sb2.append("_");
                    }
                    sb2.append(Character.toLowerCase(charAt));
                }
                str = sb2.toString();
            }
            sb.append(str);
            if (obj instanceof String) {
                sb.append(": \"");
                C2199k kVar = C2201l.f19059s;
                sb.append(w0.q(new C2199k(((String) obj).getBytes(L.f18976a))));
                sb.append('\"');
            } else if (obj instanceof C2201l) {
                sb.append(": \"");
                sb.append(w0.q((C2201l) obj));
                sb.append('\"');
            } else if (obj instanceof D) {
                sb.append(" {");
                c((D) obj, sb, i6 + 2);
                sb.append("\n");
                a(i6, sb);
                sb.append("}");
            } else if (obj instanceof Map.Entry) {
                sb.append(" {");
                Map.Entry entry = (Map.Entry) obj;
                int i8 = i6 + 2;
                b(sb, i8, Constants.KEY, entry.getKey());
                b(sb, i8, "value", entry.getValue());
                sb.append("\n");
                a(i6, sb);
                sb.append("}");
            } else {
                sb.append(": ");
                sb.append(obj);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:66:0x019a, code lost:
        if (((java.lang.Integer) r7).intValue() == 0) goto L_0x019c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x01af, code lost:
        if (java.lang.Float.floatToRawIntBits(((java.lang.Float) r7).floatValue()) == 0) goto L_0x019c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01c5, code lost:
        if (java.lang.Double.doubleToRawLongBits(((java.lang.Double) r7).doubleValue()) == 0) goto L_0x019c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0136  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(com.google.protobuf.D r21, java.lang.StringBuilder r22, int r23) {
        /*
            r0 = r21
            r1 = r22
            r2 = r23
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.util.TreeMap r5 = new java.util.TreeMap
            r5.<init>()
            java.lang.Class r6 = r0.getClass()
            java.lang.reflect.Method[] r6 = r6.getDeclaredMethods()
            int r7 = r6.length
            r8 = 0
            r9 = r8
        L_0x0020:
            java.lang.String r10 = "get"
            java.lang.String r11 = "has"
            java.lang.String r12 = "set"
            r13 = 3
            if (r9 >= r7) goto L_0x008c
            r14 = r6[r9]
            int r15 = r14.getModifiers()
            boolean r15 = java.lang.reflect.Modifier.isStatic(r15)
            if (r15 == 0) goto L_0x0036
            goto L_0x0089
        L_0x0036:
            java.lang.String r15 = r14.getName()
            int r15 = r15.length()
            if (r15 >= r13) goto L_0x0041
            goto L_0x0089
        L_0x0041:
            java.lang.String r13 = r14.getName()
            boolean r12 = r13.startsWith(r12)
            if (r12 == 0) goto L_0x0053
            java.lang.String r10 = r14.getName()
            r3.add(r10)
            goto L_0x0089
        L_0x0053:
            int r12 = r14.getModifiers()
            boolean r12 = java.lang.reflect.Modifier.isPublic(r12)
            if (r12 != 0) goto L_0x005e
            goto L_0x0089
        L_0x005e:
            java.lang.Class[] r12 = r14.getParameterTypes()
            int r12 = r12.length
            if (r12 == 0) goto L_0x0066
            goto L_0x0089
        L_0x0066:
            java.lang.String r12 = r14.getName()
            boolean r11 = r12.startsWith(r11)
            if (r11 == 0) goto L_0x0078
            java.lang.String r10 = r14.getName()
            r4.put(r10, r14)
            goto L_0x0089
        L_0x0078:
            java.lang.String r11 = r14.getName()
            boolean r10 = r11.startsWith(r10)
            if (r10 == 0) goto L_0x0089
            java.lang.String r10 = r14.getName()
            r5.put(r10, r14)
        L_0x0089:
            int r9 = r9 + 1
            goto L_0x0020
        L_0x008c:
            java.util.Set r6 = r5.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0094:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0217
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r9 = r7.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r9 = r9.substring(r13)
            java.lang.String r14 = "List"
            boolean r15 = r9.endsWith(r14)
            if (r15 == 0) goto L_0x00ec
            java.lang.String r15 = "OrBuilderList"
            boolean r15 = r9.endsWith(r15)
            if (r15 != 0) goto L_0x00ec
            boolean r14 = r9.equals(r14)
            if (r14 != 0) goto L_0x00ec
            java.lang.Object r14 = r7.getValue()
            java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14
            if (r14 == 0) goto L_0x00ec
            java.lang.Class r15 = r14.getReturnType()
            r16 = r13
            java.lang.Class<java.util.List> r13 = java.util.List.class
            boolean r13 = r15.equals(r13)
            if (r13 == 0) goto L_0x00ee
            int r7 = r9.length()
            int r7 = r7 + -4
            java.lang.String r7 = r9.substring(r8, r7)
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.Object r9 = com.google.protobuf.D.j(r14, r0, r9)
            b(r1, r2, r7, r9)
        L_0x00e9:
            r13 = r16
            goto L_0x0094
        L_0x00ec:
            r16 = r13
        L_0x00ee:
            java.lang.String r13 = "Map"
            boolean r14 = r9.endsWith(r13)
            if (r14 == 0) goto L_0x0136
            boolean r13 = r9.equals(r13)
            if (r13 != 0) goto L_0x0136
            java.lang.Object r13 = r7.getValue()
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            if (r13 == 0) goto L_0x0136
            java.lang.Class r14 = r13.getReturnType()
            java.lang.Class<java.util.Map> r15 = java.util.Map.class
            boolean r14 = r14.equals(r15)
            if (r14 == 0) goto L_0x0136
            java.lang.Class<java.lang.Deprecated> r14 = java.lang.Deprecated.class
            boolean r14 = r13.isAnnotationPresent(r14)
            if (r14 != 0) goto L_0x0136
            int r14 = r13.getModifiers()
            boolean r14 = java.lang.reflect.Modifier.isPublic(r14)
            if (r14 == 0) goto L_0x0136
            int r7 = r9.length()
            int r7 = r7 + -3
            java.lang.String r7 = r9.substring(r8, r7)
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.Object r9 = com.google.protobuf.D.j(r13, r0, r9)
            b(r1, r2, r7, r9)
            goto L_0x00e9
        L_0x0136:
            java.lang.String r13 = r12.concat(r9)
            boolean r13 = r3.contains(r13)
            if (r13 != 0) goto L_0x0141
        L_0x0140:
            goto L_0x00e9
        L_0x0141:
            java.lang.String r13 = "Bytes"
            boolean r13 = r9.endsWith(r13)
            if (r13 == 0) goto L_0x0166
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>(r10)
            int r14 = r9.length()
            int r14 = r14 + -5
            java.lang.String r14 = r9.substring(r8, r14)
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            boolean r13 = r5.containsKey(r13)
            if (r13 == 0) goto L_0x0166
            goto L_0x0140
        L_0x0166:
            java.lang.Object r7 = r7.getValue()
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7
            java.lang.String r13 = r11.concat(r9)
            java.lang.Object r13 = r4.get(r13)
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            if (r7 == 0) goto L_0x00e9
            java.lang.Object[] r14 = new java.lang.Object[r8]
            java.lang.Object r7 = com.google.protobuf.D.j(r7, r0, r14)
            if (r13 != 0) goto L_0x0204
            boolean r13 = r7 instanceof java.lang.Boolean
            r14 = 1
            if (r13 == 0) goto L_0x018f
            r13 = r7
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            r13 = r13 ^ r14
            goto L_0x01ff
        L_0x018f:
            boolean r13 = r7 instanceof java.lang.Integer
            if (r13 == 0) goto L_0x01a0
            r13 = r7
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            if (r13 != 0) goto L_0x019e
        L_0x019c:
            r13 = r14
            goto L_0x01ff
        L_0x019e:
            r13 = r8
            goto L_0x01ff
        L_0x01a0:
            boolean r13 = r7 instanceof java.lang.Float
            if (r13 == 0) goto L_0x01b2
            r13 = r7
            java.lang.Float r13 = (java.lang.Float) r13
            float r13 = r13.floatValue()
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            if (r13 != 0) goto L_0x019e
            goto L_0x019c
        L_0x01b2:
            boolean r13 = r7 instanceof java.lang.Double
            if (r13 == 0) goto L_0x01c8
            r13 = r7
            java.lang.Double r13 = (java.lang.Double) r13
            double r17 = r13.doubleValue()
            long r17 = java.lang.Double.doubleToRawLongBits(r17)
            r19 = 0
            int r13 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r13 != 0) goto L_0x019e
            goto L_0x019c
        L_0x01c8:
            boolean r13 = r7 instanceof java.lang.String
            if (r13 == 0) goto L_0x01d3
            java.lang.String r13 = ""
            boolean r13 = r7.equals(r13)
            goto L_0x01ff
        L_0x01d3:
            boolean r13 = r7 instanceof com.google.protobuf.C2201l
            if (r13 == 0) goto L_0x01de
            com.google.protobuf.k r13 = com.google.protobuf.C2201l.f19059s
            boolean r13 = r7.equals(r13)
            goto L_0x01ff
        L_0x01de:
            boolean r13 = r7 instanceof com.google.protobuf.C2179a
            if (r13 == 0) goto L_0x01f1
            r13 = r7
            com.google.protobuf.a r13 = (com.google.protobuf.C2179a) r13
            com.google.protobuf.D r13 = (com.google.protobuf.D) r13
            r15 = 6
            java.lang.Object r13 = r13.h(r15)
            com.google.protobuf.D r13 = (com.google.protobuf.D) r13
            if (r7 != r13) goto L_0x019e
            goto L_0x019c
        L_0x01f1:
            boolean r13 = r7 instanceof java.lang.Enum
            if (r13 == 0) goto L_0x019e
            r13 = r7
            java.lang.Enum r13 = (java.lang.Enum) r13
            int r13 = r13.ordinal()
            if (r13 != 0) goto L_0x019e
            goto L_0x019c
        L_0x01ff:
            if (r13 != 0) goto L_0x0202
            goto L_0x0210
        L_0x0202:
            r14 = r8
            goto L_0x0210
        L_0x0204:
            java.lang.Object[] r14 = new java.lang.Object[r8]
            java.lang.Object r13 = com.google.protobuf.D.j(r13, r0, r14)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r14 = r13.booleanValue()
        L_0x0210:
            if (r14 == 0) goto L_0x00e9
            b(r1, r2, r9, r7)
            goto L_0x00e9
        L_0x0217:
            r16 = r13
            com.google.protobuf.B0 r0 = r0.unknownFields
            if (r0 == 0) goto L_0x0235
        L_0x021d:
            int r3 = r0.f18954a
            if (r8 >= r3) goto L_0x0235
            int[] r3 = r0.f18955b
            r3 = r3[r8]
            int r3 = r3 >>> 3
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.Object[] r4 = r0.f18956c
            r4 = r4[r8]
            b(r1, r2, r3, r4)
            int r8 = r8 + 1
            goto L_0x021d
        L_0x0235:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2188e0.c(com.google.protobuf.D, java.lang.StringBuilder, int):void");
    }
}
