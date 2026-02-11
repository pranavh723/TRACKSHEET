package com.google.android.gms.internal.measurement;

import Y0.V;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import x3.u0;

/* renamed from: com.google.android.gms.internal.measurement.t  reason: case insensitive filesystem */
public final class C2112t {

    /* renamed from: a  reason: collision with root package name */
    public final Object f18528a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f18529b;

    public /* synthetic */ C2112t(Object obj, Object obj2) {
        this.f18528a = obj;
        this.f18529b = obj2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0097, code lost:
        return r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r8 = com.google.android.gms.internal.measurement.D1.f18116a;
        r7 = r0.acquireUnstableContentProviderClient(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x009f, code lost:
        if (r7 == null) goto L_0x010a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r5 = r7.query(r8, (java.lang.String[]) null, (java.lang.String) null, new java.lang.String[]{r1}, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00ac, code lost:
        if (r5 == null) goto L_0x00eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00b2, code lost:
        if (r5.moveToFirst() == false) goto L_0x00c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00b4, code lost:
        r0 = r5.getString(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        r7.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00bf, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00c1, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00c3, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c4, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:?, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        r7.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00cc, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00cd, code lost:
        if (r0 == null) goto L_0x00d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00d3, code lost:
        if (r0.equals((java.lang.Object) null) == false) goto L_0x00d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00d5, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00d6, code lost:
        monitor-enter(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00d9, code lost:
        if (r3 != r2.f20651x) goto L_0x00e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00db, code lost:
        ((java.util.HashMap) r2.f20646s).put(r1, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00e3, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00e5, code lost:
        monitor-exit(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00e6, code lost:
        if (r0 == null) goto L_0x0112;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00e8, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00ea, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00f2, code lost:
        throw new java.lang.Exception("ContentProvider query returned null cursor");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00f3, code lost:
        if (r5 != null) goto L_0x00f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:?, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00f9, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0105, code lost:
        throw new java.lang.Exception("ContentProvider query failed", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:?, code lost:
        r7.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0109, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0111, code lost:
        throw new java.lang.Exception("Unable to acquire ContentProviderClient");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a() {
        /*
            r13 = this;
            java.lang.Object r0 = r13.f18528a
            com.google.android.gms.internal.measurement.L1 r0 = (com.google.android.gms.internal.measurement.L1) r0
            java.lang.Object r1 = r13.f18529b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f18173s
            android.content.Context r0 = (android.content.Context) r0
            r0.getClass()
            android.content.ContentResolver r0 = r0.getContentResolver()
            n.Q0 r2 = com.google.android.gms.internal.measurement.C1.f18104a
            if (r0 == 0) goto L_0x0115
            monitor-enter(r2)
            java.lang.Object r3 = r2.f20646s     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x0044 }
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0047
            java.lang.Object r3 = r2.f20645r     // Catch:{ all -> 0x0044 }
            java.util.concurrent.atomic.AtomicBoolean r3 = (java.util.concurrent.atomic.AtomicBoolean) r3     // Catch:{ all -> 0x0044 }
            r3.set(r5)     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = new java.util.HashMap     // Catch:{ all -> 0x0044 }
            r5 = 16
            r6 = 1065353216(0x3f800000, float:1.0)
            r3.<init>(r5, r6)     // Catch:{ all -> 0x0044 }
            r2.f20646s = r3     // Catch:{ all -> 0x0044 }
            java.lang.Object r3 = new java.lang.Object     // Catch:{ all -> 0x0044 }
            r3.<init>()     // Catch:{ all -> 0x0044 }
            r2.f20651x = r3     // Catch:{ all -> 0x0044 }
            android.net.Uri r3 = com.google.android.gms.internal.measurement.D1.f18116a     // Catch:{ all -> 0x0044 }
            R.a r5 = new R.a     // Catch:{ all -> 0x0044 }
            r5.<init>((n.Q0) r2)     // Catch:{ all -> 0x0044 }
            r0.registerContentObserver(r3, r4, r5)     // Catch:{ all -> 0x0044 }
            goto L_0x007b
        L_0x0044:
            r0 = move-exception
            goto L_0x0113
        L_0x0047:
            java.lang.Object r3 = r2.f20645r     // Catch:{ all -> 0x0044 }
            java.util.concurrent.atomic.AtomicBoolean r3 = (java.util.concurrent.atomic.AtomicBoolean) r3     // Catch:{ all -> 0x0044 }
            boolean r3 = r3.getAndSet(r5)     // Catch:{ all -> 0x0044 }
            if (r3 == 0) goto L_0x007b
            java.lang.Object r3 = r2.f20646s     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x0044 }
            r3.clear()     // Catch:{ all -> 0x0044 }
            java.lang.Object r3 = r2.f20647t     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x0044 }
            r3.clear()     // Catch:{ all -> 0x0044 }
            java.lang.Object r3 = r2.f20648u     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x0044 }
            r3.clear()     // Catch:{ all -> 0x0044 }
            java.lang.Object r3 = r2.f20649v     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x0044 }
            r3.clear()     // Catch:{ all -> 0x0044 }
            java.lang.Object r3 = r2.f20650w     // Catch:{ all -> 0x0044 }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x0044 }
            r3.clear()     // Catch:{ all -> 0x0044 }
            java.lang.Object r3 = new java.lang.Object     // Catch:{ all -> 0x0044 }
            r3.<init>()     // Catch:{ all -> 0x0044 }
            r2.f20651x = r3     // Catch:{ all -> 0x0044 }
        L_0x007b:
            java.lang.Object r3 = r2.f20651x     // Catch:{ all -> 0x0044 }
            java.lang.Object r5 = r2.f20646s     // Catch:{ all -> 0x0044 }
            java.util.HashMap r5 = (java.util.HashMap) r5     // Catch:{ all -> 0x0044 }
            boolean r5 = r5.containsKey(r1)     // Catch:{ all -> 0x0044 }
            r6 = 0
            if (r5 == 0) goto L_0x0098
            java.lang.Object r0 = r2.f20646s     // Catch:{ all -> 0x0044 }
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch:{ all -> 0x0044 }
            java.lang.Object r0 = r0.get(r1)     // Catch:{ all -> 0x0044 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0044 }
            if (r0 != 0) goto L_0x0095
            goto L_0x0096
        L_0x0095:
            r6 = r0
        L_0x0096:
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            return r6
        L_0x0098:
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            android.net.Uri r8 = com.google.android.gms.internal.measurement.D1.f18116a     // Catch:{ F1 -> 0x0112 }
            android.content.ContentProviderClient r7 = r0.acquireUnstableContentProviderClient(r8)     // Catch:{ F1 -> 0x0112 }
            if (r7 == 0) goto L_0x010a
            java.lang.String[] r11 = new java.lang.String[]{r1}     // Catch:{ RemoteException -> 0x00c1 }
            r9 = 0
            r10 = 0
            r12 = 0
            android.database.Cursor r5 = r7.query(r8, r9, r10, r11, r12)     // Catch:{ RemoteException -> 0x00c1 }
            if (r5 == 0) goto L_0x00eb
            boolean r0 = r5.moveToFirst()     // Catch:{ all -> 0x00c3 }
            if (r0 == 0) goto L_0x00c6
            java.lang.String r0 = r5.getString(r4)     // Catch:{ all -> 0x00c3 }
            r5.close()     // Catch:{ RemoteException -> 0x00c1 }
            r7.release()     // Catch:{ F1 -> 0x0112 }
            goto L_0x00cd
        L_0x00bf:
            r0 = move-exception
            goto L_0x0106
        L_0x00c1:
            r0 = move-exception
            goto L_0x00fe
        L_0x00c3:
            r0 = move-exception
            r1 = r0
            goto L_0x00f3
        L_0x00c6:
            r5.close()     // Catch:{ RemoteException -> 0x00c1 }
            r7.release()     // Catch:{ F1 -> 0x0112 }
            r0 = r6
        L_0x00cd:
            if (r0 == 0) goto L_0x00d6
            boolean r4 = r0.equals(r6)
            if (r4 == 0) goto L_0x00d6
            r0 = r6
        L_0x00d6:
            monitor-enter(r2)
            java.lang.Object r4 = r2.f20651x     // Catch:{ all -> 0x00e3 }
            if (r3 != r4) goto L_0x00e5
            java.lang.Object r3 = r2.f20646s     // Catch:{ all -> 0x00e3 }
            java.util.HashMap r3 = (java.util.HashMap) r3     // Catch:{ all -> 0x00e3 }
            r3.put(r1, r0)     // Catch:{ all -> 0x00e3 }
            goto L_0x00e5
        L_0x00e3:
            r0 = move-exception
            goto L_0x00e9
        L_0x00e5:
            monitor-exit(r2)     // Catch:{ all -> 0x00e3 }
            if (r0 == 0) goto L_0x0112
            return r0
        L_0x00e9:
            monitor-exit(r2)     // Catch:{ all -> 0x00e3 }
            throw r0
        L_0x00eb:
            com.google.android.gms.internal.measurement.F1 r0 = new com.google.android.gms.internal.measurement.F1     // Catch:{ all -> 0x00c3 }
            java.lang.String r1 = "ContentProvider query returned null cursor"
            r0.<init>(r1)     // Catch:{ all -> 0x00c3 }
            throw r0     // Catch:{ all -> 0x00c3 }
        L_0x00f3:
            if (r5 == 0) goto L_0x00fd
            r5.close()     // Catch:{ all -> 0x00f9 }
            goto L_0x00fd
        L_0x00f9:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ RemoteException -> 0x00c1 }
        L_0x00fd:
            throw r1     // Catch:{ RemoteException -> 0x00c1 }
        L_0x00fe:
            com.google.android.gms.internal.measurement.F1 r1 = new com.google.android.gms.internal.measurement.F1     // Catch:{ all -> 0x00bf }
            java.lang.String r2 = "ContentProvider query failed"
            r1.<init>(r2, r0)     // Catch:{ all -> 0x00bf }
            throw r1     // Catch:{ all -> 0x00bf }
        L_0x0106:
            r7.release()     // Catch:{ F1 -> 0x0112 }
            throw r0     // Catch:{ F1 -> 0x0112 }
        L_0x010a:
            com.google.android.gms.internal.measurement.F1 r0 = new com.google.android.gms.internal.measurement.F1     // Catch:{ F1 -> 0x0112 }
            java.lang.String r1 = "Unable to acquire ContentProviderClient"
            r0.<init>(r1)     // Catch:{ F1 -> 0x0112 }
            throw r0     // Catch:{ F1 -> 0x0112 }
        L_0x0112:
            return r6
        L_0x0113:
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            throw r0
        L_0x0115:
            r2.getClass()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "ContentResolver needed with GservicesDelegateSupplier.init()"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2112t.a():java.lang.Object");
    }

    public void b(C2107s sVar) {
        Iterator it = sVar.f18524a.iterator();
        while (it.hasNext()) {
            ((HashMap) this.f18528a).put(Integer.valueOf(((C2127w) it.next()).f18615r).toString(), sVar);
        }
    }

    public C2083n c(D0 d02, C2083n nVar) {
        C2107s sVar;
        u0.P(d02);
        if (!(nVar instanceof C2088o)) {
            return nVar;
        }
        C2088o oVar = (C2088o) nVar;
        ArrayList arrayList = oVar.f18500s;
        HashMap hashMap = (HashMap) this.f18528a;
        String str = oVar.f18499r;
        if (hashMap.containsKey(str)) {
            sVar = (C2107s) hashMap.get(str);
        } else {
            sVar = (C2107s) this.f18529b;
        }
        return sVar.a(str, d02, arrayList);
    }

    public void d(D0 d02, V v6) {
        int i6;
        Y1 y1 = new Y1(v6);
        TreeMap treeMap = (TreeMap) this.f18528a;
        for (Integer num : treeMap.keySet()) {
            C2023b a6 = ((C2023b) v6.f6798t).clone();
            C2083n a7 = ((C2078m) treeMap.get(num)).a(d02, Collections.singletonList(y1));
            if (a7 instanceof C2048g) {
                i6 = u0.L(((C2048g) a7).f18435r.doubleValue());
            } else {
                i6 = -1;
            }
            if (i6 == 2 || i6 == -1) {
                v6.f6798t = a6;
            }
        }
        TreeMap treeMap2 = (TreeMap) this.f18529b;
        for (Integer num2 : treeMap2.keySet()) {
            C2083n a8 = ((C2078m) treeMap2.get(num2)).a(d02, Collections.singletonList(y1));
            if (a8 instanceof C2048g) {
                u0.L(((C2048g) a8).f18435r.doubleValue());
            }
        }
    }

    public C2112t(int i6) {
        switch (i6) {
            case 3:
                this.f18528a = new TreeMap();
                this.f18529b = new TreeMap();
                return;
            default:
                this.f18528a = new HashMap();
                this.f18529b = new C2107s(6);
                C2107s sVar = new C2107s(0);
                ArrayList arrayList = sVar.f18524a;
                arrayList.add(C2127w.BITWISE_AND);
                arrayList.add(C2127w.BITWISE_LEFT_SHIFT);
                arrayList.add(C2127w.BITWISE_NOT);
                arrayList.add(C2127w.BITWISE_OR);
                arrayList.add(C2127w.BITWISE_RIGHT_SHIFT);
                arrayList.add(C2127w.BITWISE_UNSIGNED_RIGHT_SHIFT);
                arrayList.add(C2127w.BITWISE_XOR);
                b(sVar);
                C2107s sVar2 = new C2107s(1);
                ArrayList arrayList2 = sVar2.f18524a;
                arrayList2.add(C2127w.EQUALS);
                arrayList2.add(C2127w.GREATER_THAN);
                arrayList2.add(C2127w.GREATER_THAN_EQUALS);
                arrayList2.add(C2127w.IDENTITY_EQUALS);
                arrayList2.add(C2127w.IDENTITY_NOT_EQUALS);
                arrayList2.add(C2127w.LESS_THAN);
                arrayList2.add(C2127w.LESS_THAN_EQUALS);
                arrayList2.add(C2127w.NOT_EQUALS);
                b(sVar2);
                C2107s sVar3 = new C2107s(2);
                ArrayList arrayList3 = sVar3.f18524a;
                arrayList3.add(C2127w.APPLY);
                arrayList3.add(C2127w.BLOCK);
                arrayList3.add(C2127w.BREAK);
                arrayList3.add(C2127w.CASE);
                arrayList3.add(C2127w.DEFAULT);
                arrayList3.add(C2127w.CONTINUE);
                arrayList3.add(C2127w.DEFINE_FUNCTION);
                arrayList3.add(C2127w.FN);
                arrayList3.add(C2127w.IF);
                arrayList3.add(C2127w.QUOTE);
                arrayList3.add(C2127w.RETURN);
                arrayList3.add(C2127w.SWITCH);
                arrayList3.add(C2127w.TERNARY);
                b(sVar3);
                C2107s sVar4 = new C2107s(3);
                ArrayList arrayList4 = sVar4.f18524a;
                arrayList4.add(C2127w.AND);
                arrayList4.add(C2127w.NOT);
                arrayList4.add(C2127w.OR);
                b(sVar4);
                C2107s sVar5 = new C2107s(4);
                ArrayList arrayList5 = sVar5.f18524a;
                arrayList5.add(C2127w.FOR_IN);
                arrayList5.add(C2127w.FOR_IN_CONST);
                arrayList5.add(C2127w.FOR_IN_LET);
                arrayList5.add(C2127w.FOR_LET);
                arrayList5.add(C2127w.FOR_OF);
                arrayList5.add(C2127w.FOR_OF_CONST);
                arrayList5.add(C2127w.FOR_OF_LET);
                arrayList5.add(C2127w.WHILE);
                b(sVar5);
                C2107s sVar6 = new C2107s(5);
                ArrayList arrayList6 = sVar6.f18524a;
                arrayList6.add(C2127w.ADD);
                arrayList6.add(C2127w.DIVIDE);
                arrayList6.add(C2127w.MODULUS);
                arrayList6.add(C2127w.MULTIPLY);
                arrayList6.add(C2127w.NEGATE);
                arrayList6.add(C2127w.POST_DECREMENT);
                arrayList6.add(C2127w.POST_INCREMENT);
                arrayList6.add(C2127w.PRE_DECREMENT);
                arrayList6.add(C2127w.PRE_INCREMENT);
                arrayList6.add(C2127w.SUBTRACT);
                b(sVar6);
                C2107s sVar7 = new C2107s(7);
                ArrayList arrayList7 = sVar7.f18524a;
                arrayList7.add(C2127w.ASSIGN);
                arrayList7.add(C2127w.CONST);
                arrayList7.add(C2127w.CREATE_ARRAY);
                arrayList7.add(C2127w.CREATE_OBJECT);
                arrayList7.add(C2127w.EXPRESSION_LIST);
                arrayList7.add(C2127w.GET);
                arrayList7.add(C2127w.GET_INDEX);
                arrayList7.add(C2127w.GET_PROPERTY);
                arrayList7.add(C2127w.NULL);
                arrayList7.add(C2127w.SET_PROPERTY);
                arrayList7.add(C2127w.TYPEOF);
                arrayList7.add(C2127w.UNDEFINED);
                arrayList7.add(C2127w.VAR);
                b(sVar7);
                return;
        }
    }
}
