package B2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import i2.C2341e;
import i2.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import l2.C2388a;
import m2.C2399a;

public final class C1 extends J {

    /* renamed from: A  reason: collision with root package name */
    public final ArrayList f586A = new ArrayList();

    /* renamed from: B  reason: collision with root package name */
    public final C0086y1 f587B;

    /* renamed from: u  reason: collision with root package name */
    public final B1 f588u;

    /* renamed from: v  reason: collision with root package name */
    public K f589v;

    /* renamed from: w  reason: collision with root package name */
    public volatile Boolean f590w;

    /* renamed from: x  reason: collision with root package name */
    public final C0086y1 f591x;

    /* renamed from: y  reason: collision with root package name */
    public ScheduledExecutorService f592y;

    /* renamed from: z  reason: collision with root package name */
    public final V f593z;

    public C1(C0088z0 z0Var) {
        super(z0Var);
        this.f593z = new V(z0Var.f1392B);
        this.f588u = new B1(this);
        this.f591x = new C0086y1(this, z0Var, 0);
        this.f587B = new C0086y1(this, z0Var, 1);
    }

    public final boolean A() {
        r();
        s();
        if (!y()) {
            return true;
        }
        f2 f2Var = ((C0088z0) this.f768s).f1417z;
        C0088z0.j(f2Var);
        if (f2Var.W() >= ((Integer) H.f664J0.a((Object) null)).intValue()) {
            return true;
        }
        return false;
    }

    public final boolean B() {
        r();
        s();
        if (!y()) {
            return true;
        }
        f2 f2Var = ((C0088z0) this.f768s).f1417z;
        C0088z0.j(f2Var);
        if (f2Var.W() >= 241200) {
            return true;
        }
        return false;
    }

    public final void C(ComponentName componentName) {
        r();
        if (this.f589v != null) {
            this.f589v = null;
            Z z3 = ((C0088z0) this.f768s).f1414w;
            C0088z0.l(z3);
            z3.f906F.g("Disconnected from device MeasurementService", componentName);
            r();
            x();
        }
    }

    public final void D() {
        ((C0088z0) this.f768s).getClass();
    }

    public final void E() {
        r();
        V v6 = this.f593z;
        ((C2399a) v6.f866t).getClass();
        v6.f865s = SystemClock.elapsedRealtime();
        ((C0088z0) this.f768s).getClass();
        this.f591x.b(((Long) H.f690Y.a((Object) null)).longValue());
    }

    public final void F(Runnable runnable) {
        r();
        if (I()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f586A;
        C0088z0 z0Var = (C0088z0) this.f768s;
        z0Var.getClass();
        if (((long) arrayList.size()) >= 1000) {
            Z z3 = z0Var.f1414w;
            C0088z0.l(z3);
            z3.f910x.f("Discarding data. Max runnable queue size reached");
            return;
        }
        arrayList.add(runnable);
        this.f587B.b(60000);
        x();
    }

    public final void G() {
        r();
        C0088z0 z0Var = (C0088z0) this.f768s;
        Z z3 = z0Var.f1414w;
        C0088z0.l(z3);
        ArrayList arrayList = this.f586A;
        z3.f906F.g("Processing queued up service tasks", Integer.valueOf(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e4) {
                Z z6 = z0Var.f1414w;
                C0088z0.l(z6);
                z6.f910x.g("Task exception while flushing queue", e4);
            }
        }
        arrayList.clear();
        this.f587B.c();
    }

    public final h2 H(boolean z3) {
        long j;
        Pair pair;
        C0088z0 z0Var = (C0088z0) this.f768s;
        z0Var.getClass();
        P q6 = z0Var.q();
        String str = null;
        if (z3) {
            Z z6 = z0Var.f1414w;
            C0088z0.l(z6);
            C0088z0 z0Var2 = (C0088z0) z6.f768s;
            C0047l0 l0Var = z0Var2.f1413v;
            C0088z0.j(l0Var);
            if (l0Var.f1223w != null) {
                C0047l0 l0Var2 = z0Var2.f1413v;
                C0088z0.j(l0Var2);
                C0041j0 j0Var = l0Var2.f1223w;
                C0047l0 l0Var3 = (C0047l0) j0Var.f1174v;
                l0Var3.r();
                l0Var3.r();
                long j5 = ((C0047l0) j0Var.f1174v).v().getLong((String) j0Var.f1171s, 0);
                if (j5 == 0) {
                    j0Var.e();
                    j = 0;
                } else {
                    ((C0088z0) l0Var3.f768s).f1392B.getClass();
                    j = Math.abs(j5 - System.currentTimeMillis());
                }
                long j6 = j0Var.f1170r;
                if (j >= j6) {
                    if (j > j6 + j6) {
                        j0Var.e();
                    } else {
                        String string = l0Var3.v().getString((String) j0Var.f1173u, (String) null);
                        long j7 = l0Var3.v().getLong((String) j0Var.f1172t, 0);
                        j0Var.e();
                        if (string == null || j7 <= 0) {
                            pair = C0047l0.f1205R;
                        } else {
                            pair = new Pair(string, Long.valueOf(j7));
                        }
                        if (!(pair == null || pair == C0047l0.f1205R)) {
                            String valueOf = String.valueOf(pair.second);
                            String str2 = (String) pair.first;
                            StringBuilder sb = new StringBuilder(valueOf.length() + 1 + String.valueOf(str2).length());
                            sb.append(valueOf);
                            sb.append(":");
                            sb.append(str2);
                            str = sb.toString();
                        }
                    }
                }
                pair = null;
                String valueOf2 = String.valueOf(pair.second);
                String str22 = (String) pair.first;
                StringBuilder sb2 = new StringBuilder(valueOf2.length() + 1 + String.valueOf(str22).length());
                sb2.append(valueOf2);
                sb2.append(":");
                sb2.append(str22);
                str = sb2.toString();
            }
        }
        return q6.v(str);
    }

    public final boolean I() {
        r();
        s();
        if (this.f589v != null) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v11, resolved type: java.lang.String[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v19, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v67, resolved type: java.lang.String[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v23, resolved type: B2.z0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v24, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v25, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v26, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v27, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v28, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v29, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v30, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v34, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v35, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v36, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v37, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v38, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v39, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v46, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v43, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v58, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v54, resolved type: java.lang.String[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v59, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v55, resolved type: java.lang.String[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v73, resolved type: B2.z0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v52, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v53, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v54, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v55, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v56, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v57, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v60, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v61, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v64, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v65, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v66, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v67, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v68, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v69, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v70, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v74, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v75, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v76, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v79, resolved type: java.lang.String[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v80, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v81, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v82, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v86, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v87, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v88, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v89, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v90, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v91, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v92, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v93, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v94, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v97, resolved type: B2.z0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v82, resolved type: java.lang.String[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v83, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v84, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v94, resolved type: android.database.Cursor} */
    /* JADX WARNING: type inference failed for: r26v12 */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:132|133|134|135) */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:146|147|148|149) */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:162|163|164|165) */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:192|193|194|195) */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0198, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0199, code lost:
        r26 = r3;
        r25 = r4;
        r24 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x019d, code lost:
        r13 = r38;
        r25 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x01a2, code lost:
        r26 = r3;
        r25 = r4;
        r24 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x01a6, code lost:
        r13 = r38;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:?, code lost:
        r24 = r24;
        r25 = r25;
        r26 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x01ab, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x01ac, code lost:
        r26 = r3;
        r25 = r4;
        r24 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x01b0, code lost:
        r13 = r38;
        r25 = r25;
        r24 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x01e6, code lost:
        r0 = th;
        r26 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x01e8, code lost:
        r0 = e;
        r24 = r24;
        r25 = r25;
        r26 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x01ea, code lost:
        r0 = e;
        r24 = r24;
        r25 = r25;
        r26 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x01ec, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:?, code lost:
        B2.C0088z0.l(r12);
        r12.f910x.f("Failed to load event from local database");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x01fa, code lost:
        r26 = r26;
        r26 = r26;
        r26 = r26;
        r26 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:?, code lost:
        r1.recycle();
        r26 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x01fe, code lost:
        r1.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0201, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0221, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:?, code lost:
        B2.C0088z0.l(r12);
        r12.f910x.f("Failed to load user property from local database");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:?, code lost:
        r1.recycle();
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x023c, code lost:
        r1.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x023f, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x025b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:?, code lost:
        B2.C0088z0.l(r12);
        r12.f910x.f("Failed to load conditional user property from local database");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:?, code lost:
        r5.recycle();
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0277, code lost:
        r5.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x027a, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x02a4, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:?, code lost:
        B2.C0088z0.l(r12);
        r12.f910x.f("Failed to load default event parameters from local database");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x02b4, code lost:
        r24 = r24;
        r24 = r24;
        r24 = r24;
        r25 = r25;
        r25 = r25;
        r25 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:?, code lost:
        r5.recycle();
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0072, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x02c8, code lost:
        r0 = e;
        r24 = r24;
        r25 = r25;
        r26 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:202:0x02cb, code lost:
        r26 = r26;
        r25 = r25;
        r24 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:?, code lost:
        r24 = r24;
        r25 = r25;
        r26 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x02cd, code lost:
        r0 = e;
        r24 = r24;
        r25 = r25;
        r26 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0073, code lost:
        r13 = r22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x02fa, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x02fb, code lost:
        r26 = r3;
        r25 = r4;
        r24 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x0300, code lost:
        r26 = r3;
        r25 = r4;
        r24 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x0305, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x0306, code lost:
        r26 = r3;
        r25 = r4;
        r24 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0077, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x0317, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:222:0x0318, code lost:
        r26 = r3;
        r25 = r4;
        r24 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:0x031f, code lost:
        r26 = r3;
        r25 = r4;
        r24 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:0x0326, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x0327, code lost:
        r26 = r3;
        r25 = r4;
        r24 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:0x032e, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x032f, code lost:
        r26 = r3;
        r25 = r4;
        r24 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x0338, code lost:
        r26 = r3;
        r25 = r4;
        r24 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0078, code lost:
        r34 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x0341, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:232:0x0342, code lost:
        r26 = r3;
        r25 = r4;
        r24 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x0377, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x038d, code lost:
        r15 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:0x0391, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x0392, code lost:
        r26 = r3;
        r25 = r4;
        r23 = r13;
        r24 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x039c, code lost:
        r26 = r3;
        r25 = r4;
        r23 = r13;
        r24 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x03a6, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:0x03a7, code lost:
        r26 = r3;
        r25 = r4;
        r23 = r13;
        r24 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0087, code lost:
        r34 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:280:0x03f6, code lost:
        if (r13.inTransaction() != false) goto L_0x03f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:281:0x03f8, code lost:
        r13.endTransaction();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:284:0x040a, code lost:
        r26.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x0425, code lost:
        r26.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x044b, code lost:
        r26.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x0460, code lost:
        r15.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x0465, code lost:
        r13.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0096, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0097, code lost:
        r34 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0137, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0138, code lost:
        r25 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x013c, code lost:
        r25 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0140, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0141, code lost:
        r25 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0191, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0192, code lost:
        r26 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0194, code lost:
        r13 = r38;
        r26 = r26;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:132:0x01f0 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:146:0x0223 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:162:0x025d */
    /* JADX WARNING: Missing exception handler attribute for start block: B:192:0x02aa */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x01e6 A[ExcHandler: all (th java.lang.Throwable), PHI: r26 
      PHI: (r26v31 android.database.Cursor) = (r26v44 android.database.Cursor), (r26v44 android.database.Cursor), (r26v44 android.database.Cursor), (r26v44 android.database.Cursor), (r26v44 android.database.Cursor), (r26v44 android.database.Cursor), (r26v44 android.database.Cursor), (r26v44 android.database.Cursor), (r26v44 android.database.Cursor), (r26v59 android.database.Cursor), (r26v63 android.database.Cursor), (r26v67 android.database.Cursor), (r26v71 android.database.Cursor), (r26v85 android.database.Cursor), (r26v99 android.database.Cursor), (r26v103 android.database.Cursor), (r26v108 android.database.Cursor) binds: [B:194:0x02b4, B:179:0x0292, B:180:?, B:164:0x0267, B:159:0x0257, B:160:?, B:148:0x022d, B:143:0x021d, B:144:?, B:79:0x0164, B:82:0x0169, B:85:0x0170, B:87:0x0174, B:172:0x027e, B:113:0x01bf, B:134:0x01fa, B:120:0x01d5] A[DONT_GENERATE, DONT_INLINE], Splitter:B:113:0x01bf] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0072 A[Catch:{ SQLiteFullException -> 0x0096, SQLiteDatabaseLockedException -> 0x0087, SQLiteException -> 0x0077, all -> 0x0072 }, ExcHandler: all (th java.lang.Throwable), Splitter:B:17:0x006d] */
    /* JADX WARNING: Removed duplicated region for block: B:214:? A[ExcHandler: SQLiteDatabaseLockedException (unused android.database.sqlite.SQLiteDatabaseLockedException), SYNTHETIC, Splitter:B:85:0x0170] */
    /* JADX WARNING: Removed duplicated region for block: B:259:0x03c7 A[SYNTHETIC, Splitter:B:259:0x03c7] */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x03f2 A[SYNTHETIC, Splitter:B:278:0x03f2] */
    /* JADX WARNING: Removed duplicated region for block: B:284:0x040a  */
    /* JADX WARNING: Removed duplicated region for block: B:294:0x0425  */
    /* JADX WARNING: Removed duplicated region for block: B:302:0x044b  */
    /* JADX WARNING: Removed duplicated region for block: B:306:0x0460  */
    /* JADX WARNING: Removed duplicated region for block: B:308:0x0465  */
    /* JADX WARNING: Removed duplicated region for block: B:313:0x0481  */
    /* JADX WARNING: Removed duplicated region for block: B:314:0x048a  */
    /* JADX WARNING: Removed duplicated region for block: B:321:0x04b0  */
    /* JADX WARNING: Removed duplicated region for block: B:329:0x0551  */
    /* JADX WARNING: Removed duplicated region for block: B:367:0x05eb  */
    /* JADX WARNING: Removed duplicated region for block: B:369:0x060c  */
    /* JADX WARNING: Removed duplicated region for block: B:394:0x03d1 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:396:0x0451 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:397:0x0451 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:399:0x0451 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0191 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:74:0x0159] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void J(B2.K r64, j2.C2371a r65, B2.h2 r66) {
        /*
            r63 = this;
            r2 = r65
            r63.r()
            r63.s()
            r63.D()
            r3 = r63
            java.lang.Object r0 = r3.f768s
            r4 = r0
            B2.z0 r4 = (B2.C0088z0) r4
            r4.getClass()
            r6 = 100
            r7 = r66
            r0 = r6
            r8 = 0
        L_0x001b:
            r9 = 1001(0x3e9, float:1.403E-42)
            if (r8 >= r9) goto L_0x0685
            if (r0 != r6) goto L_0x0685
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            B2.S r10 = r4.n()
            java.lang.String r11 = "Error reading entries from local database"
            java.lang.String r12 = "entry"
            java.lang.String r13 = "type"
            java.lang.String r14 = "rowid"
            r10.r()
            boolean r0 = r10.f845v
            r16 = 0
            if (r0 == 0) goto L_0x0045
            r25 = r4
            r18 = r6
            r20 = r8
        L_0x0041:
            r1 = 0
        L_0x0042:
            r6 = 0
            goto L_0x047f
        L_0x0045:
            r18 = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.Object r0 = r10.f768s
            r15 = r0
            B2.z0 r15 = (B2.C0088z0) r15
            android.content.Context r0 = r15.f1409r
            java.lang.String r5 = "google_app_measurement_local.db"
            java.io.File r0 = r0.getDatabasePath(r5)
            boolean r0 = r0.exists()
            if (r0 == 0) goto L_0x047a
            r5 = 5
            r20 = r8
            r3 = 0
            r8 = r5
        L_0x0064:
            if (r3 >= r5) goto L_0x0469
            r5 = 1
            android.database.sqlite.SQLiteDatabase r22 = r10.x()     // Catch:{ SQLiteFullException -> 0x042e, SQLiteDatabaseLockedException -> 0x0410, SQLiteException -> 0x03e2, all -> 0x03df }
            if (r22 != 0) goto L_0x00a6
            r10.f845v = r5     // Catch:{ SQLiteFullException -> 0x0096, SQLiteDatabaseLockedException -> 0x0087, SQLiteException -> 0x0077, all -> 0x0072 }
            r25 = r4
            goto L_0x0041
        L_0x0072:
            r0 = move-exception
            r13 = r22
            goto L_0x03d2
        L_0x0077:
            r0 = move-exception
            r34 = r3
        L_0x007a:
            r25 = r4
            r35 = r12
        L_0x007e:
            r23 = r13
            r24 = r14
            r13 = r22
            r1 = 0
            goto L_0x03d5
        L_0x0087:
            r34 = r3
        L_0x0089:
            r25 = r4
            r35 = r12
        L_0x008d:
            r23 = r13
            r24 = r14
            r13 = r22
            r1 = 0
            goto L_0x03d8
        L_0x0096:
            r0 = move-exception
            r34 = r3
        L_0x0099:
            r25 = r4
            r35 = r12
        L_0x009d:
            r23 = r13
            r24 = r14
            r13 = r22
            r1 = 0
            goto L_0x03db
        L_0x00a6:
            r22.beginTransaction()     // Catch:{ SQLiteFullException -> 0x0096, SQLiteDatabaseLockedException -> 0x0087, SQLiteException -> 0x0077, all -> 0x0072 }
            java.lang.String r0 = "3"
            java.lang.String r23 = "messages"
            java.lang.String[] r24 = new java.lang.String[]{r14}     // Catch:{ all -> 0x03b6 }
            java.lang.String r25 = "type=?"
            java.lang.String[] r26 = new java.lang.String[]{r0}     // Catch:{ all -> 0x03b6 }
            java.lang.String r29 = "rowid desc"
            java.lang.String r30 = "1"
            r27 = 0
            r28 = 0
            android.database.Cursor r5 = r22.query(r23, r24, r25, r26, r27, r28, r29, r30)     // Catch:{ all -> 0x03b6 }
            boolean r0 = r5.moveToFirst()     // Catch:{ all -> 0x03b1 }
            r32 = -1
            if (r0 == 0) goto L_0x00e8
            r34 = r3
            r3 = 0
            long r23 = r5.getLong(r3)     // Catch:{ all -> 0x00da }
            r5.close()     // Catch:{ SQLiteFullException -> 0x00d8, SQLiteDatabaseLockedException -> 0x0089, SQLiteException -> 0x00d6, all -> 0x0072 }
            goto L_0x00ef
        L_0x00d6:
            r0 = move-exception
            goto L_0x007a
        L_0x00d8:
            r0 = move-exception
            goto L_0x0099
        L_0x00da:
            r0 = move-exception
        L_0x00db:
            r25 = r4
            r35 = r12
            r23 = r13
            r24 = r14
            r13 = r22
            r1 = 0
            goto L_0x03c5
        L_0x00e8:
            r34 = r3
            r5.close()     // Catch:{ SQLiteFullException -> 0x00d8, SQLiteDatabaseLockedException -> 0x0089, SQLiteException -> 0x00d6, all -> 0x0072 }
            r23 = r32
        L_0x00ef:
            int r0 = (r23 > r32 ? 1 : (r23 == r32 ? 0 : -1))
            if (r0 == 0) goto L_0x0105
            java.lang.String r0 = "rowid<?"
            r3 = 1
            java.lang.String[] r5 = new java.lang.String[r3]     // Catch:{ SQLiteFullException -> 0x00d8, SQLiteDatabaseLockedException -> 0x0089, SQLiteException -> 0x00d6, all -> 0x0072 }
            java.lang.String r3 = java.lang.String.valueOf(r23)     // Catch:{ SQLiteFullException -> 0x00d8, SQLiteDatabaseLockedException -> 0x0089, SQLiteException -> 0x00d6, all -> 0x0072 }
            r19 = 0
            r5[r19] = r3     // Catch:{ SQLiteFullException -> 0x00d8, SQLiteDatabaseLockedException -> 0x0089, SQLiteException -> 0x00d6, all -> 0x0072 }
            r25 = r0
            r26 = r5
            goto L_0x0109
        L_0x0105:
            r25 = 0
            r26 = 0
        L_0x0109:
            java.lang.String[] r0 = new java.lang.String[]{r14, r13, r12}     // Catch:{ SQLiteFullException -> 0x00d8, SQLiteDatabaseLockedException -> 0x0089, SQLiteException -> 0x00d6, all -> 0x0072 }
            B2.h r3 = r15.f1412u     // Catch:{ SQLiteFullException -> 0x00d8, SQLiteDatabaseLockedException -> 0x0089, SQLiteException -> 0x00d6, all -> 0x0072 }
            B2.G r5 = B2.H.f702c1     // Catch:{ SQLiteFullException -> 0x00d8, SQLiteDatabaseLockedException -> 0x0089, SQLiteException -> 0x00d6, all -> 0x0072 }
            r35 = r12
            r12 = 0
            boolean r3 = r3.B(r12, r5)     // Catch:{ SQLiteFullException -> 0x0140, SQLiteDatabaseLockedException -> 0x013c, SQLiteException -> 0x0137, all -> 0x0072 }
            r36 = 4
            r37 = 3
            r12 = 2
            if (r3 == 0) goto L_0x0145
            r3 = 5
            java.lang.String[] r0 = new java.lang.String[r3]     // Catch:{ SQLiteFullException -> 0x0140, SQLiteDatabaseLockedException -> 0x013c, SQLiteException -> 0x0137, all -> 0x0072 }
            r19 = 0
            r0[r19] = r14     // Catch:{ SQLiteFullException -> 0x0140, SQLiteDatabaseLockedException -> 0x013c, SQLiteException -> 0x0137, all -> 0x0072 }
            r31 = 1
            r0[r31] = r13     // Catch:{ SQLiteFullException -> 0x0140, SQLiteDatabaseLockedException -> 0x013c, SQLiteException -> 0x0137, all -> 0x0072 }
            r0[r12] = r35     // Catch:{ SQLiteFullException -> 0x0140, SQLiteDatabaseLockedException -> 0x013c, SQLiteException -> 0x0137, all -> 0x0072 }
            java.lang.String r21 = "app_version"
            r0[r37] = r21     // Catch:{ SQLiteFullException -> 0x0140, SQLiteDatabaseLockedException -> 0x013c, SQLiteException -> 0x0137, all -> 0x0072 }
            java.lang.String r21 = "app_version_int"
            r0[r36] = r21     // Catch:{ SQLiteFullException -> 0x0140, SQLiteDatabaseLockedException -> 0x013c, SQLiteException -> 0x0137, all -> 0x0072 }
        L_0x0134:
            r24 = r0
            goto L_0x0147
        L_0x0137:
            r0 = move-exception
            r25 = r4
            goto L_0x007e
        L_0x013c:
            r25 = r4
            goto L_0x008d
        L_0x0140:
            r0 = move-exception
            r25 = r4
            goto L_0x009d
        L_0x0145:
            r3 = 5
            goto L_0x0134
        L_0x0147:
            java.lang.String r23 = "messages"
            java.lang.String r29 = "rowid asc"
            java.lang.String r30 = java.lang.Integer.toString(r18)     // Catch:{ SQLiteFullException -> 0x0140, SQLiteDatabaseLockedException -> 0x013c, SQLiteException -> 0x0137, all -> 0x0072 }
            r27 = 0
            r28 = 0
            android.database.Cursor r3 = r22.query(r23, r24, r25, r26, r27, r28, r29, r30)     // Catch:{ SQLiteFullException -> 0x0140, SQLiteDatabaseLockedException -> 0x013c, SQLiteException -> 0x0137, all -> 0x0072 }
            r38 = r22
        L_0x0159:
            boolean r0 = r3.moveToNext()     // Catch:{ SQLiteFullException -> 0x03a6, SQLiteDatabaseLockedException -> 0x039c, SQLiteException -> 0x0391, all -> 0x0191 }
            B2.Z r12 = r15.f1414w
            if (r0 == 0) goto L_0x034b
            r23 = r13
            r13 = 0
            long r32 = r3.getLong(r13)     // Catch:{ SQLiteFullException -> 0x0341, SQLiteDatabaseLockedException -> 0x0338, SQLiteException -> 0x032e, all -> 0x0191 }
            r13 = 1
            int r0 = r3.getInt(r13)     // Catch:{ SQLiteFullException -> 0x0326, SQLiteDatabaseLockedException -> 0x031f, SQLiteException -> 0x0317, all -> 0x0191 }
            r24 = r14
            r13 = 2
            byte[] r14 = r3.getBlob(r13)     // Catch:{ SQLiteFullException -> 0x0305, SQLiteDatabaseLockedException -> 0x0300, SQLiteException -> 0x02fa, all -> 0x0191 }
            B2.h r13 = r15.f1412u     // Catch:{ SQLiteFullException -> 0x0311, SQLiteDatabaseLockedException -> 0x0300, SQLiteException -> 0x030b, all -> 0x0191 }
            r1 = 0
            boolean r13 = r13.B(r1, r5)     // Catch:{ SQLiteFullException -> 0x0305, SQLiteDatabaseLockedException -> 0x0300, SQLiteException -> 0x02fa, all -> 0x0191 }
            if (r13 == 0) goto L_0x01b5
            r1 = r37
            java.lang.String r13 = r3.getString(r1)     // Catch:{ SQLiteFullException -> 0x01ab, SQLiteDatabaseLockedException -> 0x01a2, SQLiteException -> 0x0198, all -> 0x0191 }
            r1 = r36
            long r25 = r3.getLong(r1)     // Catch:{ SQLiteFullException -> 0x01ab, SQLiteDatabaseLockedException -> 0x01a2, SQLiteException -> 0x0198, all -> 0x0191 }
            r1 = r3
            r61 = r25
            r25 = r4
            r3 = r61
            goto L_0x01bb
        L_0x0191:
            r0 = move-exception
            r26 = r3
        L_0x0194:
            r13 = r38
            goto L_0x038d
        L_0x0198:
            r0 = move-exception
            r26 = r3
            r25 = r4
        L_0x019d:
            r13 = r38
            r1 = 0
            goto L_0x03f0
        L_0x01a2:
            r26 = r3
            r25 = r4
        L_0x01a6:
            r13 = r38
            r1 = 0
            goto L_0x041d
        L_0x01ab:
            r0 = move-exception
            r26 = r3
            r25 = r4
        L_0x01b0:
            r13 = r38
            r1 = 0
            goto L_0x043c
        L_0x01b5:
            r1 = r3
            r25 = r4
            r3 = r16
            r13 = 0
        L_0x01bb:
            if (r0 != 0) goto L_0x0202
            r26 = r1
            android.os.Parcel r1 = android.os.Parcel.obtain()     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            int r0 = r14.length     // Catch:{ b -> 0x01ee }
            r27 = r5
            r5 = 0
            r1.unmarshall(r14, r5, r0)     // Catch:{ b -> 0x01f0 }
            r1.setDataPosition(r5)     // Catch:{ b -> 0x01f0 }
            android.os.Parcelable$Creator<B2.x> r0 = B2.C0081x.CREATOR     // Catch:{ b -> 0x01f0 }
            java.lang.Object r0 = r0.createFromParcel(r1)     // Catch:{ b -> 0x01f0 }
            B2.x r0 = (B2.C0081x) r0     // Catch:{ b -> 0x01f0 }
            r1.recycle()     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            if (r0 == 0) goto L_0x01e2
            B2.Q r1 = new B2.Q     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            r1.<init>(r0, r13, r3)     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            r6.add(r1)     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
        L_0x01e2:
            r1 = 0
        L_0x01e3:
            r3 = 3
            goto L_0x02e9
        L_0x01e6:
            r0 = move-exception
            goto L_0x0194
        L_0x01e8:
            r0 = move-exception
            goto L_0x019d
        L_0x01ea:
            r0 = move-exception
            goto L_0x01b0
        L_0x01ec:
            r0 = move-exception
            goto L_0x01fe
        L_0x01ee:
            r27 = r5
        L_0x01f0:
            B2.C0088z0.l(r12)     // Catch:{ all -> 0x01ec }
            B2.X r0 = r12.f910x     // Catch:{ all -> 0x01ec }
            java.lang.String r3 = "Failed to load event from local database"
            r0.f(r3)     // Catch:{ all -> 0x01ec }
            r1.recycle()     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            goto L_0x01e2
        L_0x01fe:
            r1.recycle()     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            throw r0     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
        L_0x0202:
            r26 = r1
            r27 = r5
            r1 = 1
            if (r0 != r1) goto L_0x0240
            android.os.Parcel r1 = android.os.Parcel.obtain()     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            int r0 = r14.length     // Catch:{ b -> 0x0223 }
            r5 = 0
            r1.unmarshall(r14, r5, r0)     // Catch:{ b -> 0x0223 }
            r1.setDataPosition(r5)     // Catch:{ b -> 0x0223 }
            android.os.Parcelable$Creator<B2.c2> r0 = B2.c2.CREATOR     // Catch:{ b -> 0x0223 }
            java.lang.Object r0 = r0.createFromParcel(r1)     // Catch:{ b -> 0x0223 }
            B2.c2 r0 = (B2.c2) r0     // Catch:{ b -> 0x0223 }
            r1.recycle()     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            goto L_0x0231
        L_0x0221:
            r0 = move-exception
            goto L_0x023c
        L_0x0223:
            B2.C0088z0.l(r12)     // Catch:{ all -> 0x0221 }
            B2.X r0 = r12.f910x     // Catch:{ all -> 0x0221 }
            java.lang.String r5 = "Failed to load user property from local database"
            r0.f(r5)     // Catch:{ all -> 0x0221 }
            r1.recycle()     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            r0 = 0
        L_0x0231:
            if (r0 == 0) goto L_0x01e2
            B2.Q r1 = new B2.Q     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            r1.<init>(r0, r13, r3)     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            r6.add(r1)     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            goto L_0x01e2
        L_0x023c:
            r1.recycle()     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            throw r0     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
        L_0x0240:
            r1 = 2
            if (r0 != r1) goto L_0x027b
            android.os.Parcel r5 = android.os.Parcel.obtain()     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            int r0 = r14.length     // Catch:{ b -> 0x025d }
            r1 = 0
            r5.unmarshall(r14, r1, r0)     // Catch:{ b -> 0x025d }
            r5.setDataPosition(r1)     // Catch:{ b -> 0x025d }
            android.os.Parcelable$Creator<B2.f> r0 = B2.C0028f.CREATOR     // Catch:{ b -> 0x025d }
            java.lang.Object r0 = r0.createFromParcel(r5)     // Catch:{ b -> 0x025d }
            B2.f r0 = (B2.C0028f) r0     // Catch:{ b -> 0x025d }
            r5.recycle()     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            goto L_0x026b
        L_0x025b:
            r0 = move-exception
            goto L_0x0277
        L_0x025d:
            B2.C0088z0.l(r12)     // Catch:{ all -> 0x025b }
            B2.X r0 = r12.f910x     // Catch:{ all -> 0x025b }
            java.lang.String r1 = "Failed to load conditional user property from local database"
            r0.f(r1)     // Catch:{ all -> 0x025b }
            r5.recycle()     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            r0 = 0
        L_0x026b:
            if (r0 == 0) goto L_0x01e2
            B2.Q r1 = new B2.Q     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            r1.<init>(r0, r13, r3)     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            r6.add(r1)     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            goto L_0x01e2
        L_0x0277:
            r5.recycle()     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
            throw r0     // Catch:{ SQLiteFullException -> 0x01ea, SQLiteDatabaseLockedException -> 0x01a6, SQLiteException -> 0x01e8, all -> 0x01e6 }
        L_0x027b:
            r1 = 4
            if (r0 != r1) goto L_0x02d0
            android.os.Parcel r5 = android.os.Parcel.obtain()     // Catch:{ SQLiteFullException -> 0x02cd, SQLiteDatabaseLockedException -> 0x02cb, SQLiteException -> 0x02c8, all -> 0x01e6 }
            int r0 = r14.length     // Catch:{ b -> 0x02a9, all -> 0x02a6 }
            r1 = 0
            r5.unmarshall(r14, r1, r0)     // Catch:{ b -> 0x02aa }
            r5.setDataPosition(r1)     // Catch:{ b -> 0x02aa }
            android.os.Parcelable$Creator<B2.w> r0 = B2.C0078w.CREATOR     // Catch:{ b -> 0x02aa }
            java.lang.Object r0 = r0.createFromParcel(r5)     // Catch:{ b -> 0x02aa }
            B2.w r0 = (B2.C0078w) r0     // Catch:{ b -> 0x02aa }
            r5.recycle()     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
            goto L_0x02b8
        L_0x0296:
            r0 = move-exception
        L_0x0297:
            r13 = r38
            goto L_0x03f0
        L_0x029b:
            r13 = r38
            goto L_0x041d
        L_0x029f:
            r0 = move-exception
        L_0x02a0:
            r13 = r38
            goto L_0x043c
        L_0x02a4:
            r0 = move-exception
            goto L_0x02c4
        L_0x02a6:
            r0 = move-exception
            r1 = 0
            goto L_0x02c4
        L_0x02a9:
            r1 = 0
        L_0x02aa:
            B2.C0088z0.l(r12)     // Catch:{ all -> 0x02a4 }
            B2.X r0 = r12.f910x     // Catch:{ all -> 0x02a4 }
            java.lang.String r12 = "Failed to load default event parameters from local database"
            r0.f(r12)     // Catch:{ all -> 0x02a4 }
            r5.recycle()     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
            r0 = 0
        L_0x02b8:
            if (r0 == 0) goto L_0x01e3
            B2.Q r5 = new B2.Q     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
            r5.<init>(r0, r13, r3)     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
            r6.add(r5)     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
            goto L_0x01e3
        L_0x02c4:
            r5.recycle()     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
            throw r0     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
        L_0x02c8:
            r0 = move-exception
        L_0x02c9:
            r1 = 0
            goto L_0x0297
        L_0x02cb:
            r1 = 0
            goto L_0x029b
        L_0x02cd:
            r0 = move-exception
        L_0x02ce:
            r1 = 0
            goto L_0x02a0
        L_0x02d0:
            r1 = 0
            r3 = 3
            if (r0 != r3) goto L_0x02df
            B2.C0088z0.l(r12)     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
            B2.X r0 = r12.f906F     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
            java.lang.String r4 = "Skipping app launch break"
            r0.f(r4)     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
            goto L_0x02e9
        L_0x02df:
            B2.C0088z0.l(r12)     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
            B2.X r0 = r12.f910x     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
            java.lang.String r4 = "Unknown record type in local database"
            r0.f(r4)     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
        L_0x02e9:
            r37 = r3
            r13 = r23
            r14 = r24
            r4 = r25
            r3 = r26
            r5 = r27
            r12 = 2
            r36 = 4
            goto L_0x0159
        L_0x02fa:
            r0 = move-exception
            r26 = r3
            r25 = r4
            goto L_0x02c9
        L_0x0300:
            r26 = r3
            r25 = r4
            goto L_0x02cb
        L_0x0305:
            r0 = move-exception
            r26 = r3
            r25 = r4
            goto L_0x02ce
        L_0x030b:
            r0 = move-exception
            r26 = r3
            r25 = r4
            goto L_0x02c9
        L_0x0311:
            r0 = move-exception
            r26 = r3
            r25 = r4
            goto L_0x02ce
        L_0x0317:
            r0 = move-exception
            r26 = r3
            r25 = r4
            r24 = r14
            goto L_0x02c9
        L_0x031f:
            r26 = r3
            r25 = r4
            r24 = r14
            goto L_0x02cb
        L_0x0326:
            r0 = move-exception
            r26 = r3
            r25 = r4
            r24 = r14
            goto L_0x02ce
        L_0x032e:
            r0 = move-exception
            r26 = r3
            r25 = r4
            r1 = r13
            r24 = r14
            goto L_0x0297
        L_0x0338:
            r26 = r3
            r25 = r4
            r1 = r13
            r24 = r14
            goto L_0x029b
        L_0x0341:
            r0 = move-exception
            r26 = r3
            r25 = r4
            r1 = r13
            r24 = r14
            goto L_0x02a0
        L_0x034b:
            r26 = r3
            r25 = r4
            r23 = r13
            r24 = r14
            r1 = 0
            java.lang.String r0 = "messages"
            java.lang.String r3 = "rowid <= ?"
            java.lang.String r4 = java.lang.Long.toString(r32)     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch:{ SQLiteFullException -> 0x029f, SQLiteDatabaseLockedException -> 0x029b, SQLiteException -> 0x0296, all -> 0x01e6 }
            r13 = r38
            int r0 = r13.delete(r0, r3, r4)     // Catch:{ SQLiteFullException -> 0x037c, SQLiteDatabaseLockedException -> 0x041d, SQLiteException -> 0x0379 }
            int r3 = r6.size()     // Catch:{ SQLiteFullException -> 0x037c, SQLiteDatabaseLockedException -> 0x041d, SQLiteException -> 0x0379 }
            if (r0 >= r3) goto L_0x037f
            B2.C0088z0.l(r12)     // Catch:{ SQLiteFullException -> 0x037c, SQLiteDatabaseLockedException -> 0x041d, SQLiteException -> 0x0379 }
            B2.X r0 = r12.f910x     // Catch:{ SQLiteFullException -> 0x037c, SQLiteDatabaseLockedException -> 0x041d, SQLiteException -> 0x0379 }
            java.lang.String r3 = "Fewer entries removed from local database than expected"
            r0.f(r3)     // Catch:{ SQLiteFullException -> 0x037c, SQLiteDatabaseLockedException -> 0x041d, SQLiteException -> 0x0379 }
            goto L_0x037f
        L_0x0377:
            r0 = move-exception
            goto L_0x038d
        L_0x0379:
            r0 = move-exception
            goto L_0x03f0
        L_0x037c:
            r0 = move-exception
            goto L_0x043c
        L_0x037f:
            r13.setTransactionSuccessful()     // Catch:{ SQLiteFullException -> 0x037c, SQLiteDatabaseLockedException -> 0x041d, SQLiteException -> 0x0379 }
            r13.endTransaction()     // Catch:{ SQLiteFullException -> 0x037c, SQLiteDatabaseLockedException -> 0x041d, SQLiteException -> 0x0379 }
            r26.close()
            r13.close()
            goto L_0x047f
        L_0x038d:
            r15 = r26
            goto L_0x045e
        L_0x0391:
            r0 = move-exception
            r26 = r3
            r25 = r4
            r23 = r13
            r24 = r14
            goto L_0x019d
        L_0x039c:
            r26 = r3
            r25 = r4
            r23 = r13
            r24 = r14
            goto L_0x01a6
        L_0x03a6:
            r0 = move-exception
            r26 = r3
            r25 = r4
            r23 = r13
            r24 = r14
            goto L_0x01b0
        L_0x03b1:
            r0 = move-exception
            r34 = r3
            goto L_0x00db
        L_0x03b6:
            r0 = move-exception
            r34 = r3
            r25 = r4
            r35 = r12
            r23 = r13
            r24 = r14
            r13 = r22
            r1 = 0
            r5 = 0
        L_0x03c5:
            if (r5 == 0) goto L_0x03d1
            r5.close()     // Catch:{ SQLiteFullException -> 0x03cf, SQLiteDatabaseLockedException -> 0x03d8, SQLiteException -> 0x03cd, all -> 0x03cb }
            goto L_0x03d1
        L_0x03cb:
            r0 = move-exception
            goto L_0x03d2
        L_0x03cd:
            r0 = move-exception
            goto L_0x03d5
        L_0x03cf:
            r0 = move-exception
            goto L_0x03db
        L_0x03d1:
            throw r0     // Catch:{ SQLiteFullException -> 0x03cf, SQLiteDatabaseLockedException -> 0x03d8, SQLiteException -> 0x03cd, all -> 0x03cb }
        L_0x03d2:
            r15 = 0
            goto L_0x045e
        L_0x03d5:
            r26 = 0
            goto L_0x03f0
        L_0x03d8:
            r26 = 0
            goto L_0x041d
        L_0x03db:
            r26 = 0
            goto L_0x043c
        L_0x03df:
            r0 = move-exception
            r13 = 0
            goto L_0x03d2
        L_0x03e2:
            r0 = move-exception
            r34 = r3
            r25 = r4
            r35 = r12
            r23 = r13
            r24 = r14
            r1 = 0
            r13 = 0
            goto L_0x03d5
        L_0x03f0:
            if (r13 == 0) goto L_0x03fb
            boolean r3 = r13.inTransaction()     // Catch:{ all -> 0x0377 }
            if (r3 == 0) goto L_0x03fb
            r13.endTransaction()     // Catch:{ all -> 0x0377 }
        L_0x03fb:
            B2.Z r3 = r15.f1414w     // Catch:{ all -> 0x0377 }
            B2.C0088z0.l(r3)     // Catch:{ all -> 0x0377 }
            B2.X r3 = r3.f910x     // Catch:{ all -> 0x0377 }
            r3.g(r11, r0)     // Catch:{ all -> 0x0377 }
            r3 = 1
            r10.f845v = r3     // Catch:{ all -> 0x0377 }
            if (r26 == 0) goto L_0x040d
            r26.close()
        L_0x040d:
            if (r13 == 0) goto L_0x0451
            goto L_0x042a
        L_0x0410:
            r34 = r3
            r25 = r4
            r35 = r12
            r23 = r13
            r24 = r14
            r1 = 0
            r13 = 0
            goto L_0x03d8
        L_0x041d:
            long r3 = (long) r8
            android.os.SystemClock.sleep(r3)     // Catch:{ all -> 0x0377 }
            int r8 = r8 + 20
            if (r26 == 0) goto L_0x0428
            r26.close()
        L_0x0428:
            if (r13 == 0) goto L_0x0451
        L_0x042a:
            r13.close()
            goto L_0x0451
        L_0x042e:
            r0 = move-exception
            r34 = r3
            r25 = r4
            r35 = r12
            r23 = r13
            r24 = r14
            r1 = 0
            r13 = 0
            goto L_0x03db
        L_0x043c:
            B2.Z r3 = r15.f1414w     // Catch:{ all -> 0x0377 }
            B2.C0088z0.l(r3)     // Catch:{ all -> 0x0377 }
            B2.X r3 = r3.f910x     // Catch:{ all -> 0x0377 }
            r3.g(r11, r0)     // Catch:{ all -> 0x0377 }
            r3 = 1
            r10.f845v = r3     // Catch:{ all -> 0x0377 }
            if (r26 == 0) goto L_0x044e
            r26.close()
        L_0x044e:
            if (r13 == 0) goto L_0x0451
            goto L_0x042a
        L_0x0451:
            int r3 = r34 + 1
            r13 = r23
            r14 = r24
            r4 = r25
            r12 = r35
            r5 = 5
            goto L_0x0064
        L_0x045e:
            if (r15 == 0) goto L_0x0463
            r15.close()
        L_0x0463:
            if (r13 == 0) goto L_0x0468
            r13.close()
        L_0x0468:
            throw r0
        L_0x0469:
            r25 = r4
            r1 = 0
            B2.Z r0 = r15.f1414w
            B2.C0088z0.l(r0)
            java.lang.String r3 = "Failed to read events from database in reasonable time"
            B2.X r0 = r0.f902A
            r0.f(r3)
            goto L_0x0042
        L_0x047a:
            r25 = r4
            r20 = r8
            r1 = 0
        L_0x047f:
            if (r6 == 0) goto L_0x048a
            r9.addAll(r6)
            int r0 = r6.size()
            r3 = r0
            goto L_0x048b
        L_0x048a:
            r3 = r1
        L_0x048b:
            r4 = r18
            if (r2 == 0) goto L_0x049d
            if (r3 >= r4) goto L_0x049d
            java.lang.String r0 = r7.f1144t
            B2.Q r5 = new B2.Q
            long r10 = r7.f1123A
            r5.<init>(r2, r0, r10)
            r9.add(r5)
        L_0x049d:
            B2.G r0 = B2.H.O0
            r5 = r25
            B2.h r6 = r5.f1412u
            r12 = 0
            boolean r8 = r6.B(r12, r0)
            int r10 = r9.size()
            r0 = r7
            r7 = r1
        L_0x04ae:
            if (r7 >= r10) goto L_0x0676
            java.lang.Object r11 = r9.get(r7)
            B2.Q r11 = (B2.Q) r11
            j2.a r13 = r11.f822a
            B2.G r14 = B2.H.f702c1
            boolean r15 = r6.B(r12, r14)
            if (r15 == 0) goto L_0x054a
            java.lang.String r12 = r11.f823b
            boolean r15 = android.text.TextUtils.isEmpty(r12)
            if (r15 != 0) goto L_0x054a
            java.lang.String r15 = r0.f1142r
            B2.h2 r21 = new B2.h2
            long r1 = r0.U
            int r4 = r0.f1141V
            r58 = r1
            java.lang.String r1 = r0.f1143s
            r23 = r1
            long r1 = r11.f824c
            java.lang.String r11 = r0.f1145u
            r25 = r1
            long r1 = r0.f1146v
            r28 = r1
            long r1 = r0.f1147w
            r30 = r1
            java.lang.String r1 = r0.f1148x
            boolean r2 = r0.f1149y
            r32 = r1
            boolean r1 = r0.f1150z
            r34 = r1
            java.lang.String r1 = r0.f1124B
            r35 = r1
            r33 = r2
            long r1 = r0.f1125C
            r36 = r1
            int r1 = r0.f1126D
            boolean r2 = r0.E
            r38 = r1
            boolean r1 = r0.f1127F
            r40 = r1
            java.lang.Boolean r1 = r0.f1128G
            r41 = r1
            r39 = r2
            long r1 = r0.f1129H
            r42 = r1
            java.util.List r1 = r0.I
            java.lang.String r2 = r0.f1130J
            r44 = r1
            java.lang.String r1 = r0.f1131K
            r46 = r1
            java.lang.String r1 = r0.f1132L
            r47 = r1
            boolean r1 = r0.f1133M
            r48 = r1
            r45 = r2
            long r1 = r0.f1134N
            r49 = r1
            int r1 = r0.f1135O
            java.lang.String r2 = r0.f1136P
            r51 = r1
            int r1 = r0.f1137Q
            r53 = r1
            r52 = r2
            long r1 = r0.f1138R
            r54 = r1
            java.lang.String r1 = r0.f1139S
            java.lang.String r0 = r0.f1140T
            r57 = r0
            r56 = r1
            r60 = r4
            r27 = r11
            r24 = r12
            r22 = r15
            r21.<init>((java.lang.String) r22, (java.lang.String) r23, (java.lang.String) r24, (long) r25, (java.lang.String) r27, (long) r28, (long) r30, (java.lang.String) r32, (boolean) r33, (boolean) r34, (java.lang.String) r35, (long) r36, (int) r38, (boolean) r39, (boolean) r40, (java.lang.Boolean) r41, (long) r42, (java.util.List) r44, (java.lang.String) r45, (java.lang.String) r46, (java.lang.String) r47, (boolean) r48, (long) r49, (int) r51, (java.lang.String) r52, (int) r53, (long) r54, (java.lang.String) r56, (java.lang.String) r57, (long) r58, (int) r60)
            r1 = r21
            goto L_0x054b
        L_0x054a:
            r1 = r0
        L_0x054b:
            boolean r0 = r13 instanceof B2.C0081x
            B2.Z r2 = r5.f1414w
            if (r0 == 0) goto L_0x060c
            android.content.Context r4 = r5.f1409r
            m2.a r11 = r5.f1392B
            if (r8 == 0) goto L_0x0583
            r11.getClass()     // Catch:{ RemoteException -> 0x0577 }
            long r14 = java.lang.System.currentTimeMillis()     // Catch:{ RemoteException -> 0x0577 }
            r11.getClass()     // Catch:{ RemoteException -> 0x056a }
            long r21 = android.os.SystemClock.elapsedRealtime()     // Catch:{ RemoteException -> 0x056a }
            r24 = r14
            r14 = r21
            goto L_0x0587
        L_0x056a:
            r0 = move-exception
            r12 = r64
            r29 = r7
            r28 = r8
            r24 = r14
            r14 = r16
            goto L_0x05d7
        L_0x0577:
            r0 = move-exception
            r12 = r64
            r29 = r7
            r28 = r8
            r14 = r16
            r24 = r14
            goto L_0x05d7
        L_0x0583:
            r14 = r16
            r24 = r14
        L_0x0587:
            B2.x r13 = (B2.C0081x) r13     // Catch:{ RemoteException -> 0x05d3 }
            r12 = r64
            r12.f2(r13, r1)     // Catch:{ RemoteException -> 0x05c8 }
            if (r8 == 0) goto L_0x05ce
            B2.C0088z0.l(r2)     // Catch:{ RemoteException -> 0x05c8 }
            B2.X r0 = r2.f906F     // Catch:{ RemoteException -> 0x05c8 }
            java.lang.String r13 = "Logging telemetry for logEvent from database"
            r0.f(r13)     // Catch:{ RemoteException -> 0x05c8 }
            s2.e r0 = s2.e.f21358w     // Catch:{ RemoteException -> 0x05c8 }
            if (r0 != 0) goto L_0x05a5
            s2.e r0 = new s2.e     // Catch:{ RemoteException -> 0x05c8 }
            r0.<init>((android.content.Context) r4, (B2.C0088z0) r5)     // Catch:{ RemoteException -> 0x05c8 }
            s2.e.f21358w = r0     // Catch:{ RemoteException -> 0x05c8 }
        L_0x05a5:
            s2.e r21 = s2.e.f21358w     // Catch:{ RemoteException -> 0x05c8 }
            r11.getClass()     // Catch:{ RemoteException -> 0x05c8 }
            long r26 = java.lang.System.currentTimeMillis()     // Catch:{ RemoteException -> 0x05c8 }
            r11.getClass()     // Catch:{ RemoteException -> 0x05c8 }
            long r22 = android.os.SystemClock.elapsedRealtime()     // Catch:{ RemoteException -> 0x05c8 }
            r29 = r7
            r28 = r8
            long r7 = r22 - r14
            int r0 = (int) r7
            r22 = 0
            r23 = r0
            r21.r0(r22, r23, r24, r26)     // Catch:{ RemoteException -> 0x05c6 }
        L_0x05c3:
            r4 = 0
            goto L_0x0669
        L_0x05c6:
            r0 = move-exception
            goto L_0x05d7
        L_0x05c8:
            r0 = move-exception
        L_0x05c9:
            r29 = r7
            r28 = r8
            goto L_0x05d7
        L_0x05ce:
            r29 = r7
            r28 = r8
            goto L_0x05c3
        L_0x05d3:
            r0 = move-exception
            r12 = r64
            goto L_0x05c9
        L_0x05d7:
            B2.C0088z0.l(r2)
            java.lang.String r7 = "Failed to send event to the service"
            B2.X r2 = r2.f910x
            r2.g(r7, r0)
            if (r28 == 0) goto L_0x05c3
            int r0 = (r24 > r16 ? 1 : (r24 == r16 ? 0 : -1))
            if (r0 == 0) goto L_0x05c3
            s2.e r0 = s2.e.f21358w
            if (r0 != 0) goto L_0x05f2
            s2.e r0 = new s2.e
            r0.<init>((android.content.Context) r4, (B2.C0088z0) r5)
            s2.e.f21358w = r0
        L_0x05f2:
            s2.e r21 = s2.e.f21358w
            r11.getClass()
            long r26 = java.lang.System.currentTimeMillis()
            r11.getClass()
            long r7 = android.os.SystemClock.elapsedRealtime()
            long r7 = r7 - r14
            int r0 = (int) r7
            r22 = 13
            r23 = r0
            r21.r0(r22, r23, r24, r26)
            goto L_0x05c3
        L_0x060c:
            r12 = r64
            r29 = r7
            r28 = r8
            boolean r0 = r13 instanceof B2.c2
            if (r0 == 0) goto L_0x0628
            B2.c2 r13 = (B2.c2) r13     // Catch:{ RemoteException -> 0x061c }
            r12.w2(r13, r1)     // Catch:{ RemoteException -> 0x061c }
            goto L_0x05c3
        L_0x061c:
            r0 = move-exception
            B2.C0088z0.l(r2)
            java.lang.String r4 = "Failed to send user property to the service"
            B2.X r2 = r2.f910x
            r2.g(r4, r0)
            goto L_0x05c3
        L_0x0628:
            boolean r0 = r13 instanceof B2.C0028f
            if (r0 == 0) goto L_0x063e
            B2.f r13 = (B2.C0028f) r13     // Catch:{ RemoteException -> 0x0632 }
            r12.n2(r13, r1)     // Catch:{ RemoteException -> 0x0632 }
            goto L_0x05c3
        L_0x0632:
            r0 = move-exception
            B2.C0088z0.l(r2)
            java.lang.String r4 = "Failed to send conditional user property to the service"
            B2.X r2 = r2.f910x
            r2.g(r4, r0)
            goto L_0x05c3
        L_0x063e:
            r4 = 0
            boolean r0 = r6.B(r4, r14)
            if (r0 == 0) goto L_0x065f
            boolean r0 = r13 instanceof B2.C0078w
            if (r0 == 0) goto L_0x065f
            B2.w r13 = (B2.C0078w) r13     // Catch:{ RemoteException -> 0x0653 }
            android.os.Bundle r0 = r13.g()     // Catch:{ RemoteException -> 0x0653 }
            r12.E3(r1, r0)     // Catch:{ RemoteException -> 0x0653 }
            goto L_0x0669
        L_0x0653:
            r0 = move-exception
            B2.C0088z0.l(r2)
            java.lang.String r7 = "Failed to send default event parameters to the service"
            B2.X r2 = r2.f910x
            r2.g(r7, r0)
            goto L_0x0669
        L_0x065f:
            B2.C0088z0.l(r2)
            java.lang.String r0 = "Discarding data. Unrecognized parcel type."
            B2.X r2 = r2.f910x
            r2.f(r0)
        L_0x0669:
            int r7 = r29 + 1
            r2 = r65
            r0 = r1
            r12 = r4
            r8 = r28
            r1 = 0
            r4 = 100
            goto L_0x04ae
        L_0x0676:
            r12 = r64
            int r8 = r20 + 1
            r2 = r65
            r7 = r0
            r0 = r3
            r4 = r5
            r6 = 100
            r3 = r63
            goto L_0x001b
        L_0x0685:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C1.J(B2.K, j2.a, B2.h2):void");
    }

    public final void K(C0028f fVar) {
        boolean z3;
        r();
        s();
        C0088z0 z0Var = (C0088z0) this.f768s;
        z0Var.getClass();
        S n6 = z0Var.n();
        C0088z0 z0Var2 = (C0088z0) n6.f768s;
        C0088z0.j(z0Var2.f1417z);
        byte[] U = f2.U(fVar);
        if (U.length > 131072) {
            Z z6 = z0Var2.f1414w;
            C0088z0.l(z6);
            z6.f911y.f("Conditional user property too long for local database. Sending directly to service");
            z3 = false;
        } else {
            z3 = n6.y(2, U);
        }
        F(new C0080w1(this, H(true), z3, new C0028f(fVar)));
    }

    public final boolean u() {
        return false;
    }

    public final void v(AtomicReference atomicReference) {
        r();
        s();
        F(new D0(this, atomicReference, H(false)));
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0056  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w(android.os.Bundle r8) {
        /*
            r7 = this;
            r7.r()
            r7.s()
            B2.w r4 = new B2.w
            r4.<init>(r8)
            r7.D()
            java.lang.Object r0 = r7.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.h r1 = r0.f1412u
            r2 = 0
            B2.G r3 = B2.H.f702c1
            boolean r1 = r1.B(r2, r3)
            r2 = 0
            if (r1 == 0) goto L_0x0059
            B2.S r0 = r0.n()
            java.lang.Object r1 = r0.f768s
            B2.z0 r1 = (B2.C0088z0) r1
            B2.f2 r3 = r1.f1417z
            B2.C0088z0.j(r3)
            byte[] r3 = B2.f2.U(r4)
            B2.Z r1 = r1.f1414w
            if (r3 != 0) goto L_0x003f
            B2.C0088z0.l(r1)
            java.lang.String r0 = "Null default event parameters; not writing to database"
            B2.X r1 = r1.f911y
            r1.f(r0)
        L_0x003d:
            r0 = r2
            goto L_0x0054
        L_0x003f:
            int r5 = r3.length
            r6 = 131072(0x20000, float:1.83671E-40)
            if (r5 <= r6) goto L_0x004f
            B2.C0088z0.l(r1)
            java.lang.String r0 = "Default event parameters too long for local database. Sending directly to service"
            B2.X r1 = r1.f911y
            r1.f(r0)
            goto L_0x003d
        L_0x004f:
            r1 = 4
            boolean r0 = r0.y(r1, r3)
        L_0x0054:
            if (r0 == 0) goto L_0x0059
            r0 = 1
            r3 = r0
            goto L_0x005a
        L_0x0059:
            r3 = r2
        L_0x005a:
            B2.h2 r2 = r7.H(r2)
            B2.Y0 r0 = new B2.Y0
            r1 = r7
            r5 = r8
            r0.<init>((B2.C1) r1, (B2.h2) r2, (boolean) r3, (B2.C0078w) r4, (android.os.Bundle) r5)
            r7.F(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C1.w(android.os.Bundle):void");
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [i2.e, B2.U] */
    public final void x() {
        r();
        s();
        if (!I()) {
            if (!y()) {
                C0088z0 z0Var = (C0088z0) this.f768s;
                if (!z0Var.f1412u.u()) {
                    List<ResolveInfo> queryIntentServices = z0Var.f1409r.getPackageManager().queryIntentServices(new Intent().setClassName(z0Var.f1409r, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        Z z3 = z0Var.f1414w;
                        C0088z0.l(z3);
                        z3.f910x.f("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
                        return;
                    }
                    Intent intent = new Intent("com.google.android.gms.measurement.START");
                    intent.setComponent(new ComponentName(z0Var.f1409r, "com.google.android.gms.measurement.AppMeasurementService"));
                    B1 b12 = this.f588u;
                    C1 c12 = b12.f567t;
                    c12.r();
                    Context context = ((C0088z0) c12.f768s).f1409r;
                    C2388a b6 = C2388a.b();
                    synchronized (b12) {
                        try {
                            if (b12.f565r) {
                                Z z6 = ((C0088z0) b12.f567t.f768s).f1414w;
                                C0088z0.l(z6);
                                z6.f906F.f("Connection attempt already in progress");
                                return;
                            }
                            C1 c13 = b12.f567t;
                            Z z7 = ((C0088z0) c13.f768s).f1414w;
                            C0088z0.l(z7);
                            z7.f906F.f("Using local app measurement service");
                            b12.f565r = true;
                            b6.a(context, intent, c13.f588u, 129);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                B1 b13 = this.f588u;
                C1 c14 = b13.f567t;
                c14.r();
                Context context2 = ((C0088z0) c14.f768s).f1409r;
                synchronized (b13) {
                    try {
                        if (b13.f565r) {
                            Z z8 = ((C0088z0) b13.f567t.f768s).f1414w;
                            C0088z0.l(z8);
                            z8.f906F.f("Connection attempt already in progress");
                        } else if (b13.f566s == null || (!b13.f566s.g() && !b13.f566s.a())) {
                            b13.f566s = new C2341e(93, context2, Looper.getMainLooper(), b13, b13);
                            Z z9 = ((C0088z0) b13.f567t.f768s).f1414w;
                            C0088z0.l(z9);
                            z9.f906F.f("Connecting to remote service");
                            b13.f565r = true;
                            y.h(b13.f566s);
                            b13.f566s.n();
                        } else {
                            Z z10 = ((C0088z0) b13.f567t.f768s).f1414w;
                            C0088z0.l(z10);
                            z10.f906F.f("Already awaiting connection attempt");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0114  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean y() {
        /*
            r9 = this;
            r9.r()
            r9.s()
            java.lang.Boolean r0 = r9.f590w
            if (r0 != 0) goto L_0x0133
            r9.r()
            r9.s()
            java.lang.Object r0 = r9.f768s
            B2.z0 r0 = (B2.C0088z0) r0
            B2.l0 r1 = r0.f1413v
            B2.C0088z0.j(r1)
            r1.r()
            android.content.SharedPreferences r2 = r1.v()
            java.lang.String r3 = "use_service"
            boolean r2 = r2.contains(r3)
            r4 = 0
            if (r2 != 0) goto L_0x002b
            r1 = 0
            goto L_0x0037
        L_0x002b:
            android.content.SharedPreferences r1 = r1.v()
            boolean r1 = r1.getBoolean(r3, r4)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
        L_0x0037:
            r2 = 1
            if (r1 == 0) goto L_0x0042
            boolean r5 = r1.booleanValue()
            if (r5 == 0) goto L_0x0042
            goto L_0x012d
        L_0x0042:
            java.lang.Object r5 = r9.f768s
            B2.z0 r5 = (B2.C0088z0) r5
            B2.P r5 = r5.q()
            r5.s()
            int r5 = r5.E
            if (r5 != r2) goto L_0x0054
        L_0x0051:
            r4 = r2
            goto L_0x00fd
        L_0x0054:
            B2.Z r5 = r0.f1414w
            B2.C0088z0.l(r5)
            B2.X r5 = r5.f906F
            java.lang.String r6 = "Checking service availability"
            r5.f(r6)
            B2.f2 r5 = r0.f1417z
            B2.C0088z0.j(r5)
            f2.f r6 = f2.f.f19415b
            java.lang.Object r5 = r5.f768s
            B2.z0 r5 = (B2.C0088z0) r5
            android.content.Context r5 = r5.f1409r
            r7 = 12451000(0xbdfcb8, float:1.7447567E-38)
            int r5 = r6.c(r5, r7)
            if (r5 == 0) goto L_0x00ef
            if (r5 == r2) goto L_0x00e2
            r6 = 2
            if (r5 == r6) goto L_0x00c0
            r1 = 3
            if (r5 == r1) goto L_0x00b3
            r1 = 9
            if (r5 == r1) goto L_0x00a6
            r1 = 18
            if (r5 == r1) goto L_0x0099
            B2.Z r1 = r0.f1414w
            B2.C0088z0.l(r1)
            B2.X r1 = r1.f902A
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            java.lang.String r5 = "Unexpected service status"
            r1.g(r5, r2)
        L_0x0096:
            r2 = r4
            goto L_0x00fd
        L_0x0099:
            B2.Z r1 = r0.f1414w
            B2.C0088z0.l(r1)
            B2.X r1 = r1.f902A
            java.lang.String r4 = "Service updating"
            r1.f(r4)
            goto L_0x0051
        L_0x00a6:
            B2.Z r1 = r0.f1414w
            B2.C0088z0.l(r1)
            B2.X r1 = r1.f902A
            java.lang.String r2 = "Service invalid"
            r1.f(r2)
            goto L_0x0096
        L_0x00b3:
            B2.Z r1 = r0.f1414w
            B2.C0088z0.l(r1)
            B2.X r1 = r1.f902A
            java.lang.String r2 = "Service disabled"
            r1.f(r2)
            goto L_0x0096
        L_0x00c0:
            B2.Z r5 = r0.f1414w
            B2.C0088z0.l(r5)
            B2.X r5 = r5.E
            java.lang.String r6 = "Service container out of date"
            r5.f(r6)
            B2.f2 r5 = r0.f1417z
            B2.C0088z0.j(r5)
            int r5 = r5.W()
            r6 = 17443(0x4423, float:2.4443E-41)
            if (r5 >= r6) goto L_0x00da
            goto L_0x00fd
        L_0x00da:
            if (r1 != 0) goto L_0x00dd
            goto L_0x00de
        L_0x00dd:
            r2 = r4
        L_0x00de:
            r8 = r4
            r4 = r2
            r2 = r8
            goto L_0x00fd
        L_0x00e2:
            B2.Z r1 = r0.f1414w
            B2.C0088z0.l(r1)
            B2.X r1 = r1.f906F
            java.lang.String r5 = "Service missing"
            r1.f(r5)
            goto L_0x00fd
        L_0x00ef:
            B2.Z r1 = r0.f1414w
            B2.C0088z0.l(r1)
            B2.X r1 = r1.f906F
            java.lang.String r4 = "Service available"
            r1.f(r4)
            goto L_0x0051
        L_0x00fd:
            if (r4 != 0) goto L_0x0114
            B2.h r1 = r0.f1412u
            boolean r1 = r1.u()
            if (r1 == 0) goto L_0x0114
            B2.Z r0 = r0.f1414w
            B2.C0088z0.l(r0)
            B2.X r0 = r0.f910x
            java.lang.String r1 = "No way to upload. Consider using the full version of Analytics"
            r0.f(r1)
            goto L_0x012c
        L_0x0114:
            if (r2 == 0) goto L_0x012c
            B2.l0 r0 = r0.f1413v
            B2.C0088z0.j(r0)
            r0.r()
            android.content.SharedPreferences r0 = r0.v()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r0.putBoolean(r3, r4)
            r0.apply()
        L_0x012c:
            r2 = r4
        L_0x012d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r9.f590w = r0
        L_0x0133:
            java.lang.Boolean r0 = r9.f590w
            boolean r0 = r0.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C1.y():boolean");
    }

    public final void z() {
        r();
        s();
        B1 b12 = this.f588u;
        if (b12.f566s != null && (b12.f566s.a() || b12.f566s.g())) {
            b12.f566s.l();
        }
        b12.f566s = null;
        try {
            C2388a.b().c(((C0088z0) this.f768s).f1409r, b12);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f589v = null;
    }
}
