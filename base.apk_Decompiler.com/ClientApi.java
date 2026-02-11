package com.google.android.gms.ads.internal;

import L1.l;
import M1.C0132c0;
import M1.C0160q0;
import M1.G;
import M1.K;
import M1.T;
import M1.e1;
import O1.b;
import O1.d;
import Q1.a;
import W1.C0436j;
import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.ads.C0722Eb;
import com.google.android.gms.internal.ads.C0730Fc;
import com.google.android.gms.internal.ads.C0740Gf;
import com.google.android.gms.internal.ads.C0756Ja;
import com.google.android.gms.internal.ads.C0764Kb;
import com.google.android.gms.internal.ads.C0859Xf;
import com.google.android.gms.internal.ads.C1084en;
import com.google.android.gms.internal.ads.C1085eo;
import com.google.android.gms.internal.ads.C1126fl;
import com.google.android.gms.internal.ads.C1173go;
import com.google.android.gms.internal.ads.C1217ho;
import com.google.android.gms.internal.ads.C1338kf;
import com.google.android.gms.internal.ads.C1347ko;
import com.google.android.gms.internal.ads.C1417mD;
import com.google.android.gms.internal.ads.C1468nd;
import com.google.android.gms.internal.ads.C1481nq;
import com.google.android.gms.internal.ads.C1505oD;
import com.google.android.gms.internal.ads.C1554pb;
import com.google.android.gms.internal.ads.C1558pf;
import com.google.android.gms.internal.ads.C1869wj;
import com.google.android.gms.internal.ads.E5;
import com.google.android.gms.internal.ads.Em;
import com.google.android.gms.internal.ads.I7;
import com.google.android.gms.internal.ads.Ih;
import com.google.android.gms.internal.ads.Jl;
import com.google.android.gms.internal.ads.P8;
import com.google.android.gms.internal.ads.Pp;
import com.google.android.gms.internal.ads.Qp;
import com.google.android.gms.internal.ads.Sk;
import com.google.android.gms.internal.ads.Sn;
import com.google.android.gms.internal.ads.Xi;
import com.google.android.gms.internal.ads.Yk;
import p2.C2573a;
import p2.C2574b;

public class ClientApi extends E5 implements T {
    public ClientApi() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    public final K A0(C2573a aVar, e1 e1Var, String str, C0756Ja ja, int i6) {
        Context context = (Context) C2574b.j2(aVar);
        C1558pf b6 = C1558pf.b(context, ja, i6);
        context.getClass();
        e1Var.getClass();
        str.getClass();
        C1505oD a6 = C1505oD.a(context);
        C1505oD a7 = C1505oD.a(e1Var);
        C1558pf pfVar = b6.f15873b;
        C1417mD b7 = C1417mD.b(new C1126fl(pfVar.f15914x, 13));
        C1417mD b8 = C1417mD.b(Ih.U);
        C1417mD b9 = C1417mD.b(C1554pb.f15809r);
        a aVar2 = pfVar.f15871a.f14413a;
        I7.A(aVar2);
        return new C1173go(context, e1Var, str, (Qp) C1417mD.b(new Sk(a6, pfVar.f15875c, a7, pfVar.f15837A, b7, b8, b9)).e(), (C1217ho) b7.e(), aVar2, (Yk) pfVar.f15914x.e());
    }

    public final K B1(C2573a aVar, e1 e1Var, String str, int i6) {
        return new l((Context) C2574b.j2(aVar), e1Var, str, new a(250930000, i6, true, false));
    }

    public final C0132c0 B3(C2573a aVar, int i6) {
        return (C0740Gf) C1558pf.b((Context) C2574b.j2(aVar), (C0756Ja) null, i6).f15916y.e();
    }

    public final C0160q0 Q1(C2573a aVar, C0756Ja ja, int i6) {
        return (Jl) C1558pf.b((Context) C2574b.j2(aVar), ja, i6).f15906t.e();
    }

    public final G W0(C2573a aVar, String str, C0756Ja ja, int i6) {
        Context context = (Context) C2574b.j2(aVar);
        return new C1085eo(C1558pf.b(context, ja, i6), context, str);
    }

    /* JADX WARNING: type inference failed for: r4v3, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r4v4, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r7, android.os.Parcel r8, android.os.Parcel r9) {
        /*
            r6 = this;
            r0 = 0
            switch(r7) {
                case 1: goto L_0x02c8;
                case 2: goto L_0x0296;
                case 3: goto L_0x026f;
                case 4: goto L_0x025c;
                case 5: goto L_0x023c;
                case 6: goto L_0x01fe;
                case 7: goto L_0x01eb;
                case 8: goto L_0x01d3;
                case 9: goto L_0x01b7;
                case 10: goto L_0x018f;
                case 11: goto L_0x0154;
                case 12: goto L_0x012c;
                case 13: goto L_0x00fa;
                case 14: goto L_0x00d7;
                case 15: goto L_0x00b4;
                case 16: goto L_0x005a;
                case 17: goto L_0x0037;
                case 18: goto L_0x0006;
                default: goto L_0x0004;
            }
        L_0x0004:
            r7 = 0
            return r7
        L_0x0006:
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            android.os.IBinder r0 = r8.readStrongBinder()
            com.google.android.gms.internal.ads.Ja r0 = com.google.android.gms.internal.ads.C0742Ha.c4(r0)
            int r1 = r8.readInt()
            com.google.android.gms.internal.ads.F5.b(r8)
            java.lang.Object r7 = p2.C2574b.j2(r7)
            android.content.Context r7 = (android.content.Context) r7
            com.google.android.gms.internal.ads.pf r7 = com.google.android.gms.internal.ads.C1558pf.b(r7, r0, r1)
            com.google.android.gms.internal.ads.mD r7 = r7.f15918z
            java.lang.Object r7 = r7.e()
            com.google.android.gms.internal.ads.Wr r7 = (com.google.android.gms.internal.ads.Wr) r7
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x0037:
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            android.os.IBinder r0 = r8.readStrongBinder()
            com.google.android.gms.internal.ads.Ja r0 = com.google.android.gms.internal.ads.C0742Ha.c4(r0)
            int r1 = r8.readInt()
            com.google.android.gms.internal.ads.F5.b(r8)
            M1.q0 r7 = r6.Q1(r7, r0, r1)
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x005a:
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            android.os.IBinder r1 = r8.readStrongBinder()
            com.google.android.gms.internal.ads.Ja r1 = com.google.android.gms.internal.ads.C0742Ha.c4(r1)
            int r2 = r8.readInt()
            android.os.IBinder r3 = r8.readStrongBinder()
            if (r3 != 0) goto L_0x0075
            goto L_0x008a
        L_0x0075:
            java.lang.String r0 = "com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener"
            android.os.IInterface r4 = r3.queryLocalInterface(r0)
            boolean r5 = r4 instanceof com.google.android.gms.internal.ads.G9
            if (r5 == 0) goto L_0x0083
            r0 = r4
            com.google.android.gms.internal.ads.G9 r0 = (com.google.android.gms.internal.ads.G9) r0
            goto L_0x008a
        L_0x0083:
            com.google.android.gms.internal.ads.G9 r4 = new com.google.android.gms.internal.ads.G9
            r5 = 0
            r4.<init>(r3, r0, r5)
            r0 = r4
        L_0x008a:
            com.google.android.gms.internal.ads.F5.b(r8)
            java.lang.Object r7 = p2.C2574b.j2(r7)
            android.content.Context r7 = (android.content.Context) r7
            com.google.android.gms.internal.ads.pf r8 = com.google.android.gms.internal.ads.C1558pf.b(r7, r1, r2)
            r7.getClass()
            r0.getClass()
            com.google.android.gms.internal.ads.wf r1 = new com.google.android.gms.internal.ads.wf
            com.google.android.gms.internal.ads.pf r8 = r8.f15873b
            r1.<init>(r8, r7, r0)
            com.google.android.gms.internal.ads.mD r7 = r1.f17383e
            java.lang.Object r7 = r7.e()
            com.google.android.gms.internal.ads.il r7 = (com.google.android.gms.internal.ads.C1257il) r7
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x00b4:
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            android.os.IBinder r0 = r8.readStrongBinder()
            com.google.android.gms.internal.ads.Ja r0 = com.google.android.gms.internal.ads.C0742Ha.c4(r0)
            int r1 = r8.readInt()
            com.google.android.gms.internal.ads.F5.b(r8)
            com.google.android.gms.internal.ads.Eb r7 = r6.d1(r7, r0, r1)
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x00d7:
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            android.os.IBinder r0 = r8.readStrongBinder()
            com.google.android.gms.internal.ads.Ja r0 = com.google.android.gms.internal.ads.C0742Ha.c4(r0)
            int r1 = r8.readInt()
            com.google.android.gms.internal.ads.F5.b(r8)
            com.google.android.gms.internal.ads.nd r7 = r6.p1(r7, r0, r1)
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x00fa:
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r1 = p2.C2574b.L1(r7)
            android.os.Parcelable$Creator<M1.e1> r7 = M1.e1.CREATOR
            android.os.Parcelable r7 = com.google.android.gms.internal.ads.F5.a(r8, r7)
            r2 = r7
            M1.e1 r2 = (M1.e1) r2
            java.lang.String r3 = r8.readString()
            android.os.IBinder r7 = r8.readStrongBinder()
            com.google.android.gms.internal.ads.Ja r4 = com.google.android.gms.internal.ads.C0742Ha.c4(r7)
            int r5 = r8.readInt()
            com.google.android.gms.internal.ads.F5.b(r8)
            r0 = r6
            M1.K r7 = r0.i1(r1, r2, r3, r4, r5)
            r1 = r0
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x012c:
            r1 = r6
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            java.lang.String r0 = r8.readString()
            android.os.IBinder r2 = r8.readStrongBinder()
            com.google.android.gms.internal.ads.Ja r2 = com.google.android.gms.internal.ads.C0742Ha.c4(r2)
            int r3 = r8.readInt()
            com.google.android.gms.internal.ads.F5.b(r8)
            com.google.android.gms.internal.ads.Fc r7 = r6.e2(r7, r0, r2, r3)
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x0154:
            r1 = r6
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            android.os.IBinder r0 = r8.readStrongBinder()
            p2.a r0 = p2.C2574b.L1(r0)
            android.os.IBinder r2 = r8.readStrongBinder()
            p2.a r2 = p2.C2574b.L1(r2)
            com.google.android.gms.internal.ads.F5.b(r8)
            java.lang.Object r7 = p2.C2574b.j2(r7)
            android.view.View r7 = (android.view.View) r7
            java.lang.Object r8 = p2.C2574b.j2(r0)
            java.util.HashMap r8 = (java.util.HashMap) r8
            java.lang.Object r0 = p2.C2574b.j2(r2)
            java.util.HashMap r0 = (java.util.HashMap) r0
            com.google.android.gms.internal.ads.vj r2 = new com.google.android.gms.internal.ads.vj
            r2.<init>(r7, r8, r0)
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r2)
            goto L_0x02f7
        L_0x018f:
            r1 = r6
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            android.os.Parcelable$Creator<M1.e1> r0 = M1.e1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r8, r0)
            M1.e1 r0 = (M1.e1) r0
            java.lang.String r2 = r8.readString()
            int r3 = r8.readInt()
            com.google.android.gms.internal.ads.F5.b(r8)
            M1.K r7 = r6.B1(r7, r0, r2, r3)
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x01b7:
            r1 = r6
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            int r0 = r8.readInt()
            com.google.android.gms.internal.ads.F5.b(r8)
            M1.c0 r7 = r6.B3(r7, r0)
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x01d3:
            r1 = r6
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            com.google.android.gms.internal.ads.F5.b(r8)
            com.google.android.gms.internal.ads.Kb r7 = r6.e0(r7)
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x01eb:
            r1 = r6
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.C2574b.L1(r7)
            com.google.android.gms.internal.ads.F5.b(r8)
            r9.writeNoException()
            r9.writeStrongBinder(r0)
            goto L_0x02f7
        L_0x01fe:
            r1 = r6
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            android.os.IBinder r2 = r8.readStrongBinder()
            com.google.android.gms.internal.ads.Ja r2 = com.google.android.gms.internal.ads.C0742Ha.c4(r2)
            int r3 = r8.readInt()
            com.google.android.gms.internal.ads.F5.b(r8)
            java.lang.Object r7 = p2.C2574b.j2(r7)
            android.content.Context r7 = (android.content.Context) r7
            com.google.android.gms.internal.ads.pf r8 = com.google.android.gms.internal.ads.C1558pf.b(r7, r2, r3)
            r7.getClass()
            com.google.android.gms.internal.ads.Xi r2 = new com.google.android.gms.internal.ads.Xi
            com.google.android.gms.internal.ads.pf r8 = r8.f15873b
            r2.<init>((com.google.android.gms.internal.ads.C1558pf) r8, (android.content.Context) r7, (java.lang.String) r0)
            java.lang.Object r7 = r2.f12733s
            com.google.android.gms.internal.ads.mD r7 = (com.google.android.gms.internal.ads.C1417mD) r7
            java.lang.Object r7 = r7.e()
            com.google.android.gms.internal.ads.qq r7 = (com.google.android.gms.internal.ads.C1613qq) r7
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x023c:
            r1 = r6
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            android.os.IBinder r0 = r8.readStrongBinder()
            p2.a r0 = p2.C2574b.L1(r0)
            com.google.android.gms.internal.ads.F5.b(r8)
            com.google.android.gms.internal.ads.P8 r7 = r6.e1(r7, r0)
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x025c:
            r1 = r6
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.C2574b.L1(r7)
            com.google.android.gms.internal.ads.F5.b(r8)
            r9.writeNoException()
            r9.writeStrongBinder(r0)
            goto L_0x02f7
        L_0x026f:
            r1 = r6
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            java.lang.String r0 = r8.readString()
            android.os.IBinder r2 = r8.readStrongBinder()
            com.google.android.gms.internal.ads.Ja r2 = com.google.android.gms.internal.ads.C0742Ha.c4(r2)
            int r3 = r8.readInt()
            com.google.android.gms.internal.ads.F5.b(r8)
            M1.G r7 = r6.W0(r7, r0, r2, r3)
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x0296:
            r1 = r6
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r7 = p2.C2574b.L1(r7)
            android.os.Parcelable$Creator<M1.e1> r0 = M1.e1.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.F5.a(r8, r0)
            r2 = r0
            M1.e1 r2 = (M1.e1) r2
            java.lang.String r3 = r8.readString()
            android.os.IBinder r0 = r8.readStrongBinder()
            com.google.android.gms.internal.ads.Ja r4 = com.google.android.gms.internal.ads.C0742Ha.c4(r0)
            int r5 = r8.readInt()
            com.google.android.gms.internal.ads.F5.b(r8)
            r0 = r1
            r1 = r7
            M1.K r7 = r0.x3(r1, r2, r3, r4, r5)
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
            goto L_0x02f7
        L_0x02c8:
            android.os.IBinder r7 = r8.readStrongBinder()
            p2.a r1 = p2.C2574b.L1(r7)
            android.os.Parcelable$Creator<M1.e1> r7 = M1.e1.CREATOR
            android.os.Parcelable r7 = com.google.android.gms.internal.ads.F5.a(r8, r7)
            r2 = r7
            M1.e1 r2 = (M1.e1) r2
            java.lang.String r3 = r8.readString()
            android.os.IBinder r7 = r8.readStrongBinder()
            com.google.android.gms.internal.ads.Ja r4 = com.google.android.gms.internal.ads.C0742Ha.c4(r7)
            int r5 = r8.readInt()
            com.google.android.gms.internal.ads.F5.b(r8)
            r0 = r6
            M1.K r7 = r0.A0(r1, r2, r3, r4, r5)
            r9.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r9, r7)
        L_0x02f7:
            r7 = 1
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.ClientApi.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    public final C0722Eb d1(C2573a aVar, C0756Ja ja, int i6) {
        return (Em) C1558pf.b((Context) C2574b.j2(aVar), ja, i6).f15850H.e();
    }

    public final C0764Kb e0(C2573a aVar) {
        Activity activity = (Activity) C2574b.j2(aVar);
        AdOverlayInfoParcel b6 = AdOverlayInfoParcel.b(activity.getIntent());
        if (b6 == null) {
            return new d(activity, 4);
        }
        int i6 = b6.f8636B;
        if (i6 == 1) {
            return new d(activity, 3);
        }
        if (i6 == 2) {
            return new d(activity, 1);
        }
        if (i6 == 3) {
            return new d(activity, 2);
        }
        if (i6 == 4) {
            return new b(activity, b6);
        }
        if (i6 != 5) {
            return new d(activity, 4);
        }
        return new d(activity, 0);
    }

    public final P8 e1(C2573a aVar, C2573a aVar2) {
        return new C1869wj((FrameLayout) C2574b.j2(aVar), (FrameLayout) C2574b.j2(aVar2));
    }

    public final C0730Fc e2(C2573a aVar, String str, C0756Ja ja, int i6) {
        Context context = (Context) C2574b.j2(aVar);
        C1558pf b6 = C1558pf.b(context, ja, i6);
        context.getClass();
        return (C1481nq) ((C1417mD) new Xi(b6.f15873b, context, str).f12734t).e();
    }

    public final K i1(C2573a aVar, e1 e1Var, String str, C0756Ja ja, int i6) {
        Context context = (Context) C2574b.j2(aVar);
        C1558pf b6 = C1558pf.b(context, ja, i6);
        str.getClass();
        context.getClass();
        C1505oD a6 = C1505oD.a(context);
        C1505oD a7 = C1505oD.a(str);
        C1558pf pfVar = b6.f15873b;
        C1417mD mDVar = pfVar.f15845E0;
        C1084en enVar = new C1084en(a6, mDVar, pfVar.f15847F0, 4);
        C1417mD b7 = C1417mD.b(new C1126fl(mDVar, 19));
        C1417mD mDVar2 = pfVar.f15875c;
        C1505oD oDVar = pfVar.f15837A;
        C1338kf kfVar = pfVar.j;
        C1505oD oDVar2 = a6;
        return (Pp) C1417mD.b(new Sk(oDVar, oDVar2, a7, C1417mD.b(new C0859Xf(a6, mDVar2, oDVar, enVar, b7, kfVar)), b7, kfVar, pfVar.f15914x)).e();
    }

    public final C1468nd p1(C2573a aVar, C0756Ja ja, int i6) {
        return (C0436j) C1558pf.b((Context) C2574b.j2(aVar), ja, i6).f15855K.e();
    }

    public final K x3(C2573a aVar, e1 e1Var, String str, C0756Ja ja, int i6) {
        Context context = (Context) C2574b.j2(aVar);
        C1558pf b6 = C1558pf.b(context, ja, i6);
        context.getClass();
        e1Var.getClass();
        str.getClass();
        return (C1347ko) ((C1417mD) new Sn(b6.f15873b, context, str, e1Var).f11889s).e();
    }
}
