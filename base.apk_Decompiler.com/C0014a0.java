package B2;

import H5.C0118a;
import I5.b;
import L5.e;
import L5.g;
import L5.j;
import P3.d;
import P5.o;
import android.content.Context;
import android.os.Bundle;
import androidx.datastore.preferences.protobuf.C0521k;
import com.google.android.gms.internal.ads.C0960bv;
import com.google.android.gms.internal.ads.C1097f;
import com.google.android.gms.internal.ads.C1207he;
import com.google.android.gms.internal.ads.C1271j;
import com.google.android.gms.internal.ads.C1359l;
import com.google.android.gms.internal.ads.C1491o;
import com.google.android.gms.internal.ads.C1535p;
import com.google.android.gms.internal.ads.C1947yG;
import com.google.android.gms.internal.ads.C7;
import com.google.android.gms.internal.ads.Gu;
import com.google.android.gms.internal.ads.Ku;
import com.google.android.gms.internal.ads.Mu;
import com.google.android.gms.internal.ads.SD;
import com.google.android.gms.internal.ads.So;
import com.google.android.gms.internal.ads.WG;
import com.google.android.gms.internal.ads.Yn;
import java.lang.ref.Reference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import n.C2477s;
import n5.h;

/* renamed from: B2.a0  reason: case insensitive filesystem */
public final class C0014a0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f959a = 0;

    /* renamed from: b  reason: collision with root package name */
    public long f960b;

    /* renamed from: c  reason: collision with root package name */
    public Object f961c;

    /* renamed from: d  reason: collision with root package name */
    public Object f962d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f963e;

    public C0014a0(long j, Bundle bundle, String str, String str2) {
        this.f961c = str;
        this.f962d = str2;
        this.f963e = bundle;
        this.f960b = j;
    }

    public static C0014a0 c(C0081x xVar) {
        Bundle g6 = xVar.f1378s.g();
        return new C0014a0(xVar.f1380u, g6, xVar.f1377r, xVar.f1379t);
    }

    public boolean a(C0118a aVar, g gVar, ArrayList arrayList, boolean z3) {
        h.e("call", gVar);
        Iterator it = ((ConcurrentLinkedQueue) this.f963e).iterator();
        while (true) {
            boolean z6 = false;
            if (!it.hasNext()) {
                return false;
            }
            j jVar = (j) it.next();
            h.d("connection", jVar);
            synchronized (jVar) {
                if (z3) {
                    if (jVar.f2816g != null) {
                        z6 = true;
                    }
                    if (!z6) {
                        continue;
                    }
                }
                if (jVar.h(aVar, arrayList)) {
                    gVar.a(jVar);
                    return true;
                }
            }
        }
    }

    public int b(j jVar, long j) {
        byte[] bArr = b.f2370a;
        ArrayList arrayList = jVar.f2824p;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i6);
            if (reference.get() != null) {
                i6++;
            } else {
                o oVar = o.f4963a;
                o.f4963a.j("A connection to " + jVar.f2811b.f2351a.f2178h + " was leaked. Did you forget to close a response body?", ((e) reference).f2790a);
                arrayList.remove(i6);
                jVar.j = true;
                if (arrayList.isEmpty()) {
                    jVar.f2825q = j - this.f960b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v1, resolved type: com.google.android.gms.internal.measurement.g1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v25, resolved type: android.util.Pair} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v2, resolved type: com.google.android.gms.internal.measurement.g1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v3, resolved type: com.google.android.gms.internal.measurement.g1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v5, resolved type: com.google.android.gms.internal.measurement.g1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v38, resolved type: android.util.Pair} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v6, resolved type: com.google.android.gms.internal.measurement.g1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v7, resolved type: com.google.android.gms.internal.measurement.g1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v8, resolved type: com.google.android.gms.internal.measurement.g1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v10, resolved type: com.google.android.gms.internal.measurement.g1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v11, resolved type: com.google.android.gms.internal.measurement.g1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v12, resolved type: com.google.android.gms.internal.measurement.g1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v67, resolved type: android.util.Pair} */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x012b, code lost:
        if (r9 != null) goto L_0x0100;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01e9  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01f8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.android.gms.internal.measurement.C2050g1 d(com.google.android.gms.internal.measurement.C2050g1 r21, java.lang.String r22) {
        /*
            r20 = this;
            r1 = r20
            r7 = r21
            r3 = r22
            java.lang.String r0 = r7.s()
            java.util.List r14 = r7.p()
            java.lang.Object r2 = r1.f963e
            B2.c r2 = (B2.C0019c) r2
            B2.Z1 r4 = r2.f835t
            r4.i0()
            java.lang.String r5 = "_eid"
            com.google.android.gms.internal.measurement.j1 r6 = B2.C0023d0.z(r7, r5)
            r8 = 0
            if (r6 != 0) goto L_0x0022
            r6 = r8
            goto L_0x0026
        L_0x0022:
            java.io.Serializable r6 = B2.C0023d0.G(r6)
        L_0x0026:
            r10 = r6
            java.lang.Long r10 = (java.lang.Long) r10
            if (r10 == 0) goto L_0x0244
            java.lang.String r6 = "_ep"
            boolean r6 = r0.equals(r6)
            java.lang.Object r9 = r2.f768s
            r15 = r9
            B2.z0 r15 = (B2.C0088z0) r15
            if (r6 == 0) goto L_0x01fc
            r4.i0()
            java.lang.String r0 = "_en"
            com.google.android.gms.internal.measurement.j1 r0 = B2.C0023d0.z(r7, r0)
            if (r0 != 0) goto L_0x0045
            r0 = r8
            goto L_0x0049
        L_0x0045:
            java.io.Serializable r0 = B2.C0023d0.G(r0)
        L_0x0049:
            r6 = r0
            java.lang.String r6 = (java.lang.String) r6
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto L_0x005f
            B2.Z r0 = r15.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r2 = "Extra parameter without an event name. eventId"
            B2.X r0 = r0.f911y
            r0.g(r2, r10)
            return r8
        L_0x005f:
            java.lang.Object r0 = r1.f961c
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0
            B2.Z1 r2 = r2.f835t
            if (r0 == 0) goto L_0x0082
            java.lang.Object r0 = r1.f962d
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L_0x0082
            long r16 = r10.longValue()
            java.lang.Object r0 = r1.f962d
            java.lang.Long r0 = (java.lang.Long) r0
            long r18 = r0.longValue()
            int r0 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r0 == 0) goto L_0x007e
            goto L_0x0082
        L_0x007e:
            r17 = 0
            goto L_0x0153
        L_0x0082:
            B2.o r0 = r4.f948t
            B2.Z1.S(r0)
            java.lang.Object r4 = r0.f768s
            B2.z0 r4 = (B2.C0088z0) r4
            r0.r()
            r0.s()
            android.database.sqlite.SQLiteDatabase r0 = r0.i0()     // Catch:{ SQLiteException -> 0x0113, all -> 0x010f }
            java.lang.String r9 = "select main_event, children_to_process from main_event_params where app_id=? and event_id=?"
            java.lang.String r13 = r10.toString()     // Catch:{ SQLiteException -> 0x0113, all -> 0x010f }
            java.lang.String[] r13 = new java.lang.String[]{r3, r13}     // Catch:{ SQLiteException -> 0x0113, all -> 0x010f }
            android.database.Cursor r9 = r0.rawQuery(r9, r13)     // Catch:{ SQLiteException -> 0x0113, all -> 0x010f }
            boolean r0 = r9.moveToFirst()     // Catch:{ SQLiteException -> 0x00c1 }
            if (r0 != 0) goto L_0x00c5
            B2.Z r0 = r4.f1414w     // Catch:{ SQLiteException -> 0x00c1 }
            B2.C0088z0.l(r0)     // Catch:{ SQLiteException -> 0x00c1 }
            B2.X r0 = r0.f906F     // Catch:{ SQLiteException -> 0x00c1 }
            java.lang.String r13 = "Main event not found"
            r0.f(r13)     // Catch:{ SQLiteException -> 0x00c1 }
            r9.close()
            r0 = r8
            r16 = r0
        L_0x00bb:
            r17 = 0
            goto L_0x012e
        L_0x00bf:
            r0 = move-exception
            goto L_0x010c
        L_0x00c1:
            r0 = move-exception
            r16 = r8
            goto L_0x0109
        L_0x00c5:
            r0 = 0
            byte[] r0 = r9.getBlob(r0)     // Catch:{ SQLiteException -> 0x00c1 }
            r13 = 1
            long r16 = r9.getLong(r13)     // Catch:{ SQLiteException -> 0x00c1 }
            java.lang.Long r13 = java.lang.Long.valueOf(r16)     // Catch:{ SQLiteException -> 0x00c1 }
            r16 = r8
            com.google.android.gms.internal.measurement.f1 r8 = com.google.android.gms.internal.measurement.C2050g1.z()     // Catch:{ IOException -> 0x00ed }
            com.google.android.gms.internal.measurement.i2 r0 = B2.C0023d0.e0(r8, r0)     // Catch:{ IOException -> 0x00ed }
            com.google.android.gms.internal.measurement.f1 r0 = (com.google.android.gms.internal.measurement.C2045f1) r0     // Catch:{ IOException -> 0x00ed }
            com.google.android.gms.internal.measurement.j2 r0 = r0.e()     // Catch:{ IOException -> 0x00ed }
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0     // Catch:{ IOException -> 0x00ed }
            android.util.Pair r0 = android.util.Pair.create(r0, r13)     // Catch:{ SQLiteException -> 0x0108 }
            r9.close()
            goto L_0x00bb
        L_0x00ed:
            r0 = move-exception
            B2.Z r8 = r4.f1414w     // Catch:{ SQLiteException -> 0x0108 }
            B2.C0088z0.l(r8)     // Catch:{ SQLiteException -> 0x0108 }
            B2.X r8 = r8.f910x     // Catch:{ SQLiteException -> 0x0108 }
            java.lang.String r13 = "Failed to merge main event. appId, eventId"
            r17 = 0
            B2.Y r11 = B2.Z.z(r3)     // Catch:{ SQLiteException -> 0x0106 }
            r8.i(r13, r11, r10, r0)     // Catch:{ SQLiteException -> 0x0106 }
        L_0x0100:
            r9.close()
        L_0x0103:
            r0 = r16
            goto L_0x012e
        L_0x0106:
            r0 = move-exception
            goto L_0x011f
        L_0x0108:
            r0 = move-exception
        L_0x0109:
            r17 = 0
            goto L_0x011f
        L_0x010c:
            r8 = r9
            goto L_0x01f6
        L_0x010f:
            r0 = move-exception
            r16 = r8
            goto L_0x0119
        L_0x0113:
            r0 = move-exception
            r16 = r8
            r17 = 0
            goto L_0x011d
        L_0x0119:
            r8 = r16
            goto L_0x01f6
        L_0x011d:
            r9 = r16
        L_0x011f:
            B2.Z r4 = r4.f1414w     // Catch:{ all -> 0x00bf }
            B2.C0088z0.l(r4)     // Catch:{ all -> 0x00bf }
            B2.X r4 = r4.f910x     // Catch:{ all -> 0x00bf }
            java.lang.String r8 = "Error selecting main event"
            r4.g(r8, r0)     // Catch:{ all -> 0x00bf }
            if (r9 == 0) goto L_0x0103
            goto L_0x0100
        L_0x012e:
            if (r0 == 0) goto L_0x01e9
            java.lang.Object r4 = r0.first
            if (r4 != 0) goto L_0x0136
            goto L_0x01e9
        L_0x0136:
            com.google.android.gms.internal.measurement.g1 r4 = (com.google.android.gms.internal.measurement.C2050g1) r4
            r1.f961c = r4
            java.lang.Object r0 = r0.second
            java.lang.Long r0 = (java.lang.Long) r0
            long r8 = r0.longValue()
            r1.f960b = r8
            r2.i0()
            java.lang.Object r0 = r1.f961c
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0
            java.io.Serializable r0 = B2.C0023d0.A(r0, r5)
            java.lang.Long r0 = (java.lang.Long) r0
            r1.f962d = r0
        L_0x0153:
            long r4 = r1.f960b
            r8 = -1
            long r4 = r4 + r8
            r1.f960b = r4
            int r0 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r0 > 0) goto L_0x0192
            B2.o r0 = r2.f948t
            B2.Z1.S(r0)
            r0.r()
            java.lang.Object r4 = r0.f768s
            B2.z0 r4 = (B2.C0088z0) r4
            B2.Z r5 = r4.f1414w
            B2.C0088z0.l(r5)
            java.lang.String r8 = "Clearing complex main event info. appId"
            B2.X r5 = r5.f906F
            r5.g(r8, r3)
            android.database.sqlite.SQLiteDatabase r0 = r0.i0()     // Catch:{ SQLiteException -> 0x0184 }
            java.lang.String r5 = "delete from main_event_params where app_id=?"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch:{ SQLiteException -> 0x0184 }
            r0.execSQL(r5, r3)     // Catch:{ SQLiteException -> 0x0184 }
            goto L_0x01a2
        L_0x0184:
            r0 = move-exception
            B2.Z r3 = r4.f1414w
            B2.C0088z0.l(r3)
            java.lang.String r4 = "Error clearing complex main event"
            B2.X r3 = r3.f910x
            r3.g(r4, r0)
            goto L_0x01a2
        L_0x0192:
            B2.o r8 = r2.f948t
            B2.Z1.S(r8)
            long r11 = r1.f960b
            java.lang.Object r0 = r1.f961c
            r13 = r0
            com.google.android.gms.internal.measurement.g1 r13 = (com.google.android.gms.internal.measurement.C2050g1) r13
            r9 = r3
            r8.K(r9, r10, r11, r13)
        L_0x01a2:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Object r3 = r1.f961c
            com.google.android.gms.internal.measurement.g1 r3 = (com.google.android.gms.internal.measurement.C2050g1) r3
            java.util.List r3 = r3.p()
            java.util.Iterator r3 = r3.iterator()
        L_0x01b3:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x01d0
            java.lang.Object r4 = r3.next()
            com.google.android.gms.internal.measurement.j1 r4 = (com.google.android.gms.internal.measurement.C2065j1) r4
            r2.i0()
            java.lang.String r5 = r4.q()
            com.google.android.gms.internal.measurement.j1 r5 = B2.C0023d0.z(r7, r5)
            if (r5 != 0) goto L_0x01b3
            r0.add(r4)
            goto L_0x01b3
        L_0x01d0:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L_0x01db
            r0.addAll(r14)
            r14 = r0
            goto L_0x01e7
        L_0x01db:
            B2.Z r0 = r15.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r2 = "No unique parameters in main event. eventName"
            B2.X r0 = r0.f911y
            r0.g(r2, r6)
        L_0x01e7:
            r0 = r6
            goto L_0x0244
        L_0x01e9:
            B2.Z r0 = r15.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r2 = "Extra parameter without existing main event. eventName, eventId"
            B2.X r0 = r0.f911y
            r0.h(r6, r10, r2)
            return r16
        L_0x01f6:
            if (r8 == 0) goto L_0x01fb
            r8.close()
        L_0x01fb:
            throw r0
        L_0x01fc:
            r16 = r8
            r17 = 0
            r1.f962d = r10
            r1.f961c = r7
            r4.i0()
            java.lang.Long r2 = java.lang.Long.valueOf(r17)
            java.lang.String r3 = "_epc"
            com.google.android.gms.internal.measurement.j1 r3 = B2.C0023d0.z(r7, r3)
            if (r3 != 0) goto L_0x0216
            r8 = r16
            goto L_0x021a
        L_0x0216:
            java.io.Serializable r8 = B2.C0023d0.G(r3)
        L_0x021a:
            if (r8 != 0) goto L_0x021d
            goto L_0x021e
        L_0x021d:
            r2 = r8
        L_0x021e:
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            r1.f960b = r2
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 > 0) goto L_0x0237
            B2.Z r2 = r15.f1414w
            B2.C0088z0.l(r2)
            java.lang.String r3 = "Complex event with zero extra param count. eventName"
            B2.X r2 = r2.f911y
            r2.g(r3, r0)
            goto L_0x0244
        L_0x0237:
            B2.o r2 = r4.f948t
            B2.Z1.S(r2)
            long r5 = r1.f960b
            r3 = r22
            r4 = r10
            r2.K(r3, r4, r5, r7)
        L_0x0244:
            com.google.android.gms.internal.measurement.i2 r2 = r21.i()
            com.google.android.gms.internal.measurement.f1 r2 = (com.google.android.gms.internal.measurement.C2045f1) r2
            r2.b()
            com.google.android.gms.internal.measurement.j2 r3 = r2.f18457s
            com.google.android.gms.internal.measurement.g1 r3 = (com.google.android.gms.internal.measurement.C2050g1) r3
            r3.F(r0)
            r2.b()
            com.google.android.gms.internal.measurement.j2 r0 = r2.f18457s
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0
            r0.D()
            r2.b()
            com.google.android.gms.internal.measurement.j2 r0 = r2.f18457s
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0
            r0.C(r14)
            com.google.android.gms.internal.measurement.j2 r0 = r2.e()
            com.google.android.gms.internal.measurement.g1 r0 = (com.google.android.gms.internal.measurement.C2050g1) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0014a0.d(com.google.android.gms.internal.measurement.g1, java.lang.String):com.google.android.gms.internal.measurement.g1");
    }

    public C0081x e() {
        return new C0081x((String) this.f961c, new C0078w(new Bundle((Bundle) this.f963e)), (String) this.f962d, this.f960b);
    }

    public void f(boolean z3) {
        W3.g gVar;
        boolean z6;
        this.f960b = -9223372036854775807L;
        C1271j jVar = (C1271j) this.f963e;
        if (jVar.f14632k == 1) {
            d dVar = jVar.f14628f;
            if (z3) {
                C1359l lVar = (C1359l) dVar.f4761s;
                C1491o oVar = lVar.f14934b;
                oVar.f15483m = 0;
                oVar.f15486p = -1;
                oVar.f15484n = -1;
                lVar.f14939g = -9223372036854775807L;
                lVar.f14937e = -9223372036854775807L;
                lVar.f(1);
                lVar.f14940h = -9223372036854775807L;
            }
            C1535p pVar = (C1535p) dVar.f4763u;
            C0521k kVar = pVar.f15733e;
            boolean z7 = false;
            kVar.f7729b = 0;
            kVar.f7730c = 0;
            pVar.f15734f = -9223372036854775807L;
            W3.g gVar2 = pVar.f15732d;
            if (gVar2.e() > 0) {
                if (gVar2.e() > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                C7.V(z6);
                while (gVar2.e() > 1) {
                    gVar2.g();
                }
                Object g6 = gVar2.g();
                g6.getClass();
                gVar2.j((Long) g6, 0);
            }
            W3.g gVar3 = pVar.f15731c;
            if (gVar3.e() > 0) {
                if (gVar3.e() > 0) {
                    z7 = true;
                }
                C7.V(z7);
                while (gVar3.e() > 1) {
                    gVar3.g();
                }
                Object g7 = gVar3.g();
                g7.getClass();
                gVar3.j((C1207he) g7, 0);
            }
            ((ArrayDeque) dVar.f4764v).clear();
            while (true) {
                gVar = jVar.f14624b;
                if (gVar.e() <= 1) {
                    break;
                }
                gVar.g();
            }
            if (gVar.e() == 1) {
                Long l5 = (Long) gVar.g();
                l5.getClass();
                dVar.c(l5.longValue(), jVar.f14633l);
            }
            Yn yn = jVar.f14631i;
            C7.I(yn);
            yn.b(new C1097f(0, jVar));
        }
    }

    public void g(boolean z3) {
        C1359l lVar = (C1359l) ((C1271j) this.f963e).f14628f.f4761s;
        lVar.f14941i = z3;
        lVar.f14940h = -9223372036854775807L;
    }

    public void h(int i6) {
        C1491o oVar = ((C1359l) ((C1271j) this.f963e).f14628f.f4761s).f14934b;
        if (oVar.j != i6) {
            oVar.j = i6;
            oVar.d(true);
        }
    }

    public void i(long j, long j5) {
        long j6;
        C1271j jVar = (C1271j) this.f963e;
        W3.g gVar = jVar.f14624b;
        long j7 = this.f960b;
        if (j7 == -9223372036854775807L) {
            j6 = 0;
        } else {
            j6 = j7 + 1;
        }
        gVar.j(Long.valueOf(j), j6);
        jVar.f14633l = j5;
        jVar.f14628f.c(0, j5);
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [com.google.android.gms.internal.ads.Gu, com.google.android.gms.internal.ads.Ju] */
    public void j(List list) {
        if (!((C0960bv) this.f961c).equals(list)) {
            ? gu = new Gu(4);
            gu.c(list);
            gu.c(((C1271j) this.f963e).f14627e);
            this.f961c = gu.f();
            WG wg = (WG) this.f962d;
            if (wg != null) {
                C1947yG yGVar = new C1947yG(wg);
                SD sd = wg.f12533A;
                if (sd == null || !sd.d()) {
                    sd = SD.f11783h;
                }
                yGVar.f17755z = sd;
                yGVar.e();
                C7.I((Object) null);
                throw null;
            }
        }
    }

    public void k() {
        ((C1271j) this.f963e).getClass();
    }

    public String toString() {
        switch (this.f959a) {
            case 0:
                String obj = ((Bundle) this.f963e).toString();
                String str = (String) this.f962d;
                int length = String.valueOf(str).length();
                String str2 = (String) this.f961c;
                StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + obj.length());
                sb.append("origin=");
                sb.append(str);
                sb.append(",name=");
                sb.append(str2);
                return C2477s.h(sb, ",params=", obj);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0014a0(C0019c cVar) {
        Objects.requireNonNull(cVar);
        this.f963e = cVar;
    }

    public C0014a0(C1271j jVar, Context context) {
        this.f963e = jVar;
        So.d(context);
        Ku ku = Mu.f10874s;
        this.f961c = C0960bv.f13573v;
        this.f960b = -9223372036854775807L;
    }

    public C0014a0(K5.d dVar) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        h.e("taskRunner", dVar);
        h.e("timeUnit", timeUnit);
        this.f960b = timeUnit.toNanos(5);
        this.f961c = dVar.e();
        this.f962d = new K5.b(this, C2477s.h(new StringBuilder(), b.f2376g, " ConnectionPool"));
        this.f963e = new ConcurrentLinkedQueue();
    }
}
