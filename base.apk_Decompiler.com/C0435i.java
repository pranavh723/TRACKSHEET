package W1;

import M1.r;
import Q1.j;
import android.net.Uri;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.C0813Rb;
import com.google.android.gms.internal.ads.C0827Tb;
import com.google.android.gms.internal.ads.C1531ow;
import com.google.android.gms.internal.ads.C1745tr;
import com.google.android.gms.internal.ads.H7;
import com.google.android.gms.internal.ads.Qr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import y0.C2940c;

/* renamed from: W1.i  reason: case insensitive filesystem */
public final class C0435i implements C1531ow {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f6293r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0827Tb f6294s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ boolean f6295t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ C0436j f6296u;

    public /* synthetic */ C0435i(C0436j jVar, C0827Tb tb, boolean z3, int i6) {
        this.f6293r = i6;
        this.f6294s = tb;
        this.f6295t = z3;
        this.f6296u = jVar;
    }

    public final void p(Object obj) {
        C0436j jVar;
        switch (this.f6293r) {
            case 0:
                C0436j jVar2 = this.f6296u;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    C0813Rb rb = (C0813Rb) this.f6294s;
                    Parcel R6 = rb.R();
                    R6.writeTypedList(arrayList);
                    rb.U2(R6, 1);
                    if (!jVar2.E) {
                        if (!this.f6295t) {
                            return;
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Uri uri = (Uri) it.next();
                        boolean i42 = C0436j.i4(uri, jVar2.f6315Q, jVar2.f6316R);
                        Qr qr = jVar2.f6304D;
                        if (i42) {
                            qr.b(C0436j.k4(uri, jVar2.f6312N, "1").toString(), (C2940c) null, (C1745tr) null);
                        } else {
                            if (((Boolean) r.f3035d.f3038c.a(H7.h7)).booleanValue()) {
                                qr.b(uri.toString(), (C2940c) null, (C1745tr) null);
                            }
                        }
                    }
                    return;
                } catch (RemoteException e4) {
                    j.g("", e4);
                    return;
                }
            default:
                List<Uri> list = (List) obj;
                try {
                    Iterator it2 = list.iterator();
                    while (true) {
                        boolean hasNext = it2.hasNext();
                        jVar = this.f6296u;
                        if (hasNext) {
                            if (C0436j.i4((Uri) it2.next(), jVar.f6313O, jVar.f6314P)) {
                                jVar.f6309K.getAndIncrement();
                            }
                        }
                    }
                    C0813Rb rb2 = (C0813Rb) this.f6294s;
                    Parcel R7 = rb2.R();
                    R7.writeTypedList(list);
                    rb2.U2(R7, 1);
                    if (!jVar.f6305F) {
                        if (!this.f6295t) {
                            return;
                        }
                    }
                    for (Uri uri2 : list) {
                        boolean i43 = C0436j.i4(uri2, jVar.f6313O, jVar.f6314P);
                        Qr qr2 = jVar.f6304D;
                        if (i43) {
                            qr2.b(C0436j.k4(uri2, jVar.f6312N, "1").toString(), (C2940c) null, (C1745tr) null);
                        } else {
                            if (((Boolean) r.f3035d.f3038c.a(H7.h7)).booleanValue()) {
                                qr2.b(uri2.toString(), (C2940c) null, (C1745tr) null);
                            }
                        }
                    }
                    return;
                } catch (RemoteException e6) {
                    j.g("", e6);
                    return;
                }
        }
    }

    public final void t(Throwable th) {
        switch (this.f6293r) {
            case 0:
                try {
                    C0827Tb tb = this.f6294s;
                    C0813Rb rb = (C0813Rb) tb;
                    Parcel R6 = rb.R();
                    R6.writeString("Internal error: " + th.getMessage());
                    rb.U2(R6, 2);
                    return;
                } catch (RemoteException e4) {
                    j.g("", e4);
                    return;
                }
            default:
                try {
                    C0827Tb tb2 = this.f6294s;
                    C0813Rb rb2 = (C0813Rb) tb2;
                    Parcel R7 = rb2.R();
                    R7.writeString("Internal error: " + th.getMessage());
                    rb2.U2(R7, 2);
                    return;
                } catch (RemoteException e6) {
                    j.g("", e6);
                    return;
                }
        }
    }
}
