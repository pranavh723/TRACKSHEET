package com.google.android.gms.internal.ads;

import K.h;

public final class Gp implements C1461nD {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9791a;

    /* renamed from: b  reason: collision with root package name */
    public final h f9792b;

    public /* synthetic */ Gp(int i6, h hVar) {
        this.f9791a = i6;
        this.f9792b = hVar;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Integer a() {
        /*
            r12 = this;
            K.h r0 = r12.f9792b
            java.lang.Object r0 = r0.f2547t
            com.google.android.gms.internal.ads.mc r0 = (com.google.android.gms.internal.ads.C1423mc) r0
            android.os.Bundle r0 = r0.f15205r
            r1 = -1
            if (r0 == 0) goto L_0x009e
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L_0x0013
            goto L_0x009e
        L_0x0013:
            java.lang.String r2 = "query_info_type"
            java.lang.String r3 = ""
            java.lang.String r0 = r0.getString(r2, r3)
            int r2 = r0.hashCode()
            r3 = 0
            r4 = 1
            r5 = 2
            r6 = 3
            r7 = 4
            r8 = 5
            r9 = 6
            r10 = 7
            r11 = 8
            switch(r2) {
                case 1743582862: goto L_0x007e;
                case 1743582863: goto L_0x0074;
                case 1743582864: goto L_0x006a;
                case 1743582865: goto L_0x0060;
                case 1743582866: goto L_0x0056;
                case 1743582867: goto L_0x004c;
                case 1743582868: goto L_0x0042;
                case 1743582869: goto L_0x0038;
                case 1743582870: goto L_0x002e;
                default: goto L_0x002c;
            }
        L_0x002c:
            goto L_0x0088
        L_0x002e:
            java.lang.String r2 = "requester_type_8"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0088
            r0 = r11
            goto L_0x0089
        L_0x0038:
            java.lang.String r2 = "requester_type_7"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0088
            r0 = r10
            goto L_0x0089
        L_0x0042:
            java.lang.String r2 = "requester_type_6"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0088
            r0 = r9
            goto L_0x0089
        L_0x004c:
            java.lang.String r2 = "requester_type_5"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0088
            r0 = r8
            goto L_0x0089
        L_0x0056:
            java.lang.String r2 = "requester_type_4"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0088
            r0 = r7
            goto L_0x0089
        L_0x0060:
            java.lang.String r2 = "requester_type_3"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0088
            r0 = r6
            goto L_0x0089
        L_0x006a:
            java.lang.String r2 = "requester_type_2"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0088
            r0 = r5
            goto L_0x0089
        L_0x0074:
            java.lang.String r2 = "requester_type_1"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0088
            r0 = r4
            goto L_0x0089
        L_0x007e:
            java.lang.String r2 = "requester_type_0"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0088
            r0 = r3
            goto L_0x0089
        L_0x0088:
            r0 = r1
        L_0x0089:
            switch(r0) {
                case 0: goto L_0x009d;
                case 1: goto L_0x009b;
                case 2: goto L_0x0099;
                case 3: goto L_0x0097;
                case 4: goto L_0x0095;
                case 5: goto L_0x0093;
                case 6: goto L_0x0091;
                case 7: goto L_0x008f;
                case 8: goto L_0x008d;
                default: goto L_0x008c;
            }
        L_0x008c:
            goto L_0x009e
        L_0x008d:
            r1 = r11
            goto L_0x009e
        L_0x008f:
            r1 = r10
            goto L_0x009e
        L_0x0091:
            r1 = r9
            goto L_0x009e
        L_0x0093:
            r1 = r8
            goto L_0x009e
        L_0x0095:
            r1 = r7
            goto L_0x009e
        L_0x0097:
            r1 = r6
            goto L_0x009e
        L_0x0099:
            r1 = r5
            goto L_0x009e
        L_0x009b:
            r1 = r4
            goto L_0x009e
        L_0x009d:
            r1 = r3
        L_0x009e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Gp.a():java.lang.Integer");
    }

    public final Object e() {
        switch (this.f9791a) {
            case 0:
                String str = ((C1423mc) this.f9792b.f2547t).f15208u;
                I7.A(str);
                return str;
            case 1:
                return Integer.valueOf(this.f9792b.f2546s);
            case 2:
                return Boolean.valueOf(((C1423mc) this.f9792b.f2547t).f15203C);
            case 3:
                return Boolean.valueOf(((C1423mc) this.f9792b.f2547t).f15205r.getBoolean("is_gbid"));
            case 4:
                return Boolean.valueOf(((C1423mc) this.f9792b.f2547t).f15202B);
            case 5:
                String str2 = ((C1423mc) this.f9792b.f2547t).f15212y;
                I7.A(str2);
                return str2;
            default:
                return a();
        }
    }
}
