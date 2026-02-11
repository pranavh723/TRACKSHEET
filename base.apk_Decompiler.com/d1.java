package M1;

import K1.b;
import java.util.HashMap;
import java.util.Map;

public final class d1 implements b {

    /* renamed from: r  reason: collision with root package name */
    public static final d1 f2959r = new Object();

    /* JADX WARNING: type inference failed for: r3v1, types: [java.lang.Object, java.util.Comparator] */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00ef, code lost:
        if (r2.contains(r1) == false) goto L_0x00f3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x010a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static M1.b1 a(android.content.Context r30, M1.B0 r31) {
        /*
            r0 = r31
            java.lang.String r13 = r0.f2858a
            java.util.Set r1 = r0.f2860c
            boolean r2 = r1.isEmpty()
            r3 = 0
            if (r2 != 0) goto L_0x0018
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r1)
            java.util.List r1 = java.util.Collections.unmodifiableList(r2)
            r6 = r1
            goto L_0x0019
        L_0x0018:
            r6 = r3
        L_0x0019:
            M1.I0 r1 = M1.I0.e()
            F1.v r1 = r1.f2900h
            M1.q r2 = M1.C0159q.f3029f
            Q1.e r2 = r2.f3030a
            java.lang.String r2 = Q1.e.p(r30)
            java.util.Set r4 = r0.f2865h
            boolean r4 = r4.contains(r2)
            r5 = 0
            if (r4 != 0) goto L_0x0043
            r1.getClass()
            java.util.ArrayList r4 = new java.util.ArrayList
            java.util.ArrayList r1 = r1.f1957d
            r4.<init>(r1)
            boolean r1 = r4.contains(r2)
            if (r1 == 0) goto L_0x0041
            goto L_0x0043
        L_0x0041:
            r7 = r5
            goto L_0x0045
        L_0x0043:
            r1 = 1
            r7 = r1
        L_0x0045:
            java.lang.Class<com.google.ads.mediation.admob.AdMobAdapter> r1 = com.google.ads.mediation.admob.AdMobAdapter.class
            java.lang.String r1 = r1.getName()
            android.os.Bundle r2 = r0.f2861d
            android.os.Bundle r4 = r2.getBundle(r1)
            android.content.Context r1 = r30.getApplicationContext()
            if (r1 == 0) goto L_0x00f6
            java.lang.String r1 = r1.getPackageName()
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            java.lang.StackTraceElement[] r2 = r2.getStackTrace()
        L_0x0063:
            int r8 = r5 + 1
            int r9 = r2.length
            if (r8 >= r9) goto L_0x00b3
            r5 = r2[r5]
            java.lang.String r9 = r5.getClassName()
            java.lang.String r5 = r5.getMethodName()
            java.lang.String r10 = "loadAd"
            boolean r5 = r10.equalsIgnoreCase(r5)
            if (r5 == 0) goto L_0x00b1
            java.lang.String r5 = Q1.e.f5022c
            boolean r5 = r5.equalsIgnoreCase(r9)
            if (r5 != 0) goto L_0x00aa
            java.lang.String r5 = Q1.e.f5023d
            boolean r5 = r5.equalsIgnoreCase(r9)
            if (r5 != 0) goto L_0x00aa
            java.lang.String r5 = Q1.e.f5024e
            boolean r5 = r5.equalsIgnoreCase(r9)
            if (r5 != 0) goto L_0x00aa
            java.lang.String r5 = Q1.e.f5025f
            boolean r5 = r5.equalsIgnoreCase(r9)
            if (r5 != 0) goto L_0x00aa
            java.lang.String r5 = Q1.e.f5026g
            boolean r5 = r5.equalsIgnoreCase(r9)
            if (r5 != 0) goto L_0x00aa
            java.lang.String r5 = Q1.e.f5027h
            boolean r5 = r5.equalsIgnoreCase(r9)
            if (r5 == 0) goto L_0x00b1
        L_0x00aa:
            r2 = r2[r8]
            java.lang.String r2 = r2.getClassName()
            goto L_0x00b4
        L_0x00b1:
            r5 = r8
            goto L_0x0063
        L_0x00b3:
            r2 = r3
        L_0x00b4:
            if (r1 == 0) goto L_0x00f2
            java.util.StringTokenizer r5 = new java.util.StringTokenizer
            java.lang.String r8 = "."
            r5.<init>(r1, r8)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            boolean r10 = r5.hasMoreElements()
            if (r10 == 0) goto L_0x00e9
            java.lang.String r1 = r5.nextToken()
            r9.append(r1)
            r1 = 2
        L_0x00d0:
            if (r1 <= 0) goto L_0x00e5
            boolean r10 = r5.hasMoreElements()
            if (r10 == 0) goto L_0x00e5
            r9.append(r8)
            java.lang.String r10 = r5.nextToken()
            r9.append(r10)
            int r1 = r1 + -1
            goto L_0x00d0
        L_0x00e5:
            java.lang.String r1 = r9.toString()
        L_0x00e9:
            if (r2 == 0) goto L_0x00f2
            boolean r1 = r2.contains(r1)
            if (r1 != 0) goto L_0x00f2
            goto L_0x00f3
        L_0x00f2:
            r2 = r3
        L_0x00f3:
            r18 = r2
            goto L_0x00f8
        L_0x00f6:
            r18 = r3
        L_0x00f8:
            M1.I0 r1 = M1.I0.e()
            F1.v r1 = r1.f2900h
            int r2 = r1.f1954a
            int r5 = r0.f2864g
            int r8 = java.lang.Math.max(r5, r2)
            java.lang.String r2 = r1.f1956c
            if (r2 != 0) goto L_0x010c
            java.lang.String r2 = ""
        L_0x010c:
            java.lang.String[] r2 = new java.lang.String[]{r3, r2}
            java.util.List r2 = java.util.Arrays.asList(r2)
            M1.c1 r3 = new M1.c1
            r3.<init>()
            java.lang.Object r2 = java.util.Collections.max(r2, r3)
            r22 = r2
            java.lang.String r22 = (java.lang.String) r22
            java.util.ArrayList r2 = new java.util.ArrayList
            java.util.ArrayList r3 = r0.f2859b
            r2.<init>(r3)
            M1.b1 r3 = new M1.b1
            java.util.ArrayList r5 = new java.util.ArrayList
            java.util.Set r9 = r0.j
            r5.<init>(r9)
            java.util.List r16 = java.util.Collections.unmodifiableList(r5)
            int r5 = r1.f1958e
            int r26 = v.C2717e.d(r5)
            long r9 = r0.f2869m
            int r5 = r0.f2868l
            r25 = 0
            r11 = 8
            r23 = r2
            r12 = r3
            r24 = r5
            r5 = -1
            r27 = r9
            r9 = 0
            java.lang.String r10 = r0.f2862e
            r14 = r11
            r11 = 0
            r15 = r12
            r12 = 0
            r17 = r14
            android.os.Bundle r14 = r0.f2861d
            r19 = r15
            android.os.Bundle r15 = r0.f2866i
            java.lang.String r2 = r0.f2863f
            boolean r0 = r0.f2867k
            r21 = r17
            r17 = r2
            r2 = -1
            r20 = 0
            int r1 = r1.f1955b
            r29 = r19
            r19 = r0
            r0 = r29
            r29 = r21
            r21 = r1
            r1 = r29
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r15 = r0
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: M1.d1.a(android.content.Context, M1.B0):M1.b1");
    }

    public Map b() {
        HashMap hashMap = new HashMap();
        hashMap.put("com.google.android.gms.ads.MobileAds", new Object());
        return hashMap;
    }
}
