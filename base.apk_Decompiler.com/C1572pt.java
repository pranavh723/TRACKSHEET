package com.google.android.gms.internal.ads;

import B2.V;
import android.content.Context;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.pt  reason: case insensitive filesystem */
public abstract class C1572pt {

    /* renamed from: h  reason: collision with root package name */
    public static final String f15989h = new UUID(0, 0).toString();

    /* renamed from: a  reason: collision with root package name */
    public final String f15990a;

    /* renamed from: b  reason: collision with root package name */
    public final String f15991b;

    /* renamed from: c  reason: collision with root package name */
    public final String f15992c;

    /* renamed from: d  reason: collision with root package name */
    public final String f15993d;

    /* renamed from: e  reason: collision with root package name */
    public final String f15994e;

    /* renamed from: f  reason: collision with root package name */
    public final Xr f15995f;

    /* renamed from: g  reason: collision with root package name */
    public final C1528ot f15996g;

    public C1572pt(Context context, String str, String str2, String str3) {
        if (Xr.f12762t == null) {
            Xr.f12762t = new Xr(context, 2);
        }
        this.f15995f = Xr.f12762t;
        this.f15996g = C1528ot.c(context);
        this.f15990a = str;
        this.f15991b = str.concat("_3p");
        this.f15992c = str2;
        this.f15993d = str2.concat("_3p");
        this.f15994e = str3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00b6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final B2.V a(java.lang.String r17, java.lang.String r18, long r19, boolean r21) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            java.lang.String r2 = r0.f15991b
            r3 = 0
            com.google.android.gms.internal.ads.Xr r4 = r0.f15995f
            if (r1 == 0) goto L_0x003f
            java.util.UUID.fromString(r1)     // Catch:{ IllegalArgumentException -> 0x0042 }
            java.lang.String r5 = f15989h
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x0017
            goto L_0x0042
        L_0x0017:
            java.lang.Object r5 = r4.f12763r
            android.content.SharedPreferences r5 = (android.content.SharedPreferences) r5
            java.lang.String r5 = r5.getString(r2, r3)
            java.lang.Object r6 = r4.f12763r
            android.content.SharedPreferences r6 = (android.content.SharedPreferences) r6
            java.lang.String r7 = "paid_3p_hash_key"
            java.lang.String r6 = r6.getString(r7, r3)
            if (r5 == 0) goto L_0x003f
            if (r6 == 0) goto L_0x003f
            r7 = r18
            java.lang.String r6 = r0.e(r1, r7, r6)
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x003a
            goto L_0x004a
        L_0x003a:
            B2.V r1 = r16.b(r17, r18)
            return r1
        L_0x003f:
            r7 = r18
            goto L_0x004a
        L_0x0042:
            B2.V r1 = new B2.V
            r2 = 11
            r1.<init>((int) r2)
            return r1
        L_0x004a:
            if (r1 == 0) goto L_0x004e
            r5 = 1
            goto L_0x004f
        L_0x004e:
            r5 = 0
        L_0x004f:
            long r8 = java.lang.System.currentTimeMillis()
            r10 = 0
            int r6 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r6 < 0) goto L_0x00b6
            java.lang.String r6 = r0.f15992c
            java.lang.String r10 = r0.f15993d
            if (r5 == 0) goto L_0x0061
            r11 = r10
            goto L_0x0062
        L_0x0061:
            r11 = r6
        L_0x0062:
            java.lang.Object r12 = r4.f12763r
            android.content.SharedPreferences r12 = (android.content.SharedPreferences) r12
            r13 = -1
            long r11 = r12.getLong(r11, r13)
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r15 != 0) goto L_0x0071
            goto L_0x008d
        L_0x0071:
            int r15 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r15 >= 0) goto L_0x0082
            if (r5 == 0) goto L_0x0079
            r11 = r10
            goto L_0x007a
        L_0x0079:
            r11 = r6
        L_0x007a:
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r4.g(r11, r8)
            goto L_0x008d
        L_0x0082:
            long r11 = r11 + r19
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 < 0) goto L_0x008d
            B2.V r1 = r16.b(r17, r18)
            return r1
        L_0x008d:
            if (r5 == 0) goto L_0x0090
            goto L_0x0092
        L_0x0090:
            java.lang.String r2 = r0.f15990a
        L_0x0092:
            java.lang.Object r8 = r4.f12763r
            android.content.SharedPreferences r8 = (android.content.SharedPreferences) r8
            java.lang.String r2 = r8.getString(r2, r3)
            if (r2 != 0) goto L_0x00a3
            if (r21 != 0) goto L_0x00a3
            B2.V r1 = r16.b(r17, r18)
            return r1
        L_0x00a3:
            B2.V r1 = new B2.V
            if (r5 == 0) goto L_0x00a8
            r6 = r10
        L_0x00a8:
            java.lang.Object r3 = r4.f12763r
            android.content.SharedPreferences r3 = (android.content.SharedPreferences) r3
            long r3 = r3.getLong(r6, r13)
            r5 = 11
            r1.<init>((java.lang.Object) r2, (long) r3, (int) r5)
            return r1
        L_0x00b6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = r0.f15994e
            java.lang.String r3 = ": Invalid negative current timestamp. Updating PAID failed"
            java.lang.String r2 = r2.concat(r3)
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1572pt.a(java.lang.String, java.lang.String, long, boolean):B2.V");
    }

    public final V b(String str, String str2) {
        if (str == null) {
            return c(UUID.randomUUID().toString(), false);
        }
        String uuid = UUID.randomUUID().toString();
        this.f15995f.g("paid_3p_hash_key", uuid);
        return c(e(str, str2, uuid), true);
    }

    public final V c(String str, boolean z3) {
        String str2;
        String str3;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis >= 0) {
            if (z3) {
                str2 = this.f15993d;
            } else {
                str2 = this.f15992c;
            }
            Long valueOf = Long.valueOf(currentTimeMillis);
            Xr xr = this.f15995f;
            xr.g(str2, valueOf);
            if (z3) {
                str3 = this.f15991b;
            } else {
                str3 = this.f15990a;
            }
            xr.g(str3, str);
            return new V((Object) str, currentTimeMillis, 11);
        }
        throw new IllegalStateException(this.f15994e.concat(": Invalid negative current timestamp. Updating PAID failed"));
    }

    public final void d(boolean z3) {
        String str;
        String str2;
        if (z3) {
            str = this.f15993d;
        } else {
            str = this.f15992c;
        }
        Xr xr = this.f15995f;
        xr.h(str);
        if (z3) {
            str2 = this.f15991b;
        } else {
            str2 = this.f15990a;
        }
        xr.h(str2);
    }

    public final String e(String str, String str2, String str3) {
        String str4;
        if (str2 != null && str3 != null) {
            return UUID.nameUUIDFromBytes(C2477s.e(str, str2, str3).getBytes(StandardCharsets.UTF_8)).toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f15994e);
        sb.append(": Invalid argument to generate PAIDv1 on 3p traffic, Ad ID is not null, package name is ");
        String str5 = "not null";
        if (str2 == null) {
            str4 = "null";
        } else {
            str4 = str5;
        }
        sb.append(str4);
        sb.append(", hashKey is ");
        if (str3 == null) {
            str5 = "null";
        }
        sb.append(str5);
        throw new IllegalArgumentException(sb.toString());
    }
}
