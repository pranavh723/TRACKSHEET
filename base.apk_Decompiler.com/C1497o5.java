package com.google.android.gms.internal.ads;

import M1.r;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.o5  reason: case insensitive filesystem */
public final class C1497o5 extends C1980z5 {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f15504h = 1;

    /* renamed from: i  reason: collision with root package name */
    public Object f15505i;
    public final Object j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1497o5(C1191h5 h5Var, C1190h4 h4Var, int i6, Context context) {
        super(h5Var, "bG+XqwiSuuiSQqDJYzFySEsAbIA1H8uMEv4Fq5XreeaHTwzYlb/A5xSXvgG7+Sns", "APVOkq0Gz4B2bIz+C2PxrsnZ7/n2oTnYdV7sM1bdTS4=", h4Var, i6, 31);
        this.f15505i = null;
        this.j = context;
    }

    public final void a() {
        switch (this.f15504h) {
            case 0:
                if (((View) this.j) != null) {
                    Boolean bool = (Boolean) r.f3035d.f3038c.a(H7.f9851E2);
                    boolean booleanValue = bool.booleanValue();
                    Object[] objArr = (Object[]) this.f17970e.invoke((Object) null, new Object[]{(View) this.j, (Activity) this.f15505i, bool});
                    synchronized (this.f17969d) {
                        try {
                            C1190h4 h4Var = this.f17969d;
                            long longValue = ((Long) objArr[0]).longValue();
                            h4Var.d();
                            C1627r4.q0((C1627r4) h4Var.f17338s, longValue);
                            C1190h4 h4Var2 = this.f17969d;
                            long longValue2 = ((Long) objArr[1]).longValue();
                            h4Var2.d();
                            C1627r4.s0((C1627r4) h4Var2.f17338s, longValue2);
                            if (booleanValue) {
                                C1190h4 h4Var3 = this.f17969d;
                                h4Var3.d();
                                C1627r4.r0((C1627r4) h4Var3.f17338s, (String) objArr[2]);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
            default:
                C1190h4 h4Var4 = this.f17969d;
                h4Var4.d();
                C1627r4.Y((C1627r4) h4Var4.f17338s, -1);
                C1190h4 h4Var5 = this.f17969d;
                h4Var5.d();
                C1627r4.T((C1627r4) h4Var5.f17338s, -1);
                Context context = (Context) this.j;
                if (context == null) {
                    context = this.f17966a.f14368a;
                }
                if (((List) this.f15505i) == null) {
                    this.f15505i = (List) this.f17970e.invoke((Object) null, new Object[]{context});
                }
                List list = (List) this.f15505i;
                if (list != null && list.size() == 2) {
                    synchronized (this.f17969d) {
                        C1190h4 h4Var6 = this.f17969d;
                        long longValue3 = ((Long) ((List) this.f15505i).get(0)).longValue();
                        h4Var6.d();
                        C1627r4.Y((C1627r4) h4Var6.f17338s, longValue3);
                        C1190h4 h4Var7 = this.f17969d;
                        long longValue4 = ((Long) ((List) this.f15505i).get(1)).longValue();
                        h4Var7.d();
                        C1627r4.T((C1627r4) h4Var7.f17338s, longValue4);
                    }
                    return;
                }
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1497o5(C1191h5 h5Var, C1190h4 h4Var, int i6, View view, Activity activity) {
        super(h5Var, "rbM1+IJKml7pK+8stsIEoLVWU08Pr9FbdEoZJlCacgPQDaiImdRY7YZ1yR+usDwp", "qIQ8RScVvIrhv3pJZgjHxMU1QEZI7Qp5PW5iOiVriA8=", h4Var, i6, 62);
        this.j = view;
        this.f15505i = activity;
    }
}
