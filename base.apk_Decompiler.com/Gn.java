package com.google.android.gms.internal.ads;

import M1.b1;
import Q1.j;
import android.content.Context;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import p2.C2574b;

public final class Gn implements Um {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9784a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f9785b;

    /* renamed from: c  reason: collision with root package name */
    public final Executor f9786c;

    /* renamed from: d  reason: collision with root package name */
    public final C0698Af f9787d;

    public /* synthetic */ Gn(Context context, Executor executor, C0698Af af, int i6) {
        this.f9784a = i6;
        this.f9785b = context;
        this.f9786c = executor;
        this.f9787d = af;
    }

    public static final void c(C1964yq yqVar, C1700sq sqVar, Rm rm) {
        try {
            Lq lq = (Lq) rm.f11661b;
            lq.f10740a.T3(((Dq) yqVar.f17900a.f14604s).f9374d, sqVar.f16634v.toString());
        } catch (Exception e4) {
            j.j("Fail to load ad from adapter ".concat(String.valueOf(rm.f11660a)), e4);
        } catch (Throwable th) {
            throw new Exception(th);
        }
    }

    /* JADX INFO: finally extract failed */
    public final void a(C1964yq yqVar, C1700sq sqVar, Rm rm) {
        switch (this.f9784a) {
            case 0:
                C1700sq sqVar2 = sqVar;
                Rm rm2 = rm;
                try {
                    Dq dq = (Dq) yqVar.f17900a.f14604s;
                    int i6 = dq.f9384o.f1671s;
                    JSONObject jSONObject = sqVar2.f16634v;
                    E5 e52 = rm2.f11662c;
                    Object obj = rm2.f11661b;
                    Context context = this.f9785b;
                    b1 b1Var = dq.f9374d;
                    if (i6 == 3) {
                        Lq lq = (Lq) obj;
                        lq.f10740a.c1(new C2574b(context), b1Var, jSONObject.toString(), (C0791Oa) e52);
                        return;
                    }
                    Lq lq2 = (Lq) obj;
                    lq2.f10740a.Y2(new C2574b(context), b1Var, jSONObject.toString(), (C0791Oa) e52);
                    return;
                } catch (Exception e4) {
                    j.j("Fail to load ad from adapter ".concat(String.valueOf(rm2.f11660a)), e4);
                    return;
                } catch (Throwable th) {
                    throw new Exception(th);
                }
            default:
                if (!((Lq) rm.f11661b).a()) {
                    C1964yq yqVar2 = yqVar;
                    C1700sq sqVar3 = sqVar;
                    Rm rm3 = rm;
                    C0986cd cdVar = new C0986cd(this, yqVar2, sqVar3, rm3, 20, false);
                    C1390ln lnVar = (C1390ln) rm3.f11662c;
                    synchronized (lnVar) {
                        try {
                            lnVar.f15110t = cdVar;
                        } catch (Throwable th2) {
                            while (true) {
                                throw th2;
                                break;
                            }
                        }
                    }
                    Object obj2 = rm3.f11661b;
                    Context context2 = this.f9785b;
                    Lq lq3 = (Lq) obj2;
                    C1994zc zcVar = (C1994zc) rm3.f11662c;
                    String jSONObject2 = sqVar3.f16634v.toString();
                    try {
                        lq3.f10740a.m0(new C2574b(context2), ((Dq) yqVar2.f17900a.f14604s).f9374d, zcVar, jSONObject2);
                        return;
                    } catch (Throwable th3) {
                        throw new Exception(th3);
                    }
                } else {
                    c(yqVar, sqVar, rm);
                    return;
                }
        }
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 117 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(com.google.android.gms.internal.ads.C1964yq r5, com.google.android.gms.internal.ads.C1700sq r6, com.google.android.gms.internal.ads.Rm r7) {
        /*
            r4 = this;
            int r0 = r4.f9784a
            switch(r0) {
                case 0: goto L_0x0072;
                default: goto L_0x0005;
            }
        L_0x0005:
            com.google.android.gms.internal.ads.Kq r0 = new com.google.android.gms.internal.ads.Kq
            java.lang.String r1 = r7.f11660a
            r0.<init>((com.google.android.gms.internal.ads.C1964yq) r5, (com.google.android.gms.internal.ads.C1700sq) r6, (java.lang.String) r1)
            com.google.android.gms.internal.ads.wk r5 = new com.google.android.gms.internal.ads.wk
            com.google.android.gms.internal.ads.Zm r6 = new com.google.android.gms.internal.ads.Zm
            r1 = 1
            r6.<init>(r7, r1)
            r1 = 0
            r2 = 0
            r5.<init>(r6, r1, r2)
            com.google.android.gms.internal.ads.Af r6 = r4.f9787d
            com.google.android.gms.internal.ads.zf r1 = new com.google.android.gms.internal.ads.zf
            com.google.android.gms.internal.ads.pf r2 = r6.f8828c
            com.google.android.gms.internal.ads.Af r6 = r6.f8830d
            r1.<init>(r2, r6, r0, r5)
            com.google.android.gms.internal.ads.mD r5 = r1.f18029g
            java.lang.Object r5 = r5.e()
            com.google.android.gms.internal.ads.Fh r5 = (com.google.android.gms.internal.ads.Fh) r5
            com.google.android.gms.internal.ads.Tf r6 = new com.google.android.gms.internal.ads.Tf
            java.lang.Object r0 = r7.f11661b
            com.google.android.gms.internal.ads.Lq r0 = (com.google.android.gms.internal.ads.Lq) r0
            r2 = 0
            r6.<init>(r2, r0)
            java.util.concurrent.Executor r0 = r4.f9786c
            r5.k1(r6, r0)
            com.google.android.gms.internal.ads.mD r5 = r1.f18034m
            java.lang.Object r5 = r5.e()
            com.google.android.gms.internal.ads.Hh r5 = (com.google.android.gms.internal.ads.Hh) r5
            com.google.android.gms.internal.ads.mD r6 = r1.f18035n
            java.lang.Object r6 = r6.e()
            com.google.android.gms.internal.ads.sh r6 = (com.google.android.gms.internal.ads.C1691sh) r6
            com.google.android.gms.internal.ads.mD r0 = r1.f18040s
            java.lang.Object r0 = r0.e()
            com.google.android.gms.internal.ads.Rh r0 = (com.google.android.gms.internal.ads.Rh) r0
            com.google.android.gms.internal.ads.mD r2 = r1.f18046y
            java.lang.Object r2 = r2.e()
            com.google.android.gms.internal.ads.Gi r2 = (com.google.android.gms.internal.ads.Gi) r2
            com.google.android.gms.internal.ads.E5 r7 = r7.f11662c
            r3 = r7
            com.google.android.gms.internal.ads.ln r3 = (com.google.android.gms.internal.ads.C1390ln) r3
            com.google.android.gms.internal.ads.Mn r7 = new com.google.android.gms.internal.ads.Mn
            r7.<init>(r0, r6, r5, r2)
            monitor-enter(r3)
            r3.f15108r = r7     // Catch:{ all -> 0x0070 }
            monitor-exit(r3)
            com.google.android.gms.internal.ads.vk r5 = r1.U()
            return r5
        L_0x006e:
            monitor-exit(r3)     // Catch:{ all -> 0x0070 }
            throw r5
        L_0x0070:
            r5 = move-exception
            goto L_0x006e
        L_0x0072:
            com.google.android.gms.internal.ads.Kq r0 = new com.google.android.gms.internal.ads.Kq
            java.lang.String r1 = r7.f11660a
            r0.<init>((com.google.android.gms.internal.ads.C1964yq) r5, (com.google.android.gms.internal.ads.C1700sq) r6, (java.lang.String) r1)
            com.google.android.gms.internal.ads.wk r5 = new com.google.android.gms.internal.ads.wk
            com.google.android.gms.internal.ads.tt r6 = new com.google.android.gms.internal.ads.tt
            r1 = 27
            r6.<init>(r1, r7)
            r1 = 0
            r2 = 0
            r5.<init>(r6, r1, r2)
            com.google.android.gms.internal.ads.zf r6 = new com.google.android.gms.internal.ads.zf
            com.google.android.gms.internal.ads.Af r1 = r4.f9787d
            com.google.android.gms.internal.ads.pf r2 = r1.f8828c
            com.google.android.gms.internal.ads.Af r1 = r1.f8830d
            r6.<init>(r2, r1, r0, r5)
            com.google.android.gms.internal.ads.mD r5 = r6.f18029g
            java.lang.Object r5 = r5.e()
            com.google.android.gms.internal.ads.Fh r5 = (com.google.android.gms.internal.ads.Fh) r5
            com.google.android.gms.internal.ads.Tf r0 = new com.google.android.gms.internal.ads.Tf
            java.lang.Object r1 = r7.f11661b
            com.google.android.gms.internal.ads.Lq r1 = (com.google.android.gms.internal.ads.Lq) r1
            r2 = 0
            r0.<init>(r2, r1)
            java.util.concurrent.Executor r1 = r4.f9786c
            r5.k1(r0, r1)
            com.google.android.gms.internal.ads.E5 r5 = r7.f11662c
            com.google.android.gms.internal.ads.kn r5 = (com.google.android.gms.internal.ads.C1346kn) r5
            com.google.android.gms.internal.ads.mD r7 = r6.f18024A
            java.lang.Object r7 = r7.e()
            com.google.android.gms.internal.ads.In r7 = (com.google.android.gms.internal.ads.In) r7
            r5.d4(r7)
            com.google.android.gms.internal.ads.vk r5 = r6.U()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Gn.b(com.google.android.gms.internal.ads.yq, com.google.android.gms.internal.ads.sq, com.google.android.gms.internal.ads.Rm):java.lang.Object");
    }
}
