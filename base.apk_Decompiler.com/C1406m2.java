package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* renamed from: com.google.android.gms.internal.ads.m2  reason: case insensitive filesystem */
public final class C1406m2 {

    /* renamed from: a  reason: collision with root package name */
    public final String f15161a;

    /* renamed from: b  reason: collision with root package name */
    public final String f15162b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f15163c;

    /* renamed from: d  reason: collision with root package name */
    public final long f15164d;

    /* renamed from: e  reason: collision with root package name */
    public final long f15165e;

    /* renamed from: f  reason: collision with root package name */
    public final C1582q2 f15166f;

    /* renamed from: g  reason: collision with root package name */
    public final String[] f15167g;

    /* renamed from: h  reason: collision with root package name */
    public final String f15168h;

    /* renamed from: i  reason: collision with root package name */
    public final String f15169i;
    public final C1406m2 j;

    /* renamed from: k  reason: collision with root package name */
    public final HashMap f15170k;

    /* renamed from: l  reason: collision with root package name */
    public final HashMap f15171l;

    /* renamed from: m  reason: collision with root package name */
    public ArrayList f15172m;

    public C1406m2(String str, String str2, long j5, long j6, C1582q2 q2Var, String[] strArr, String str3, String str4, C1406m2 m2Var) {
        boolean z3;
        this.f15161a = str;
        this.f15162b = str2;
        this.f15169i = str4;
        this.f15166f = q2Var;
        this.f15167g = strArr;
        if (str2 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f15163c = z3;
        this.f15164d = j5;
        this.f15165e = j6;
        str3.getClass();
        this.f15168h = str3;
        this.j = m2Var;
        this.f15170k = new HashMap();
        this.f15171l = new HashMap();
    }

    public static C1406m2 b(String str, long j5, long j6, C1582q2 q2Var, String[] strArr, String str2, String str3, C1406m2 m2Var) {
        return new C1406m2(str, (String) null, j5, j6, q2Var, strArr, str2, str3, m2Var);
    }

    public static C1406m2 c(String str) {
        return new C1406m2((String) null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, (C1582q2) null, (String[]) null, "", (String) null, (C1406m2) null);
    }

    public static SpannableStringBuilder f(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            C0824Sf sf = new C0824Sf();
            sf.f11839a = new SpannableStringBuilder();
            treeMap.put(str, sf);
        }
        CharSequence charSequence = ((C0824Sf) treeMap.get(str)).f11839a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final int a() {
        ArrayList arrayList = this.f15172m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final C1406m2 d(int i6) {
        ArrayList arrayList = this.f15172m;
        if (arrayList != null) {
            return (C1406m2) arrayList.get(i6);
        }
        throw new IndexOutOfBoundsException();
    }

    public final boolean e(long j5) {
        long j6 = this.f15164d;
        int i6 = (j6 > -9223372036854775807L ? 1 : (j6 == -9223372036854775807L ? 0 : -1));
        long j7 = this.f15165e;
        if (i6 == 0) {
            if (j7 == -9223372036854775807L) {
                return true;
            }
            j6 = -9223372036854775807L;
        }
        int i7 = (j6 > j5 ? 1 : (j6 == j5 ? 0 : -1));
        if (i7 <= 0 && j7 == -9223372036854775807L) {
            return true;
        }
        if (j6 != -9223372036854775807L || j5 >= j7) {
            return i7 <= 0 && j5 < j7;
        }
        return true;
    }

    public final void g(TreeSet treeSet, boolean z3) {
        String str = this.f15161a;
        boolean equals = "p".equals(str);
        boolean equals2 = "div".equals(str);
        if (z3 || equals || (equals2 && this.f15169i != null)) {
            long j5 = this.f15164d;
            if (j5 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j5));
            }
            long j6 = this.f15165e;
            if (j6 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j6));
            }
        }
        if (this.f15172m != null) {
            for (int i6 = 0; i6 < this.f15172m.size(); i6++) {
                C1406m2 m2Var = (C1406m2) this.f15172m.get(i6);
                boolean z6 = true;
                if (!z3 && !equals) {
                    z6 = false;
                }
                m2Var.g(treeSet, z6);
            }
        }
    }

    public final void h(long j5, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f15168h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (!e(j5) || !"div".equals(this.f15161a) || (str2 = this.f15169i) == null) {
            for (int i6 = 0; i6 < a(); i6++) {
                d(i6).h(j5, str, arrayList);
            }
            return;
        }
        arrayList.add(new Pair(str, str2));
    }

    /* JADX WARNING: Removed duplicated region for block: B:137:0x020f  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x021d  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0291  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x02ab  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(long r21, java.util.Map r23, java.util.HashMap r24, java.lang.String r25, java.util.TreeMap r26) {
        /*
            r20 = this;
            r0 = r20
            r4 = r23
            r1 = -1
            r8 = 1
            boolean r2 = r20.e(r21)
            if (r2 != 0) goto L_0x000e
            goto L_0x02f5
        L_0x000e:
            java.lang.String r2 = ""
            java.lang.String r3 = r0.f15168h
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x001a
            r6 = r3
            goto L_0x001c
        L_0x001a:
            r6 = r25
        L_0x001c:
            java.util.HashMap r2 = r0.f15171l
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0026:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x02d8
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r7 = r3.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.util.HashMap r9 = r0.f15170k
            boolean r10 = r9.containsKey(r7)
            if (r10 == 0) goto L_0x004b
            java.lang.Object r9 = r9.get(r7)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            goto L_0x004c
        L_0x004b:
            r9 = 0
        L_0x004c:
            java.lang.Object r3 = r3.getValue()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            if (r9 == r3) goto L_0x02d3
            r10 = r26
            java.lang.Object r7 = r10.get(r7)
            com.google.android.gms.internal.ads.Sf r7 = (com.google.android.gms.internal.ads.C0824Sf) r7
            r7.getClass()
            r11 = r24
            java.lang.Object r12 = r11.get(r6)
            com.google.android.gms.internal.ads.p2 r12 = (com.google.android.gms.internal.ads.C1538p2) r12
            r12.getClass()
            com.google.android.gms.internal.ads.q2 r13 = r0.f15166f
            java.lang.String[] r14 = r0.f15167g
            com.google.android.gms.internal.ads.q2 r13 = com.google.android.gms.internal.ads.C1766uB.c(r13, r14, r4)
            java.lang.CharSequence r14 = r7.f11839a
            android.text.SpannableStringBuilder r14 = (android.text.SpannableStringBuilder) r14
            if (r14 != 0) goto L_0x0083
            android.text.SpannableStringBuilder r14 = new android.text.SpannableStringBuilder
            r14.<init>()
            r7.f11839a = r14
        L_0x0083:
            if (r13 == 0) goto L_0x02cf
            int r15 = r13.f16033h
            if (r15 != r1) goto L_0x0090
            int r5 = r13.f16034i
            if (r5 == r1) goto L_0x008e
            goto L_0x0090
        L_0x008e:
            r5 = r1
            goto L_0x009d
        L_0x0090:
            if (r15 != r8) goto L_0x0094
            r5 = r8
            goto L_0x0095
        L_0x0094:
            r5 = 0
        L_0x0095:
            int r15 = r13.f16034i
            if (r15 != r8) goto L_0x009b
            r15 = 2
            goto L_0x009c
        L_0x009b:
            r15 = 0
        L_0x009c:
            r5 = r5 | r15
        L_0x009d:
            if (r5 == r1) goto L_0x00c7
            android.text.style.StyleSpan r5 = new android.text.style.StyleSpan
            int r15 = r13.f16033h
            if (r15 != r1) goto L_0x00ae
            int r8 = r13.f16034i
            if (r8 == r1) goto L_0x00ab
            r8 = 1
            goto L_0x00ae
        L_0x00ab:
            r15 = r1
            r8 = 1
            goto L_0x00be
        L_0x00ae:
            if (r15 != r8) goto L_0x00b3
            r17 = r8
            goto L_0x00b5
        L_0x00b3:
            r17 = 0
        L_0x00b5:
            int r15 = r13.f16034i
            if (r15 != r8) goto L_0x00bb
            r15 = 2
            goto L_0x00bc
        L_0x00bb:
            r15 = 0
        L_0x00bc:
            r15 = r17 | r15
        L_0x00be:
            r5.<init>(r15)
            r15 = 33
            r14.setSpan(r5, r9, r3, r15)
            goto L_0x00c9
        L_0x00c7:
            r15 = 33
        L_0x00c9:
            int r5 = r13.f16031f
            if (r5 != r8) goto L_0x00d5
            android.text.style.StrikethroughSpan r5 = new android.text.style.StrikethroughSpan
            r5.<init>()
            r14.setSpan(r5, r9, r3, r15)
        L_0x00d5:
            int r5 = r13.f16032g
            if (r5 != r8) goto L_0x00e1
            android.text.style.UnderlineSpan r5 = new android.text.style.UnderlineSpan
            r5.<init>()
            r14.setSpan(r5, r9, r3, r15)
        L_0x00e1:
            boolean r5 = r13.f16028c
            if (r5 == 0) goto L_0x00fc
            android.text.style.ForegroundColorSpan r5 = new android.text.style.ForegroundColorSpan
            boolean r8 = r13.f16028c
            if (r8 == 0) goto L_0x00f4
            int r8 = r13.f16027b
            r5.<init>(r8)
            com.google.android.gms.internal.ads.J7.C(r14, r5, r9, r3)
            goto L_0x00fc
        L_0x00f4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Font color has not been defined."
            r1.<init>(r2)
            throw r1
        L_0x00fc:
            boolean r5 = r13.f16030e
            if (r5 == 0) goto L_0x0117
            android.text.style.BackgroundColorSpan r5 = new android.text.style.BackgroundColorSpan
            boolean r8 = r13.f16030e
            if (r8 == 0) goto L_0x010f
            int r8 = r13.f16029d
            r5.<init>(r8)
            com.google.android.gms.internal.ads.J7.C(r14, r5, r9, r3)
            goto L_0x0117
        L_0x010f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Background color has not been defined."
            r1.<init>(r2)
            throw r1
        L_0x0117:
            java.lang.String r5 = r13.f16026a
            if (r5 == 0) goto L_0x0125
            android.text.style.TypefaceSpan r5 = new android.text.style.TypefaceSpan
            java.lang.String r8 = r13.f16026a
            r5.<init>(r8)
            com.google.android.gms.internal.ads.J7.C(r14, r5, r9, r3)
        L_0x0125:
            com.google.android.gms.internal.ads.l2 r5 = r13.f16042r
            r8 = 3
            if (r5 == 0) goto L_0x0150
            int r15 = r5.f14950a
            if (r15 != r1) goto L_0x013e
            int r12 = r12.j
            r15 = 2
            if (r12 == r15) goto L_0x0136
            r15 = 1
            if (r12 != r15) goto L_0x0138
        L_0x0136:
            r12 = r8
            goto L_0x0139
        L_0x0138:
            r12 = 1
        L_0x0139:
            r15 = r12
            r12 = 1
        L_0x013b:
            r18 = r1
            goto L_0x0141
        L_0x013e:
            int r12 = r5.f14951b
            goto L_0x013b
        L_0x0141:
            r1 = -2
            int r5 = r5.f14952c
            if (r5 != r1) goto L_0x0147
            r5 = 1
        L_0x0147:
            com.google.android.gms.internal.ads.fh r1 = new com.google.android.gms.internal.ads.fh
            r1.<init>(r15, r12, r5)
            com.google.android.gms.internal.ads.J7.C(r14, r1, r9, r3)
            goto L_0x0152
        L_0x0150:
            r18 = r1
        L_0x0152:
            int r1 = r13.f16037m
            r15 = 2
            if (r1 == r15) goto L_0x016b
            if (r1 == r8) goto L_0x0160
            r5 = 4
            if (r1 == r5) goto L_0x0160
        L_0x015c:
            r15 = r18
            goto L_0x020a
        L_0x0160:
            com.google.android.gms.internal.ads.k2 r1 = new com.google.android.gms.internal.ads.k2
            r1.<init>()
            r15 = 33
            r14.setSpan(r1, r9, r3, r15)
            goto L_0x015c
        L_0x016b:
            com.google.android.gms.internal.ads.m2 r1 = r0.j
        L_0x016d:
            if (r1 == 0) goto L_0x0181
            com.google.android.gms.internal.ads.q2 r12 = r1.f15166f
            java.lang.String[] r15 = r1.f15167g
            com.google.android.gms.internal.ads.q2 r12 = com.google.android.gms.internal.ads.C1766uB.c(r12, r15, r4)
            if (r12 == 0) goto L_0x017e
            int r12 = r12.f16037m
            r15 = 1
            if (r12 == r15) goto L_0x0182
        L_0x017e:
            com.google.android.gms.internal.ads.m2 r1 = r1.j
            goto L_0x016d
        L_0x0181:
            r1 = 0
        L_0x0182:
            if (r1 == 0) goto L_0x015c
            java.util.ArrayDeque r12 = new java.util.ArrayDeque
            r12.<init>()
            r12.push(r1)
        L_0x018c:
            boolean r15 = r12.isEmpty()
            if (r15 != 0) goto L_0x01bb
            java.lang.Object r15 = r12.pop()
            com.google.android.gms.internal.ads.m2 r15 = (com.google.android.gms.internal.ads.C1406m2) r15
            com.google.android.gms.internal.ads.q2 r5 = r15.f15166f
            java.lang.String[] r8 = r15.f15167g
            com.google.android.gms.internal.ads.q2 r5 = com.google.android.gms.internal.ads.C1766uB.c(r5, r8, r4)
            if (r5 == 0) goto L_0x01a9
            int r5 = r5.f16037m
            r8 = 3
            if (r5 != r8) goto L_0x01a9
            r5 = r15
            goto L_0x01bc
        L_0x01a9:
            int r5 = r15.a()
        L_0x01ad:
            int r5 = r5 + -1
            if (r5 < 0) goto L_0x01b9
            com.google.android.gms.internal.ads.m2 r8 = r15.d(r5)
            r12.push(r8)
            goto L_0x01ad
        L_0x01b9:
            r8 = 3
            goto L_0x018c
        L_0x01bb:
            r5 = 0
        L_0x01bc:
            if (r5 == 0) goto L_0x015c
            int r8 = r5.a()
            r15 = 1
            if (r8 != r15) goto L_0x0201
            r8 = 0
            com.google.android.gms.internal.ads.m2 r12 = r5.d(r8)
            java.lang.String r12 = r12.f15162b
            if (r12 == 0) goto L_0x0201
            com.google.android.gms.internal.ads.m2 r12 = r5.d(r8)
            java.lang.String r12 = r12.f15162b
            int r15 = com.google.android.gms.internal.ads.So.f11890a
            com.google.android.gms.internal.ads.q2 r15 = r5.f15166f
            java.lang.String[] r5 = r5.f15167g
            com.google.android.gms.internal.ads.q2 r5 = com.google.android.gms.internal.ads.C1766uB.c(r15, r5, r4)
            if (r5 == 0) goto L_0x01e5
            int r5 = r5.f16038n
            r15 = r18
            goto L_0x01e8
        L_0x01e5:
            r5 = r18
            r15 = r5
        L_0x01e8:
            if (r5 != r15) goto L_0x01f6
            com.google.android.gms.internal.ads.q2 r8 = r1.f15166f
            java.lang.String[] r1 = r1.f15167g
            com.google.android.gms.internal.ads.q2 r1 = com.google.android.gms.internal.ads.C1766uB.c(r8, r1, r4)
            if (r1 == 0) goto L_0x01f6
            int r5 = r1.f16038n
        L_0x01f6:
            com.google.android.gms.internal.ads.Ug r1 = new com.google.android.gms.internal.ads.Ug
            r1.<init>(r12, r5)
            r5 = 33
            r14.setSpan(r1, r9, r3, r5)
            goto L_0x020a
        L_0x0201:
            r15 = r18
            java.lang.String r1 = "TtmlRenderUtil"
            java.lang.String r5 = "Skipping rubyText node without exactly one text child."
            com.google.android.gms.internal.ads.Ih.I(r1, r5)
        L_0x020a:
            int r1 = r13.f16041q
            r8 = 1
            if (r1 != r8) goto L_0x0217
            com.google.android.gms.internal.ads.Og r1 = new com.google.android.gms.internal.ads.Og
            r1.<init>()
            com.google.android.gms.internal.ads.J7.C(r14, r1, r9, r3)
        L_0x0217:
            int r1 = r13.j
            r5 = 1120403456(0x42c80000, float:100.0)
            if (r1 == r8) goto L_0x0291
            r8 = 2
            if (r1 == r8) goto L_0x0282
            r8 = 3
            if (r1 == r8) goto L_0x0229
            r19 = r2
            r16 = r5
            goto L_0x02a1
        L_0x0229:
            float r1 = r13.f16035k
            float r1 = r1 / r5
            java.lang.Class<android.text.style.RelativeSizeSpan> r8 = android.text.style.RelativeSizeSpan.class
            java.lang.Object[] r8 = r14.getSpans(r9, r3, r8)
            android.text.style.RelativeSizeSpan[] r8 = (android.text.style.RelativeSizeSpan[]) r8
            int r12 = r8.length
            r16 = r5
            r5 = 0
        L_0x0238:
            if (r5 >= r12) goto L_0x0275
            r15 = r8[r5]
            r19 = r2
            int r2 = r14.getSpanStart(r15)
            if (r2 > r9) goto L_0x0250
            int r2 = r14.getSpanEnd(r15)
            if (r2 < r3) goto L_0x0250
            float r2 = r15.getSizeChange()
            float r2 = r2 * r1
            r1 = r2
        L_0x0250:
            int r2 = r14.getSpanStart(r15)
            if (r2 != r9) goto L_0x026a
            int r2 = r14.getSpanEnd(r15)
            if (r2 != r3) goto L_0x026a
            int r2 = r14.getSpanFlags(r15)
            r4 = 33
            if (r2 != r4) goto L_0x0267
            r14.removeSpan(r15)
        L_0x0267:
            r17 = 1
            goto L_0x026d
        L_0x026a:
            r4 = 33
            goto L_0x0267
        L_0x026d:
            int r5 = r5 + 1
            r4 = r23
            r2 = r19
            r15 = -1
            goto L_0x0238
        L_0x0275:
            r19 = r2
            r4 = 33
            android.text.style.RelativeSizeSpan r2 = new android.text.style.RelativeSizeSpan
            r2.<init>(r1)
            r14.setSpan(r2, r9, r3, r4)
            goto L_0x02a1
        L_0x0282:
            r19 = r2
            r16 = r5
            android.text.style.RelativeSizeSpan r1 = new android.text.style.RelativeSizeSpan
            float r2 = r13.f16035k
            r1.<init>(r2)
            com.google.android.gms.internal.ads.J7.C(r14, r1, r9, r3)
            goto L_0x02a1
        L_0x0291:
            r19 = r2
            r16 = r5
            android.text.style.AbsoluteSizeSpan r1 = new android.text.style.AbsoluteSizeSpan
            float r2 = r13.f16035k
            int r2 = (int) r2
            r15 = 1
            r1.<init>(r2, r15)
            com.google.android.gms.internal.ads.J7.C(r14, r1, r9, r3)
        L_0x02a1:
            java.lang.String r1 = r0.f15161a
            java.lang.String r2 = "p"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x02c7
            float r1 = r13.f16043s
            r2 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x02bb
            r2 = -1028390912(0xffffffffc2b40000, float:-90.0)
            float r1 = r1 * r2
            float r1 = r1 / r16
            r7.f11852o = r1
        L_0x02bb:
            android.text.Layout$Alignment r1 = r13.f16039o
            if (r1 == 0) goto L_0x02c1
            r7.f11841c = r1
        L_0x02c1:
            android.text.Layout$Alignment r1 = r13.f16040p
            if (r1 == 0) goto L_0x02c7
            r7.f11842d = r1
        L_0x02c7:
            r4 = r23
            r2 = r19
            r1 = -1
            r8 = 1
            goto L_0x0026
        L_0x02cf:
            r4 = r23
            goto L_0x0026
        L_0x02d3:
            r11 = r24
            r10 = r26
            goto L_0x02cf
        L_0x02d8:
            r8 = 0
        L_0x02d9:
            r11 = r24
            r10 = r26
            int r1 = r0.a()
            if (r8 >= r1) goto L_0x02f5
            com.google.android.gms.internal.ads.m2 r1 = r0.d(r8)
            r2 = r21
            r4 = r23
            r7 = r10
            r5 = r11
            r1.i(r2, r4, r5, r6, r7)
            r17 = 1
            int r8 = r8 + 1
            goto L_0x02d9
        L_0x02f5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1406m2.i(long, java.util.Map, java.util.HashMap, java.lang.String, java.util.TreeMap):void");
    }

    public final void j(long j5, boolean z3, String str, TreeMap treeMap) {
        String str2;
        TreeMap treeMap2;
        boolean z6;
        long j6;
        HashMap hashMap = this.f15170k;
        hashMap.clear();
        HashMap hashMap2 = this.f15171l;
        hashMap2.clear();
        String str3 = this.f15161a;
        if (!"metadata".equals(str3)) {
            String str4 = this.f15168h;
            if (!"".equals(str4)) {
                str2 = str4;
            } else {
                str2 = str;
            }
            if (this.f15163c && z3) {
                SpannableStringBuilder f6 = f(str2, treeMap);
                String str5 = this.f15162b;
                str5.getClass();
                f6.append(str5);
            } else if ("br".equals(str3) && z3) {
                f(str2, treeMap).append(10);
            } else if (e(j5)) {
                for (Map.Entry entry : treeMap.entrySet()) {
                    CharSequence charSequence = ((C0824Sf) entry.getValue()).f11839a;
                    charSequence.getClass();
                    hashMap.put((String) entry.getKey(), Integer.valueOf(charSequence.length()));
                }
                boolean equals = "p".equals(str3);
                for (int i6 = 0; i6 < a(); i6++) {
                    C1406m2 d6 = d(i6);
                    if (z3 || equals) {
                        treeMap2 = treeMap;
                        z6 = true;
                        j6 = j5;
                    } else {
                        j6 = j5;
                        treeMap2 = treeMap;
                        z6 = false;
                    }
                    d6.j(j6, z6, str2, treeMap2);
                }
                if (equals) {
                    SpannableStringBuilder f7 = f(str2, treeMap);
                    int length = f7.length();
                    do {
                        length--;
                        if (length < 0 || f7.charAt(length) != ' ') {
                            if (length >= 0 && f7.charAt(length) != 10) {
                                f7.append(10);
                            }
                        }
                        length--;
                        break;
                    } while (f7.charAt(length) != ' ');
                    f7.append(10);
                }
                for (Map.Entry entry2 : treeMap.entrySet()) {
                    CharSequence charSequence2 = ((C0824Sf) entry2.getValue()).f11839a;
                    charSequence2.getClass();
                    hashMap2.put((String) entry2.getKey(), Integer.valueOf(charSequence2.length()));
                }
            }
        }
    }
}
