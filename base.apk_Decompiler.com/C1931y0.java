package com.google.android.gms.internal.ads;

import B2.V;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.y0  reason: case insensitive filesystem */
public final class C1931y0 implements I {

    /* renamed from: a  reason: collision with root package name */
    public final C1128fn f17678a = new C1128fn(6);

    /* renamed from: b  reason: collision with root package name */
    public C1376lG f17679b;

    /* renamed from: c  reason: collision with root package name */
    public int f17680c;

    /* renamed from: d  reason: collision with root package name */
    public int f17681d;

    /* renamed from: e  reason: collision with root package name */
    public int f17682e;

    /* renamed from: f  reason: collision with root package name */
    public long f17683f = -1;

    /* renamed from: g  reason: collision with root package name */
    public T0 f17684g;

    /* renamed from: h  reason: collision with root package name */
    public E f17685h;

    /* renamed from: i  reason: collision with root package name */
    public V f17686i;
    public C1800v1 j;

    public final int a(E e4) {
        C1128fn fnVar = this.f17678a;
        fnVar.g(2);
        e4.B(fnVar.f14189a, 0, 2, false);
        return fnVar.z();
    }

    public final void b() {
        C1376lG lGVar = this.f17679b;
        lGVar.getClass();
        lGVar.q();
        this.f17679b.t(new M(-9223372036854775807L, 0));
        this.f17680c = 6;
    }

    public final boolean c(J j5) {
        E e4 = (E) j5;
        if (a(e4) == 65496) {
            int a6 = a(e4);
            this.f17681d = a6;
            C1128fn fnVar = this.f17678a;
            if (a6 == 65504) {
                fnVar.g(2);
                E e6 = (E) j5;
                e6.B(fnVar.f14189a, 0, 2, false);
                e6.g(fnVar.z() - 2, false);
                a6 = a(e4);
                this.f17681d = a6;
            }
            if (a6 == 65505) {
                E e7 = (E) j5;
                e7.g(2, false);
                fnVar.g(6);
                e7.B(fnVar.f14189a, 0, 6, false);
                if (fnVar.D() == 1165519206 && fnVar.z() == 0) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final void e(long j5, long j6) {
        if (j5 == 0) {
            this.f17680c = 0;
            this.j = null;
        } else if (this.f17680c == 5) {
            C1800v1 v1Var = this.j;
            v1Var.getClass();
            v1Var.e(j5, j6);
        }
    }

    public final void f(K k5) {
        this.f17679b = (C1376lG) k5;
    }

    public final List h() {
        Ku ku = Mu.f10874s;
        return C0960bv.f13573v;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0196, code lost:
        if (r19 == r11) goto L_0x0198;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0198, code lost:
        r19 = -9223372036854775807L;
     */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x022e  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x0285  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(com.google.android.gms.internal.ads.J r35, Q3.z r36) {
        /*
            r34 = this;
            r0 = r34
            r1 = r35
            r2 = r36
            r3 = 8
            r4 = 6
            r5 = -1
            r6 = 0
            r7 = 1
            int r8 = r0.f17680c
            r9 = 4
            com.google.android.gms.internal.ads.fn r10 = r0.f17678a
            r11 = -1
            r13 = 2
            if (r8 == 0) goto L_0x02a9
            if (r8 == r7) goto L_0x0294
            if (r8 == r13) goto L_0x00d3
            r11 = 5
            if (r8 == r9) goto L_0x0052
            if (r8 == r11) goto L_0x0028
            if (r8 != r4) goto L_0x0022
            return r5
        L_0x0022:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0028:
            B2.V r3 = r0.f17686i
            if (r3 == 0) goto L_0x0030
            com.google.android.gms.internal.ads.E r3 = r0.f17685h
            if (r1 == r3) goto L_0x003d
        L_0x0030:
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r0.f17685h = r1
            B2.V r3 = new B2.V
            long r4 = r0.f17683f
            r3.<init>(r1, r4)
            r0.f17686i = r3
        L_0x003d:
            com.google.android.gms.internal.ads.v1 r1 = r0.j
            r1.getClass()
            B2.V r3 = r0.f17686i
            int r1 = r1.i(r3, r2)
            if (r1 != r7) goto L_0x0051
            long r3 = r2.f5280a
            long r5 = r0.f17683f
            long r3 = r3 + r5
            r2.f5280a = r3
        L_0x0051:
            return r1
        L_0x0052:
            r4 = r1
            com.google.android.gms.internal.ads.E r4 = (com.google.android.gms.internal.ads.E) r4
            long r4 = r4.f9409u
            long r12 = r0.f17683f
            int r4 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r4 != 0) goto L_0x00d0
            byte[] r2 = r10.f14189a
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            boolean r2 = r1.B(r2, r6, r7, r7)
            if (r2 != 0) goto L_0x006b
            r0.b()
            return r6
        L_0x006b:
            r1.f9411w = r6
            com.google.android.gms.internal.ads.v1 r2 = r0.j
            if (r2 != 0) goto L_0x007a
            com.google.android.gms.internal.ads.v1 r2 = new com.google.android.gms.internal.ads.v1
            com.google.android.gms.internal.ads.t1 r4 = com.google.android.gms.internal.ads.Q1.f11464e
            r2.<init>(r4, r3)
            r0.j = r2
        L_0x007a:
            B2.V r2 = new B2.V
            long r4 = r0.f17683f
            r2.<init>(r1, r4)
            r0.f17686i = r2
            com.google.android.gms.internal.ads.v1 r1 = r0.j
            boolean r1 = r1.c(r2)
            if (r1 == 0) goto L_0x00cc
            com.google.android.gms.internal.ads.v1 r1 = r0.j
            B2.V r2 = new B2.V
            long r4 = r0.f17683f
            com.google.android.gms.internal.ads.lG r8 = r0.f17679b
            r8.getClass()
            r2.<init>((long) r4, (java.lang.Object) r8, (int) r3)
            r1.f(r2)
            com.google.android.gms.internal.ads.T0 r1 = r0.f17684g
            r1.getClass()
            com.google.android.gms.internal.ads.lG r2 = r0.f17679b
            r2.getClass()
            r3 = 1024(0x400, float:1.435E-42)
            com.google.android.gms.internal.ads.c0 r2 = r2.r(r3, r9)
            com.google.android.gms.internal.ads.yG r3 = new com.google.android.gms.internal.ads.yG
            r3.<init>()
            java.lang.String r4 = "image/jpeg"
            r3.a(r4)
            com.google.android.gms.internal.ads.a5 r4 = new com.google.android.gms.internal.ads.a5
            com.google.android.gms.internal.ads.M4[] r5 = new com.google.android.gms.internal.ads.M4[r7]
            r5[r6] = r1
            r4.<init>((com.google.android.gms.internal.ads.M4[]) r5)
            r3.j = r4
            com.google.android.gms.internal.ads.WG r1 = new com.google.android.gms.internal.ads.WG
            r1.<init>(r3)
            r2.f(r1)
            r0.f17680c = r11
            return r6
        L_0x00cc:
            r0.b()
            return r6
        L_0x00d0:
            r2.f5280a = r12
            return r7
        L_0x00d3:
            int r2 = r0.f17681d
            r3 = 65505(0xffe1, float:9.1792E-41)
            if (r2 != r3) goto L_0x028a
            com.google.android.gms.internal.ads.fn r2 = new com.google.android.gms.internal.ads.fn
            int r3 = r0.f17682e
            r2.<init>((int) r3)
            byte[] r3 = r2.f14189a
            int r8 = r0.f17682e
            r10 = r1
            com.google.android.gms.internal.ads.E r10 = (com.google.android.gms.internal.ads.E) r10
            r10.A(r3, r6, r8, r6)
            com.google.android.gms.internal.ads.T0 r3 = r0.f17684g
            if (r3 != 0) goto L_0x0291
            java.lang.String r3 = r2.G()
            java.lang.String r8 = "http://ns.adobe.com/xap/1.0/"
            boolean r3 = r8.equals(r3)
            if (r3 == 0) goto L_0x0291
            java.lang.String r2 = r2.G()
            if (r2 == 0) goto L_0x0291
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            long r14 = r1.f9408t
            int r1 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            r3 = 0
            if (r1 != 0) goto L_0x010c
            goto L_0x0281
        L_0x010c:
            java.lang.String r1 = "x:xmpmeta"
            org.xmlpull.v1.XmlPullParserFactory r8 = org.xmlpull.v1.XmlPullParserFactory.newInstance()     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            org.xmlpull.v1.XmlPullParser r8 = r8.newPullParser()     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            java.io.StringReader r10 = new java.io.StringReader     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            r10.<init>(r2)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            r8.setInput(r10)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            r8.next()     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            boolean r2 = com.google.android.gms.internal.ads.J7.M(r8, r1)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            if (r2 == 0) goto L_0x0200
            com.google.android.gms.internal.ads.Ku r2 = com.google.android.gms.internal.ads.Mu.f10874s     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            com.google.android.gms.internal.ads.bv r2 = com.google.android.gms.internal.ads.C0960bv.f13573v     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r18 = r16
        L_0x0132:
            r8.next()     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            java.lang.String r10 = "rdf:Description"
            boolean r10 = com.google.android.gms.internal.ads.J7.M(r8, r10)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            if (r10 != 0) goto L_0x016e
            java.lang.String r10 = "Container:Directory"
            boolean r10 = com.google.android.gms.internal.ads.J7.M(r8, r10)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            if (r10 == 0) goto L_0x015d
            java.lang.String r2 = "Container"
            java.lang.String r10 = "Item"
            com.google.android.gms.internal.ads.bv r2 = com.google.android.gms.internal.ads.C1766uB.i(r8, r2, r10)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
        L_0x014d:
            r32 = r18
            r19 = r11
            r11 = r32
            r18 = r5
            goto L_0x01d5
        L_0x0157:
            r18 = r5
        L_0x0159:
            r19 = r11
            goto L_0x020b
        L_0x015d:
            java.lang.String r10 = "GContainer:Directory"
            boolean r10 = com.google.android.gms.internal.ads.J7.M(r8, r10)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            if (r10 == 0) goto L_0x014d
            java.lang.String r2 = "GContainer"
            java.lang.String r10 = "GContainerItem"
            com.google.android.gms.internal.ads.bv r2 = com.google.android.gms.internal.ads.C1766uB.i(r8, r2, r10)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            goto L_0x014d
        L_0x016e:
            java.lang.String[] r2 = com.google.android.gms.internal.ads.C1766uB.f16881b     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0157 }
            r10 = r6
        L_0x0171:
            if (r10 >= r9) goto L_0x01fd
            r18 = r5
            r5 = r2[r10]     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            java.lang.String r5 = com.google.android.gms.internal.ads.J7.n(r8, r5)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            if (r5 == 0) goto L_0x01f6
            int r2 = java.lang.Integer.parseInt(r5)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            if (r2 != r7) goto L_0x01f3
            java.lang.String[] r2 = com.google.android.gms.internal.ads.C1766uB.f16882c     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            r5 = r6
        L_0x0186:
            if (r5 >= r9) goto L_0x0198
            r10 = r2[r5]     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            java.lang.String r10 = com.google.android.gms.internal.ads.J7.n(r8, r10)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            if (r10 == 0) goto L_0x019b
            long r19 = java.lang.Long.parseLong(r10)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            int r2 = (r19 > r11 ? 1 : (r19 == r11 ? 0 : -1))
            if (r2 != 0) goto L_0x019d
        L_0x0198:
            r19 = r16
            goto L_0x019d
        L_0x019b:
            int r5 = r5 + r7
            goto L_0x0186
        L_0x019d:
            java.lang.String[] r2 = com.google.android.gms.internal.ads.C1766uB.f16883d     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            r5 = r6
        L_0x01a0:
            if (r5 >= r13) goto L_0x01cd
            r10 = r2[r5]     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            java.lang.String r10 = com.google.android.gms.internal.ads.J7.n(r8, r10)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            if (r10 == 0) goto L_0x01cb
            long r22 = java.lang.Long.parseLong(r10)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            com.google.android.gms.internal.ads.z0 r24 = new com.google.android.gms.internal.ads.z0     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            java.lang.String r29 = "image/jpeg"
            r25 = 0
            r27 = 0
            r24.<init>(r25, r27, r29)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            r2 = r24
            com.google.android.gms.internal.ads.z0 r21 = new com.google.android.gms.internal.ads.z0     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            java.lang.String r26 = "video/mp4"
            r24 = 0
            r21.<init>(r22, r24, r26)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            r5 = r21
            com.google.android.gms.internal.ads.bv r2 = com.google.android.gms.internal.ads.Mu.s(r2, r5)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
            goto L_0x01cf
        L_0x01cb:
            int r5 = r5 + r7
            goto L_0x01a0
        L_0x01cd:
            com.google.android.gms.internal.ads.bv r2 = com.google.android.gms.internal.ads.C0960bv.f13573v     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x0159 }
        L_0x01cf:
            r32 = r19
            r19 = r11
            r11 = r32
        L_0x01d5:
            boolean r5 = com.google.android.gms.internal.ads.J7.G(r8, r1)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x020b }
            if (r5 == 0) goto L_0x01e9
            boolean r1 = r2.isEmpty()     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x020b }
            if (r1 == 0) goto L_0x01e3
        L_0x01e1:
            r1 = r3
            goto L_0x0213
        L_0x01e3:
            B2.V r1 = new B2.V     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x020b }
            r1.<init>((long) r11, (java.lang.Object) r2, (int) r4)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x020b }
            goto L_0x0213
        L_0x01e9:
            r5 = r18
            r32 = r19
            r18 = r11
            r11 = r32
            goto L_0x0132
        L_0x01f3:
            r19 = r11
            goto L_0x01e1
        L_0x01f6:
            r19 = r11
            int r10 = r10 + r7
            r5 = r18
            goto L_0x0171
        L_0x01fd:
            r18 = r5
            goto L_0x01f3
        L_0x0200:
            r18 = r5
            r19 = r11
            java.lang.String r1 = "Couldn't find xmp metadata"
            com.google.android.gms.internal.ads.X5 r1 = com.google.android.gms.internal.ads.X5.a(r3, r1)     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x020b }
            throw r1     // Catch:{ X5 | NumberFormatException | XmlPullParserException -> 0x020b }
        L_0x020b:
            java.lang.String r1 = "MotionPhotoXmpParser"
            java.lang.String r2 = "Ignoring unexpected XMP metadata"
            com.google.android.gms.internal.ads.Ih.M(r1, r2)
            goto L_0x01e1
        L_0x0213:
            if (r1 != 0) goto L_0x0217
            goto L_0x0281
        L_0x0217:
            java.lang.Object r2 = r1.f866t
            com.google.android.gms.internal.ads.bv r2 = (com.google.android.gms.internal.ads.C0960bv) r2
            int r4 = r2.f13575u
            if (r4 >= r13) goto L_0x0221
            goto L_0x0281
        L_0x0221:
            int r4 = r4 + -1
            r5 = r6
            r22 = r19
            r24 = r22
            r28 = r24
            r30 = r28
        L_0x022c:
            if (r4 < 0) goto L_0x0265
            java.lang.Object r7 = r2.get(r4)
            com.google.android.gms.internal.ads.z0 r7 = (com.google.android.gms.internal.ads.C1975z0) r7
            java.lang.String r8 = r7.f17924a
            java.lang.String r9 = "video/mp4"
            boolean r8 = r9.equals(r8)
            r5 = r5 | r8
            if (r4 != 0) goto L_0x024a
            long r7 = r7.f17926c
            long r14 = r14 - r7
            r7 = 0
        L_0x0244:
            r32 = r14
            r14 = r7
            r7 = r32
            goto L_0x024f
        L_0x024a:
            long r7 = r7.f17925b
            long r7 = r14 - r7
            goto L_0x0244
        L_0x024f:
            if (r5 == 0) goto L_0x025a
            int r9 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r9 == 0) goto L_0x025a
            long r30 = r7 - r14
            r5 = r6
            r28 = r14
        L_0x025a:
            if (r4 != 0) goto L_0x025e
            r24 = r7
        L_0x025e:
            if (r4 != 0) goto L_0x0262
            r22 = r14
        L_0x0262:
            int r4 = r4 + -1
            goto L_0x022c
        L_0x0265:
            int r2 = (r28 > r19 ? 1 : (r28 == r19 ? 0 : -1))
            if (r2 == 0) goto L_0x0281
            int r2 = (r30 > r19 ? 1 : (r30 == r19 ? 0 : -1))
            if (r2 == 0) goto L_0x0281
            int r2 = (r22 > r19 ? 1 : (r22 == r19 ? 0 : -1))
            if (r2 == 0) goto L_0x0281
            int r2 = (r24 > r19 ? 1 : (r24 == r19 ? 0 : -1))
            if (r2 != 0) goto L_0x0276
            goto L_0x0281
        L_0x0276:
            com.google.android.gms.internal.ads.T0 r21 = new com.google.android.gms.internal.ads.T0
            long r1 = r1.f865s
            r26 = r1
            r21.<init>(r22, r24, r26, r28, r30)
            r3 = r21
        L_0x0281:
            r0.f17684g = r3
            if (r3 == 0) goto L_0x0291
            long r1 = r3.f11925d
            r0.f17683f = r1
            goto L_0x0291
        L_0x028a:
            int r2 = r0.f17682e
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r1.k(r2)
        L_0x0291:
            r0.f17680c = r6
            return r6
        L_0x0294:
            r10.g(r13)
            byte[] r2 = r10.f14189a
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r1.A(r2, r6, r13, r6)
            int r1 = r10.z()
            int r1 = r1 + -2
            r0.f17682e = r1
            r0.f17680c = r13
            return r6
        L_0x02a9:
            r19 = r11
            r10.g(r13)
            byte[] r2 = r10.f14189a
            com.google.android.gms.internal.ads.E r1 = (com.google.android.gms.internal.ads.E) r1
            r1.A(r2, r6, r13, r6)
            int r1 = r10.z()
            r0.f17681d = r1
            r2 = 65498(0xffda, float:9.1782E-41)
            if (r1 != r2) goto L_0x02cd
            long r1 = r0.f17683f
            int r1 = (r1 > r19 ? 1 : (r1 == r19 ? 0 : -1))
            if (r1 == 0) goto L_0x02c9
            r0.f17680c = r9
            return r6
        L_0x02c9:
            r0.b()
            return r6
        L_0x02cd:
            r2 = 65488(0xffd0, float:9.1768E-41)
            if (r1 < r2) goto L_0x02d7
            r2 = 65497(0xffd9, float:9.1781E-41)
            if (r1 <= r2) goto L_0x02de
        L_0x02d7:
            r2 = 65281(0xff01, float:9.1478E-41)
            if (r1 == r2) goto L_0x02de
            r0.f17680c = r7
        L_0x02de:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1931y0.i(com.google.android.gms.internal.ads.J, Q3.z):int");
    }
}
