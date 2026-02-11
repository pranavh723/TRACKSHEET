package M1;

import android.os.Parcelable;

/* renamed from: M1.e0  reason: case insensitive filesystem */
public final class C0136e0 implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2962a;

    public /* synthetic */ C0136e0(int i6) {
        this.f2962a = i6;
    }

    /* JADX WARNING: type inference failed for: r3v15, types: [android.os.Parcelable] */
    /* JADX WARNING: type inference failed for: r3v67, types: [java.lang.Object[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object createFromParcel(android.os.Parcel r37) {
        /*
            r36 = this;
            r0 = r36
            r1 = r37
            int r2 = r0.f2962a
            switch(r2) {
                case 0: goto L_0x03eb;
                case 1: goto L_0x03c6;
                case 2: goto L_0x038f;
                case 3: goto L_0x033f;
                case 4: goto L_0x02fa;
                case 5: goto L_0x02cc;
                case 6: goto L_0x02a6;
                case 7: goto L_0x026f;
                case 8: goto L_0x0159;
                case 9: goto L_0x00d4;
                case 10: goto L_0x008c;
                case 11: goto L_0x002e;
                default: goto L_0x0009;
            }
        L_0x0009:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
        L_0x000e:
            int r4 = r1.dataPosition()
            if (r4 >= r2) goto L_0x0025
            int r4 = r1.readInt()
            char r5 = (char) r4
            r6 = 2
            if (r5 == r6) goto L_0x0020
            android.support.v4.media.session.b.J(r1, r4)
            goto L_0x000e
        L_0x0020:
            int r3 = android.support.v4.media.session.b.F(r1, r4)
            goto L_0x000e
        L_0x0025:
            android.support.v4.media.session.b.q(r1, r2)
            M1.h1 r1 = new M1.h1
            r1.<init>(r3)
            return r1
        L_0x002e:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r7 = r3
            r10 = r7
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r8 = r4
        L_0x003d:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x0083
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x007d;
                case 2: goto L_0x0077;
                case 3: goto L_0x006d;
                case 4: goto L_0x0067;
                case 5: goto L_0x0061;
                case 6: goto L_0x005b;
                case 7: goto L_0x0055;
                case 8: goto L_0x004f;
                default: goto L_0x004b;
            }
        L_0x004b:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x003d
        L_0x004f:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r15 = r3
            goto L_0x003d
        L_0x0055:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r14 = r3
            goto L_0x003d
        L_0x005b:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r13 = r3
            goto L_0x003d
        L_0x0061:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r12 = r3
            goto L_0x003d
        L_0x0067:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r3)
            r11 = r3
            goto L_0x003d
        L_0x006d:
            android.os.Parcelable$Creator<M1.w0> r4 = M1.C0171w0.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            M1.w0 r3 = (M1.C0171w0) r3
            r10 = r3
            goto L_0x003d
        L_0x0077:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r8 = r3
            goto L_0x003d
        L_0x007d:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r7 = r3
            goto L_0x003d
        L_0x0083:
            android.support.v4.media.session.b.q(r1, r2)
            M1.g1 r6 = new M1.g1
            r6.<init>(r7, r8, r10, r11, r12, r13, r14, r15)
            return r6
        L_0x008c:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r5 = 0
            r6 = 0
            r10 = r3
            r12 = r5
            r8 = r6
            r9 = r8
        L_0x0098:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x00cb
            int r3 = r1.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L_0x00c5
            r5 = 2
            if (r4 == r5) goto L_0x00bf
            r5 = 3
            if (r4 == r5) goto L_0x00b9
            r5 = 4
            if (r4 == r5) goto L_0x00b3
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x0098
        L_0x00b3:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r10 = r3
            goto L_0x0098
        L_0x00b9:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r12 = r3
            goto L_0x0098
        L_0x00bf:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r9 = r3
            goto L_0x0098
        L_0x00c5:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r8 = r3
            goto L_0x0098
        L_0x00cb:
            android.support.v4.media.session.b.q(r1, r2)
            M1.f1 r7 = new M1.f1
            r7.<init>(r8, r9, r10, r12)
            return r7
        L_0x00d4:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r7 = r3
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r13 = r11
            r14 = r13
            r15 = r14
            r16 = r15
            r17 = r16
            r18 = r17
            r19 = r18
            r20 = r19
            r6 = r4
            r12 = r6
        L_0x00ee:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x0150
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 2: goto L_0x014b;
                case 3: goto L_0x0146;
                case 4: goto L_0x0141;
                case 5: goto L_0x013c;
                case 6: goto L_0x0137;
                case 7: goto L_0x0132;
                case 8: goto L_0x0128;
                case 9: goto L_0x0123;
                case 10: goto L_0x011e;
                case 11: goto L_0x0119;
                case 12: goto L_0x0114;
                case 13: goto L_0x010f;
                case 14: goto L_0x010a;
                case 15: goto L_0x0105;
                case 16: goto L_0x0100;
                default: goto L_0x00fc;
            }
        L_0x00fc:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x00ee
        L_0x0100:
            boolean r20 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x00ee
        L_0x0105:
            boolean r19 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x00ee
        L_0x010a:
            boolean r18 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x00ee
        L_0x010f:
            boolean r17 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x00ee
        L_0x0114:
            boolean r16 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x00ee
        L_0x0119:
            boolean r15 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x00ee
        L_0x011e:
            boolean r14 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x00ee
        L_0x0123:
            boolean r13 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x00ee
        L_0x0128:
            android.os.Parcelable$Creator<M1.e1> r4 = M1.e1.CREATOR
            java.lang.Object[] r3 = android.support.v4.media.session.b.l(r1, r3, r4)
            r12 = r3
            M1.e1[] r12 = (M1.e1[]) r12
            goto L_0x00ee
        L_0x0132:
            int r11 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x00ee
        L_0x0137:
            int r10 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x00ee
        L_0x013c:
            boolean r9 = android.support.v4.media.session.b.B(r1, r3)
            goto L_0x00ee
        L_0x0141:
            int r8 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x00ee
        L_0x0146:
            int r7 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x00ee
        L_0x014b:
            java.lang.String r6 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x00ee
        L_0x0150:
            android.support.v4.media.session.b.q(r1, r2)
            M1.e1 r5 = new M1.e1
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r5
        L_0x0159:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r5 = 0
            r6 = 0
            r9 = r3
            r34 = r9
            r8 = r5
            r12 = r8
            r14 = r12
            r15 = r14
            r16 = r15
            r26 = r16
            r28 = r26
            r31 = r28
            r33 = r31
            r11 = r6
            r13 = r11
            r17 = r13
            r18 = r17
            r19 = r18
            r20 = r19
            r21 = r20
            r22 = r21
            r23 = r22
            r24 = r23
            r25 = r24
            r27 = r25
            r29 = r27
            r30 = r29
            r32 = r30
        L_0x018e:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x0266
            int r3 = r1.readInt()
            char r4 = (char) r3
            switch(r4) {
                case 1: goto L_0x025f;
                case 2: goto L_0x0258;
                case 3: goto L_0x0251;
                case 4: goto L_0x024a;
                case 5: goto L_0x0243;
                case 6: goto L_0x023c;
                case 7: goto L_0x0235;
                case 8: goto L_0x022d;
                case 9: goto L_0x0225;
                case 10: goto L_0x0219;
                case 11: goto L_0x020d;
                case 12: goto L_0x0206;
                case 13: goto L_0x01ff;
                case 14: goto L_0x01f8;
                case 15: goto L_0x01f1;
                case 16: goto L_0x01ea;
                case 17: goto L_0x01e3;
                case 18: goto L_0x01dc;
                case 19: goto L_0x01d1;
                case 20: goto L_0x01ca;
                case 21: goto L_0x01c3;
                case 22: goto L_0x01bc;
                case 23: goto L_0x01b5;
                case 24: goto L_0x01ae;
                case 25: goto L_0x01a7;
                case 26: goto L_0x01a0;
                default: goto L_0x019c;
            }
        L_0x019c:
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x018e
        L_0x01a0:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r34 = r3
            goto L_0x018e
        L_0x01a7:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r33 = r3
            goto L_0x018e
        L_0x01ae:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r32 = r3
            goto L_0x018e
        L_0x01b5:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r31 = r3
            goto L_0x018e
        L_0x01bc:
            java.util.ArrayList r3 = android.support.v4.media.session.b.k(r1, r3)
            r30 = r3
            goto L_0x018e
        L_0x01c3:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r29 = r3
            goto L_0x018e
        L_0x01ca:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r28 = r3
            goto L_0x018e
        L_0x01d1:
            android.os.Parcelable$Creator<M1.N> r4 = M1.N.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            M1.N r3 = (M1.N) r3
            r27 = r3
            goto L_0x018e
        L_0x01dc:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r26 = r3
            goto L_0x018e
        L_0x01e3:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r25 = r3
            goto L_0x018e
        L_0x01ea:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r24 = r3
            goto L_0x018e
        L_0x01f1:
            java.util.ArrayList r3 = android.support.v4.media.session.b.k(r1, r3)
            r23 = r3
            goto L_0x018e
        L_0x01f8:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r3)
            r22 = r3
            goto L_0x018e
        L_0x01ff:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r3)
            r21 = r3
            goto L_0x018e
        L_0x0206:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r20 = r3
            goto L_0x018e
        L_0x020d:
            android.os.Parcelable$Creator r4 = android.location.Location.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            android.location.Location r3 = (android.location.Location) r3
            r19 = r3
            goto L_0x018e
        L_0x0219:
            android.os.Parcelable$Creator<M1.X0> r4 = M1.X0.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            M1.X0 r3 = (M1.X0) r3
            r18 = r3
            goto L_0x018e
        L_0x0225:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r3)
            r17 = r3
            goto L_0x018e
        L_0x022d:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r16 = r3
            goto L_0x018e
        L_0x0235:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r15 = r3
            goto L_0x018e
        L_0x023c:
            boolean r3 = android.support.v4.media.session.b.B(r1, r3)
            r14 = r3
            goto L_0x018e
        L_0x0243:
            java.util.ArrayList r3 = android.support.v4.media.session.b.k(r1, r3)
            r13 = r3
            goto L_0x018e
        L_0x024a:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r12 = r3
            goto L_0x018e
        L_0x0251:
            android.os.Bundle r3 = android.support.v4.media.session.b.e(r1, r3)
            r11 = r3
            goto L_0x018e
        L_0x0258:
            long r3 = android.support.v4.media.session.b.G(r1, r3)
            r9 = r3
            goto L_0x018e
        L_0x025f:
            int r3 = android.support.v4.media.session.b.F(r1, r3)
            r8 = r3
            goto L_0x018e
        L_0x0266:
            android.support.v4.media.session.b.q(r1, r2)
            M1.b1 r7 = new M1.b1
            r7.<init>(r8, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            return r7
        L_0x026f:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = r3
            r5 = r4
        L_0x0276:
            int r6 = r1.dataPosition()
            if (r6 >= r2) goto L_0x029d
            int r6 = r1.readInt()
            char r7 = (char) r6
            r8 = 2
            if (r7 == r8) goto L_0x0298
            r8 = 3
            if (r7 == r8) goto L_0x0293
            r8 = 4
            if (r7 == r8) goto L_0x028e
            android.support.v4.media.session.b.J(r1, r6)
            goto L_0x0276
        L_0x028e:
            boolean r5 = android.support.v4.media.session.b.B(r1, r6)
            goto L_0x0276
        L_0x0293:
            boolean r4 = android.support.v4.media.session.b.B(r1, r6)
            goto L_0x0276
        L_0x0298:
            boolean r3 = android.support.v4.media.session.b.B(r1, r6)
            goto L_0x0276
        L_0x029d:
            android.support.v4.media.session.b.q(r1, r2)
            M1.Y0 r1 = new M1.Y0
            r1.<init>(r3, r4, r5)
            return r1
        L_0x02a6:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
        L_0x02ab:
            int r4 = r1.dataPosition()
            if (r4 >= r2) goto L_0x02c3
            int r4 = r1.readInt()
            char r5 = (char) r4
            r6 = 15
            if (r5 == r6) goto L_0x02be
            android.support.v4.media.session.b.J(r1, r4)
            goto L_0x02ab
        L_0x02be:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r4)
            goto L_0x02ab
        L_0x02c3:
            android.support.v4.media.session.b.q(r1, r2)
            M1.X0 r1 = new M1.X0
            r1.<init>(r3)
            return r1
        L_0x02cc:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = r3
        L_0x02d2:
            int r5 = r1.dataPosition()
            if (r5 >= r2) goto L_0x02f1
            int r5 = r1.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L_0x02ec
            r7 = 2
            if (r6 == r7) goto L_0x02e7
            android.support.v4.media.session.b.J(r1, r5)
            goto L_0x02d2
        L_0x02e7:
            int r4 = android.support.v4.media.session.b.F(r1, r5)
            goto L_0x02d2
        L_0x02ec:
            int r3 = android.support.v4.media.session.b.F(r1, r5)
            goto L_0x02d2
        L_0x02f1:
            android.support.v4.media.session.b.q(r1, r2)
            M1.W0 r1 = new M1.W0
            r1.<init>(r3, r4)
            return r1
        L_0x02fa:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r5 = r4
            r6 = r5
            r4 = r3
        L_0x0303:
            int r7 = r1.dataPosition()
            if (r7 >= r2) goto L_0x0336
            int r7 = r1.readInt()
            char r8 = (char) r7
            r9 = 1
            if (r8 == r9) goto L_0x0331
            r9 = 2
            if (r8 == r9) goto L_0x032c
            r9 = 3
            if (r8 == r9) goto L_0x0323
            r9 = 4
            if (r8 == r9) goto L_0x031e
            android.support.v4.media.session.b.J(r1, r7)
            goto L_0x0303
        L_0x031e:
            int r4 = android.support.v4.media.session.b.F(r1, r7)
            goto L_0x0303
        L_0x0323:
            android.os.Parcelable$Creator<M1.b1> r6 = M1.b1.CREATOR
            android.os.Parcelable r6 = android.support.v4.media.session.b.h(r1, r7, r6)
            M1.b1 r6 = (M1.b1) r6
            goto L_0x0303
        L_0x032c:
            int r3 = android.support.v4.media.session.b.F(r1, r7)
            goto L_0x0303
        L_0x0331:
            java.lang.String r5 = android.support.v4.media.session.b.i(r1, r7)
            goto L_0x0303
        L_0x0336:
            android.support.v4.media.session.b.q(r1, r2)
            M1.V0 r1 = new M1.V0
            r1.<init>(r5, r3, r6, r4)
            return r1
        L_0x033f:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r7 = r3
            r8 = r7
            r9 = r8
            r10 = r9
            r6 = r4
        L_0x034a:
            int r3 = r1.dataPosition()
            if (r3 >= r2) goto L_0x0386
            int r3 = r1.readInt()
            char r4 = (char) r3
            r5 = 1
            if (r4 == r5) goto L_0x0381
            r5 = 2
            if (r4 == r5) goto L_0x037c
            r5 = 3
            if (r4 == r5) goto L_0x0377
            r5 = 4
            if (r4 == r5) goto L_0x036d
            r5 = 5
            if (r4 == r5) goto L_0x0368
            android.support.v4.media.session.b.J(r1, r3)
            goto L_0x034a
        L_0x0368:
            android.os.IBinder r10 = android.support.v4.media.session.b.D(r1, r3)
            goto L_0x034a
        L_0x036d:
            android.os.Parcelable$Creator<M1.w0> r4 = M1.C0171w0.CREATOR
            android.os.Parcelable r3 = android.support.v4.media.session.b.h(r1, r3, r4)
            r9 = r3
            M1.w0 r9 = (M1.C0171w0) r9
            goto L_0x034a
        L_0x0377:
            java.lang.String r8 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x034a
        L_0x037c:
            java.lang.String r7 = android.support.v4.media.session.b.i(r1, r3)
            goto L_0x034a
        L_0x0381:
            int r6 = android.support.v4.media.session.b.F(r1, r3)
            goto L_0x034a
        L_0x0386:
            android.support.v4.media.session.b.q(r1, r2)
            M1.w0 r5 = new M1.w0
            r5.<init>(r6, r7, r8, r9, r10)
            return r5
        L_0x038f:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = 0
            r5 = r4
        L_0x0396:
            int r6 = r1.dataPosition()
            if (r6 >= r2) goto L_0x03bd
            int r6 = r1.readInt()
            char r7 = (char) r6
            r8 = 1
            if (r7 == r8) goto L_0x03b8
            r8 = 2
            if (r7 == r8) goto L_0x03b3
            r8 = 3
            if (r7 == r8) goto L_0x03ae
            android.support.v4.media.session.b.J(r1, r6)
            goto L_0x0396
        L_0x03ae:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r6)
            goto L_0x0396
        L_0x03b3:
            int r5 = android.support.v4.media.session.b.F(r1, r6)
            goto L_0x0396
        L_0x03b8:
            int r4 = android.support.v4.media.session.b.F(r1, r6)
            goto L_0x0396
        L_0x03bd:
            android.support.v4.media.session.b.q(r1, r2)
            M1.L0 r1 = new M1.L0
            r1.<init>(r4, r3, r5)
            return r1
        L_0x03c6:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
        L_0x03cb:
            int r4 = r1.dataPosition()
            if (r4 >= r2) goto L_0x03e2
            int r4 = r1.readInt()
            char r5 = (char) r4
            r6 = 2
            if (r5 == r6) goto L_0x03dd
            android.support.v4.media.session.b.J(r1, r4)
            goto L_0x03cb
        L_0x03dd:
            int r3 = android.support.v4.media.session.b.F(r1, r4)
            goto L_0x03cb
        L_0x03e2:
            android.support.v4.media.session.b.q(r1, r2)
            M1.z0 r1 = new M1.z0
            r1.<init>(r3)
            return r1
        L_0x03eb:
            int r2 = android.support.v4.media.session.b.O(r1)
            r3 = 0
            r4 = r3
        L_0x03f1:
            int r5 = r1.dataPosition()
            if (r5 >= r2) goto L_0x0410
            int r5 = r1.readInt()
            char r6 = (char) r5
            r7 = 1
            if (r6 == r7) goto L_0x040b
            r7 = 2
            if (r6 == r7) goto L_0x0406
            android.support.v4.media.session.b.J(r1, r5)
            goto L_0x03f1
        L_0x0406:
            java.lang.String r4 = android.support.v4.media.session.b.i(r1, r5)
            goto L_0x03f1
        L_0x040b:
            java.lang.String r3 = android.support.v4.media.session.b.i(r1, r5)
            goto L_0x03f1
        L_0x0410:
            android.support.v4.media.session.b.q(r1, r2)
            M1.N r1 = new M1.N
            r1.<init>(r3, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: M1.C0136e0.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    public final /* synthetic */ Object[] newArray(int i6) {
        switch (this.f2962a) {
            case 0:
                return new N[i6];
            case 1:
                return new C0177z0[i6];
            case 2:
                return new L0[i6];
            case 3:
                return new C0171w0[i6];
            case 4:
                return new V0[i6];
            case 5:
                return new W0[i6];
            case 6:
                return new X0[i6];
            case 7:
                return new Y0[i6];
            case 8:
                return new b1[i6];
            case 9:
                return new e1[i6];
            case 10:
                return new f1[i6];
            case 11:
                return new g1[i6];
            default:
                return new h1[i6];
        }
    }
}
