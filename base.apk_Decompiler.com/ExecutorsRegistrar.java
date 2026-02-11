package com.google.firebase.concurrent;

import P5.m;
import Z2.c;
import com.google.android.gms.internal.ads.Im;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.messaging.j;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import l3.C2389a;
import l3.C2390b;
import l3.C2391c;
import l3.C2392d;
import o3.C2505b;
import o3.l;
import o3.p;
import p3.C2584h;

public class ExecutorsRegistrar implements ComponentRegistrar {

    /* renamed from: a  reason: collision with root package name */
    public static final l f18774a = new l(new j(4));

    /* renamed from: b  reason: collision with root package name */
    public static final l f18775b = new l(new j(5));

    /* renamed from: c  reason: collision with root package name */
    public static final l f18776c = new l(new j(6));

    /* renamed from: d  reason: collision with root package name */
    public static final l f18777d = new l(new j(7));

    public final List getComponents() {
        Class<C2389a> cls = C2389a.class;
        Class<ScheduledExecutorService> cls2 = ScheduledExecutorService.class;
        p pVar = new p(cls, cls2);
        Class<ExecutorService> cls3 = ExecutorService.class;
        Class<Executor> cls4 = Executor.class;
        p[] pVarArr = {new p(cls, cls3), new p(cls, cls4)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(pVar);
        for (p d6 : pVarArr) {
            m.d("Null interface", d6);
        }
        Collections.addAll(hashSet, pVarArr);
        C2505b bVar = new C2505b((String) null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new c(27), hashSet3);
        Class<C2390b> cls5 = C2390b.class;
        p pVar2 = new p(cls5, cls2);
        p[] pVarArr2 = {new p(cls5, cls3), new p(cls5, cls4)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(pVar2);
        for (p d7 : pVarArr2) {
            m.d("Null interface", d7);
        }
        Collections.addAll(hashSet4, pVarArr2);
        C2505b bVar2 = new C2505b((String) null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new c(28), hashSet6);
        Class<C2391c> cls6 = C2391c.class;
        p pVar3 = new p(cls6, cls2);
        p[] pVarArr3 = {new p(cls6, cls3), new p(cls6, cls4)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(pVar3);
        for (p d8 : pVarArr3) {
            m.d("Null interface", d8);
        }
        Collections.addAll(hashSet7, pVarArr3);
        c cVar = new c(29);
        HashSet hashSet10 = new HashSet(hashSet7);
        HashSet hashSet11 = new HashSet(hashSet8);
        Im b6 = C2505b.b(new p(C2392d.class, cls4));
        b6.f10354f = new C2584h(0);
        return Arrays.asList(new C2505b[]{bVar, bVar2, new C2505b((String) null, hashSet10, hashSet11, 0, 0, cVar, hashSet9), b6.b()});
    }
}
