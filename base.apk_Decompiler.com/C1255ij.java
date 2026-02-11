package com.google.android.gms.internal.ads;

import N2.c;
import Q1.j;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.ij  reason: case insensitive filesystem */
public final /* synthetic */ class C1255ij implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f14580r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C1386lj f14581s;

    public /* synthetic */ C1255ij(C1386lj ljVar, int i6) {
        this.f14580r = i6;
        this.f14581s = ljVar;
    }

    public final void run() {
        C0974c9 c9Var;
        switch (this.f14580r) {
            case 0:
                C1386lj ljVar = this.f14581s;
                try {
                    C1562pj pjVar = ljVar.f15085k;
                    int g6 = pjVar.g();
                    C1737tj tjVar = ljVar.f15089o;
                    if (g6 == 1) {
                        Y8 y8 = tjVar.f16762a;
                        if (y8 != null) {
                            ljVar.k();
                            Parcel R6 = y8.R();
                            F5.e(R6, (U8) ljVar.f15090p.e());
                            y8.U2(R6, 1);
                            return;
                        }
                        return;
                    } else if (g6 == 2) {
                        X8 x8 = tjVar.f16763b;
                        if (x8 != null) {
                            ljVar.k();
                            Parcel R7 = x8.R();
                            F5.e(R7, (T8) ljVar.f15091q.e());
                            x8.U2(R7, 1);
                            return;
                        }
                        return;
                    } else if (g6 == 3) {
                        String a6 = pjVar.a();
                        if (a6 == null) {
                            c9Var = null;
                        } else {
                            c9Var = (C0974c9) tjVar.f16767f.get(a6);
                        }
                        if (c9Var != null) {
                            if (ljVar.f15085k.m() != null) {
                                ljVar.r("Google", true);
                            }
                            c9Var.S1((W8) ljVar.f15094t.e());
                            return;
                        }
                        return;
                    } else if (g6 == 6) {
                        C1151g9 g9Var = tjVar.f16764c;
                        if (g9Var != null) {
                            ljVar.k();
                            g9Var.u3((C1281j9) ljVar.f15092r.e());
                            return;
                        }
                        return;
                    } else if (g6 != 7) {
                        j.f("Wrong native template id!");
                        return;
                    } else {
                        C0894aa aaVar = tjVar.f16766e;
                        if (aaVar != null) {
                            Parcel R8 = aaVar.R();
                            F5.e(R8, (X9) ljVar.f15093s.e());
                            aaVar.U2(R8, 1);
                            return;
                        }
                        return;
                    }
                } catch (RemoteException e4) {
                    j.g("RemoteException when notifyAdLoad is called", e4);
                    return;
                }
            default:
                C1386lj ljVar2 = this.f14581s;
                ljVar2.f15086l.i();
                C1562pj pjVar2 = ljVar2.f15085k;
                synchronized (pjVar2) {
                    try {
                        C0767Ke ke = pjVar2.f15939i;
                        if (ke != null) {
                            ke.destroy();
                            pjVar2.f15939i = null;
                        }
                        C0767Ke ke2 = pjVar2.j;
                        if (ke2 != null) {
                            ke2.destroy();
                            pjVar2.j = null;
                        }
                        C0767Ke ke3 = pjVar2.f15940k;
                        if (ke3 != null) {
                            ke3.destroy();
                            pjVar2.f15940k = null;
                        }
                        c cVar = pjVar2.f15942m;
                        if (cVar != null) {
                            cVar.cancel(false);
                            pjVar2.f15942m = null;
                        }
                        C0731Fd fd = pjVar2.f15943n;
                        if (fd != null) {
                            fd.cancel(false);
                            pjVar2.f15943n = null;
                        }
                        pjVar2.f15941l = null;
                        pjVar2.f15951v.clear();
                        pjVar2.f15952w.clear();
                        pjVar2.f15932b = null;
                        pjVar2.f15933c = null;
                        pjVar2.f15934d = null;
                        pjVar2.f15935e = null;
                        pjVar2.f15938h = null;
                        pjVar2.f15944o = null;
                        pjVar2.f15945p = null;
                        pjVar2.f15946q = null;
                        pjVar2.f15948s = null;
                        pjVar2.f15949t = null;
                        pjVar2.f15950u = null;
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                            break;
                        }
                    }
                }
                return;
        }
    }
}
