package com.google.android.gms.internal.ads;

import H2.h;
import L1.m;
import P1.H;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.provider.Settings;
import android.util.SparseArray;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import m2.b;

/* renamed from: com.google.android.gms.internal.ads.at  reason: case insensitive filesystem */
public final class C0913at implements C1220hr, Hi {

    /* renamed from: w  reason: collision with root package name */
    public static final Object f13320w = new Object();

    /* renamed from: r  reason: collision with root package name */
    public final Object f13321r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f13322s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f13323t;

    /* renamed from: u  reason: collision with root package name */
    public Object f13324u;

    /* renamed from: v  reason: collision with root package name */
    public Object f13325v;

    public /* synthetic */ C0913at(h hVar, boolean z3, ArrayList arrayList, E6 e6, J6 j6) {
        this.f13321r = hVar;
        this.f13322s = z3;
        this.f13323t = arrayList;
        this.f13324u = e6;
        this.f13325v = j6;
    }

    public static C0913at a(C1177gs gsVar, C1264is isVar, C1307js jsVar, C1307js jsVar2, boolean z3) {
        if (jsVar != C1307js.NONE) {
            C1177gs gsVar2 = C1177gs.DEFINED_BY_JAVASCRIPT;
            C1307js jsVar3 = C1307js.NATIVE;
            if (gsVar == gsVar2 && jsVar == jsVar3) {
                throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            } else if (isVar != C1264is.DEFINED_BY_JAVASCRIPT || jsVar != jsVar3) {
                return new C0913at(gsVar, isVar, jsVar, jsVar2, z3);
            } else {
                throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            }
        } else {
            throw new IllegalArgumentException("Impression owner is none");
        }
    }

    public static String e(A5 a52) {
        B5 z3 = C5.z();
        String E = a52.x().E();
        z3.d();
        C5.J((C5) z3.f17338s, E);
        String D5 = a52.x().D();
        z3.d();
        C5.F((C5) z3.f17338s, D5);
        long w6 = a52.x().w();
        z3.d();
        C5.G((C5) z3.f17338s, w6);
        long y2 = a52.x().y();
        z3.d();
        C5.I((C5) z3.f17338s, y2);
        long x6 = a52.x().x();
        z3.d();
        C5.H((C5) z3.f17338s, x6);
        return b.b(((C5) z3.b()).d());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0061, code lost:
        return r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(com.google.android.gms.internal.ads.A5 r7) {
        /*
            r6 = this;
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Object r2 = f13320w
            monitor-enter(r2)
            com.google.android.gms.internal.ads.C5 r3 = r7.x()     // Catch:{ all -> 0x0030 }
            java.lang.String r3 = r3.E()     // Catch:{ all -> 0x0030 }
            java.io.File r3 = r6.d(r3)     // Catch:{ all -> 0x0030 }
            java.io.File r4 = new java.io.File     // Catch:{ all -> 0x0030 }
            java.lang.String r5 = "pcbc"
            r4.<init>(r3, r5)     // Catch:{ all -> 0x0030 }
            com.google.android.gms.internal.ads.jB r3 = r7.y()     // Catch:{ all -> 0x0030 }
            byte[] r3 = r3.b()     // Catch:{ all -> 0x0030 }
            boolean r3 = com.google.android.gms.internal.ads.C7.f0(r4, r3)     // Catch:{ all -> 0x0030 }
            if (r3 != 0) goto L_0x0032
            r7 = 4020(0xfb4, float:5.633E-42)
            r6.f(r0, r7)     // Catch:{ all -> 0x0030 }
            monitor-exit(r2)     // Catch:{ all -> 0x0030 }
            r7 = 0
            return r7
        L_0x0030:
            r7 = move-exception
            goto L_0x0062
        L_0x0032:
            java.lang.String r7 = e(r7)     // Catch:{ all -> 0x0030 }
            java.lang.Object r3 = r6.f13323t     // Catch:{ all -> 0x0030 }
            android.content.SharedPreferences r3 = (android.content.SharedPreferences) r3     // Catch:{ all -> 0x0030 }
            android.content.SharedPreferences$Editor r3 = r3.edit()     // Catch:{ all -> 0x0030 }
            java.lang.Object r4 = r6.f13324u     // Catch:{ all -> 0x0030 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0030 }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ all -> 0x0030 }
            java.lang.String r5 = "LATMTD"
            java.lang.String r4 = r5.concat(r4)     // Catch:{ all -> 0x0030 }
            r3.putString(r4, r7)     // Catch:{ all -> 0x0030 }
            boolean r7 = r3.commit()     // Catch:{ all -> 0x0030 }
            if (r7 == 0) goto L_0x005b
            r3 = 5015(0x1397, float:7.028E-42)
            r6.f(r0, r3)     // Catch:{ all -> 0x0030 }
            goto L_0x0060
        L_0x005b:
            r3 = 4021(0xfb5, float:5.635E-42)
            r6.f(r0, r3)     // Catch:{ all -> 0x0030 }
        L_0x0060:
            monitor-exit(r2)     // Catch:{ all -> 0x0030 }
            return r7
        L_0x0062:
            monitor-exit(r2)     // Catch:{ all -> 0x0030 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0913at.b(com.google.android.gms.internal.ads.A5):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0141, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean c(com.google.android.gms.internal.ads.A5 r15, com.google.android.gms.internal.ads.C1712t1 r16) {
        /*
            r14 = this;
            java.lang.String r0 = "d:"
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Object r3 = f13320w
            monitor-enter(r3)
            r4 = 1
            com.google.android.gms.internal.ads.C5 r5 = r14.g(r4)     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.C5 r6 = r15.x()     // Catch:{ all -> 0x002a }
            java.lang.String r6 = r6.E()     // Catch:{ all -> 0x002a }
            r7 = 0
            if (r5 == 0) goto L_0x002e
            java.lang.String r5 = r5.E()     // Catch:{ all -> 0x002a }
            boolean r5 = r5.equals(r6)     // Catch:{ all -> 0x002a }
            if (r5 == 0) goto L_0x002e
            r15 = 4014(0xfae, float:5.625E-42)
            r14.f(r1, r15)     // Catch:{ all -> 0x002a }
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            return r7
        L_0x002a:
            r0 = move-exception
            r15 = r0
            goto L_0x0195
        L_0x002e:
            long r8 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x002a }
            java.io.File r5 = r14.d(r6)     // Catch:{ all -> 0x002a }
            boolean r10 = r5.exists()     // Catch:{ all -> 0x002a }
            r11 = 4015(0xfaf, float:5.626E-42)
            if (r10 == 0) goto L_0x0075
            boolean r10 = r5.isDirectory()     // Catch:{ all -> 0x002a }
            java.lang.String r12 = "1"
            java.lang.String r13 = "0"
            if (r4 == r10) goto L_0x0049
            r12 = r13
        L_0x0049:
            boolean r5 = r5.isFile()     // Catch:{ all -> 0x002a }
            java.lang.String r10 = "1"
            java.lang.String r13 = "0"
            if (r4 == r5) goto L_0x0054
            r10 = r13
        L_0x0054:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x002a }
            r5.<init>(r0)     // Catch:{ all -> 0x002a }
            r5.append(r12)     // Catch:{ all -> 0x002a }
            java.lang.String r0 = ",f:"
            r5.append(r0)     // Catch:{ all -> 0x002a }
            r5.append(r10)     // Catch:{ all -> 0x002a }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x002a }
            java.lang.Object r5 = r14.f13325v     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.Qs r5 = (com.google.android.gms.internal.ads.Qs) r5     // Catch:{ all -> 0x002a }
            r10 = 4023(0xfb7, float:5.637E-42)
            r5.e(r10, r0, r8)     // Catch:{ all -> 0x002a }
            r14.f(r8, r11)     // Catch:{ all -> 0x002a }
            goto L_0x009a
        L_0x0075:
            boolean r0 = r5.mkdirs()     // Catch:{ all -> 0x002a }
            if (r0 != 0) goto L_0x009a
            boolean r15 = r5.canWrite()     // Catch:{ all -> 0x002a }
            java.lang.String r0 = "1"
            java.lang.String r1 = "0"
            if (r4 == r15) goto L_0x0086
            r0 = r1
        L_0x0086:
            java.lang.String r15 = "cw:"
            java.lang.String r15 = r15.concat(r0)     // Catch:{ all -> 0x002a }
            java.lang.Object r0 = r14.f13325v     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.Qs r0 = (com.google.android.gms.internal.ads.Qs) r0     // Catch:{ all -> 0x002a }
            r1 = 4024(0xfb8, float:5.639E-42)
            r0.e(r1, r15, r8)     // Catch:{ all -> 0x002a }
            r14.f(r8, r11)     // Catch:{ all -> 0x002a }
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            return r7
        L_0x009a:
            java.io.File r0 = r14.d(r6)     // Catch:{ all -> 0x002a }
            java.io.File r5 = new java.io.File     // Catch:{ all -> 0x002a }
            java.lang.String r6 = "pcam.jar"
            r5.<init>(r0, r6)     // Catch:{ all -> 0x002a }
            java.io.File r6 = new java.io.File     // Catch:{ all -> 0x002a }
            java.lang.String r8 = "pcbc"
            r6.<init>(r0, r8)     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.jB r8 = r15.z()     // Catch:{ all -> 0x002a }
            byte[] r8 = r8.b()     // Catch:{ all -> 0x002a }
            boolean r8 = com.google.android.gms.internal.ads.C7.f0(r5, r8)     // Catch:{ all -> 0x002a }
            if (r8 != 0) goto L_0x00c1
            r15 = 4016(0xfb0, float:5.628E-42)
            r14.f(r1, r15)     // Catch:{ all -> 0x002a }
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            return r7
        L_0x00c1:
            com.google.android.gms.internal.ads.jB r8 = r15.y()     // Catch:{ all -> 0x002a }
            byte[] r8 = r8.b()     // Catch:{ all -> 0x002a }
            boolean r6 = com.google.android.gms.internal.ads.C7.f0(r6, r8)     // Catch:{ all -> 0x002a }
            if (r6 != 0) goto L_0x00d6
            r15 = 4017(0xfb1, float:5.629E-42)
            r14.f(r1, r15)     // Catch:{ all -> 0x002a }
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            return r7
        L_0x00d6:
            if (r16 == 0) goto L_0x00ea
            boolean r5 = com.google.android.gms.internal.ads.C1712t1.v(r5)     // Catch:{ GeneralSecurityException -> 0x00dd }
            goto L_0x00de
        L_0x00dd:
            r5 = r7
        L_0x00de:
            if (r5 != 0) goto L_0x00ea
            r15 = 4018(0xfb2, float:5.63E-42)
            r14.f(r1, r15)     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.C7.X(r0)     // Catch:{ all -> 0x002a }
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            goto L_0x0141
        L_0x00ea:
            java.lang.String r15 = e(r15)     // Catch:{ all -> 0x002a }
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x002a }
            java.lang.Object r0 = r14.f13323t     // Catch:{ all -> 0x002a }
            android.content.SharedPreferences r0 = (android.content.SharedPreferences) r0     // Catch:{ all -> 0x002a }
            java.lang.Object r8 = r14.f13324u     // Catch:{ all -> 0x002a }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x002a }
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch:{ all -> 0x002a }
            java.lang.String r9 = "LATMTD"
            java.lang.String r8 = r9.concat(r8)     // Catch:{ all -> 0x002a }
            r9 = 0
            java.lang.String r0 = r0.getString(r8, r9)     // Catch:{ all -> 0x002a }
            java.lang.Object r8 = r14.f13323t     // Catch:{ all -> 0x002a }
            android.content.SharedPreferences r8 = (android.content.SharedPreferences) r8     // Catch:{ all -> 0x002a }
            android.content.SharedPreferences$Editor r8 = r8.edit()     // Catch:{ all -> 0x002a }
            java.lang.Object r9 = r14.f13324u     // Catch:{ all -> 0x002a }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x002a }
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch:{ all -> 0x002a }
            java.lang.String r10 = "LATMTD"
            java.lang.String r9 = r10.concat(r9)     // Catch:{ all -> 0x002a }
            r8.putString(r9, r15)     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x0135
            java.lang.Object r15 = r14.f13324u     // Catch:{ all -> 0x002a }
            java.lang.String r15 = (java.lang.String) r15     // Catch:{ all -> 0x002a }
            java.lang.String r15 = java.lang.String.valueOf(r15)     // Catch:{ all -> 0x002a }
            java.lang.String r9 = "FBAMTD"
            java.lang.String r15 = r9.concat(r15)     // Catch:{ all -> 0x002a }
            r8.putString(r15, r0)     // Catch:{ all -> 0x002a }
        L_0x0135:
            boolean r15 = r8.commit()     // Catch:{ all -> 0x002a }
            if (r15 != 0) goto L_0x0142
            r15 = 4019(0xfb3, float:5.632E-42)
            r14.f(r5, r15)     // Catch:{ all -> 0x002a }
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
        L_0x0141:
            return r7
        L_0x0142:
            java.util.HashSet r15 = new java.util.HashSet     // Catch:{ all -> 0x002a }
            r15.<init>()     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.ads.C5 r0 = r14.g(r4)     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x0154
            java.lang.String r0 = r0.E()     // Catch:{ all -> 0x002a }
            r15.add(r0)     // Catch:{ all -> 0x002a }
        L_0x0154:
            r0 = 2
            com.google.android.gms.internal.ads.C5 r0 = r14.g(r0)     // Catch:{ all -> 0x002a }
            if (r0 == 0) goto L_0x0162
            java.lang.String r0 = r0.E()     // Catch:{ all -> 0x002a }
            r15.add(r0)     // Catch:{ all -> 0x002a }
        L_0x0162:
            java.io.File r0 = new java.io.File     // Catch:{ all -> 0x002a }
            java.lang.Object r5 = r14.f13321r     // Catch:{ all -> 0x002a }
            android.content.Context r5 = (android.content.Context) r5     // Catch:{ all -> 0x002a }
            java.lang.String r6 = "pccache"
            java.io.File r5 = r5.getDir(r6, r7)     // Catch:{ all -> 0x002a }
            java.lang.Object r6 = r14.f13324u     // Catch:{ all -> 0x002a }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x002a }
            r0.<init>(r5, r6)     // Catch:{ all -> 0x002a }
            java.io.File[] r0 = r0.listFiles()     // Catch:{ all -> 0x002a }
            int r5 = r0.length     // Catch:{ all -> 0x002a }
        L_0x017a:
            if (r7 >= r5) goto L_0x018e
            r6 = r0[r7]     // Catch:{ all -> 0x002a }
            java.lang.String r8 = r6.getName()     // Catch:{ all -> 0x002a }
            boolean r8 = r15.contains(r8)     // Catch:{ all -> 0x002a }
            if (r8 != 0) goto L_0x018b
            com.google.android.gms.internal.ads.C7.X(r6)     // Catch:{ all -> 0x002a }
        L_0x018b:
            int r7 = r7 + 1
            goto L_0x017a
        L_0x018e:
            r15 = 5014(0x1396, float:7.026E-42)
            r14.f(r1, r15)     // Catch:{ all -> 0x002a }
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            return r4
        L_0x0195:
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0913at.c(com.google.android.gms.internal.ads.A5, com.google.android.gms.internal.ads.t1):boolean");
    }

    public File d(String str) {
        return new File(new File(((Context) this.f13321r).getDir("pccache", 0), (String) this.f13324u), str);
    }

    public void f(long j, int i6) {
        ((Qs) this.f13325v).b(j, i6);
    }

    public C5 g(int i6) {
        String str;
        C1634rB rBVar;
        String str2 = (String) this.f13324u;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f13323t;
        if (i6 == 1) {
            str = sharedPreferences.getString("LATMTD".concat(String.valueOf(str2)), (String) null);
        } else {
            str = sharedPreferences.getString("FBAMTD".concat(String.valueOf(str2)), (String) null);
        }
        if (str != null) {
            long currentTimeMillis = System.currentTimeMillis();
            try {
                byte[] m6 = b.m(str);
                C1197hB v6 = C1283jB.v(m6, 0, m6.length);
                if (this.f13322s) {
                    C1634rB rBVar2 = C1634rB.f16231a;
                    YB yb = YB.f12805c;
                    rBVar = C1634rB.f16232b;
                } else {
                    rBVar = C1634rB.b();
                }
                return C5.C(v6, rBVar);
            } catch (IB unused) {
            } catch (NullPointerException unused2) {
                f(currentTimeMillis, 2029);
            } catch (RuntimeException unused3) {
                f(currentTimeMillis, 2032);
            }
        }
        return null;
    }

    public Object k(Object obj) {
        long j;
        long j5;
        int i6;
        h hVar = (h) this.f13321r;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (((H) ((C1828vm) hVar.f2157s).f5088a).k()) {
            return null;
        }
        J6 j6 = (J6) this.f13325v;
        E6 e6 = (E6) this.f13324u;
        boolean z3 = this.f13322s;
        C1828vm vmVar = (C1828vm) hVar.f2157s;
        SparseArray sparseArray = C1828vm.f17272h;
        G6 L6 = H6.L();
        L6.d();
        H6.w((H6) L6.f17338s, (ArrayList) this.f13323t);
        int i7 = 1;
        int i8 = Settings.Global.getInt(vmVar.f17273c.getContentResolver(), "airplane_mode_on", 0) != 0 ? 2 : 1;
        L6.d();
        H6.x((H6) L6.f17338s, i8);
        m mVar = m.f2706B;
        int q6 = mVar.f2712e.q(vmVar.f17273c, vmVar.f17275e);
        L6.d();
        H6.y((H6) L6.f17338s, q6);
        C1740tm tmVar = vmVar.f17276f;
        synchronized (tmVar.f16782h) {
            j = tmVar.f16777c;
        }
        L6.d();
        H6.E((H6) L6.f17338s, j);
        C1740tm tmVar2 = vmVar.f17276f;
        synchronized (tmVar2) {
            synchronized (tmVar2.j) {
                j5 = tmVar2.f16779e;
            }
        }
        L6.d();
        H6.D((H6) L6.f17338s, j5);
        C1740tm tmVar3 = vmVar.f17276f;
        synchronized (tmVar3.f16781g) {
            i6 = tmVar3.f16776b;
        }
        L6.d();
        H6.z((H6) L6.f17338s, i6);
        L6.d();
        H6.A((H6) L6.f17338s, j6);
        L6.d();
        H6.B((H6) L6.f17338s, e6);
        int i9 = vmVar.f17277g;
        L6.d();
        H6.C((H6) L6.f17338s, i9);
        int i10 = z3 ? 2 : 1;
        L6.d();
        H6.F((H6) L6.f17338s, i10);
        long b6 = vmVar.f17276f.b();
        L6.d();
        H6.H((H6) L6.f17338s, b6);
        mVar.j.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        L6.d();
        H6.G((H6) L6.f17338s, currentTimeMillis);
        if (Settings.Global.getInt(vmVar.f17273c.getContentResolver(), "wifi_on", 0) != 0) {
            i7 = 2;
        }
        L6.d();
        H6.I((H6) L6.f17338s, i7);
        byte[] d6 = ((H6) L6.b()).d();
        sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'completed_requests'");
        if (!z3) {
            sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'failed_requests'");
        }
        C7.P(sQLiteDatabase, ((C1828vm) hVar.f2157s).f17276f.b(), d6);
        return null;
    }

    public C0913at(Context context, int i6) {
        switch (i6) {
            case 4:
                this.f13321r = context;
                this.f13323t = IE.f10264c;
                return;
            default:
                this.f13321r = context;
                this.f13323t = new C1702ss(context);
                return;
        }
    }

    public /* synthetic */ C0913at(C1157gF gFVar, OF of, TF tf, IOException iOException, boolean z3) {
        this.f13321r = gFVar;
        this.f13323t = of;
        this.f13324u = tf;
        this.f13325v = iOException;
        this.f13322s = z3;
    }

    public C0913at(Context context, int i6, Qs qs, boolean z3) {
        this.f13322s = false;
        this.f13321r = context;
        this.f13324u = Integer.toString(i6 - 1);
        this.f13323t = context.getSharedPreferences("pcvmspf", 0);
        this.f13325v = qs;
        this.f13322s = z3;
    }

    public C0913at(C1177gs gsVar, C1264is isVar, C1307js jsVar, C1307js jsVar2, boolean z3) {
        this.f13324u = gsVar;
        this.f13325v = isVar;
        this.f13321r = jsVar;
        this.f13323t = jsVar2;
        this.f13322s = z3;
    }

    /* renamed from: k  reason: collision with other method in class */
    public void m27k(Object obj) {
        ((C0937bG) obj).d(0, ((C1157gF) this.f13321r).f14274a, (OF) this.f13323t, (TF) this.f13324u, (IOException) this.f13325v, this.f13322s);
    }
}
