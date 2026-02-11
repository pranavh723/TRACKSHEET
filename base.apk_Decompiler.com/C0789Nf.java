package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import N2.c;
import P1.F;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import b2.C0624b;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import r0.d;

/* renamed from: com.google.android.gms.internal.ads.Nf  reason: case insensitive filesystem */
public final /* synthetic */ class C0789Nf implements C1093ew {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11125a;

    public /* synthetic */ C0789Nf(int i6) {
        this.f11125a = i6;
    }

    /* JADX WARNING: type inference failed for: r10v38, types: [java.util.AbstractCollection, java.util.List] */
    public final c k(Object obj) {
        switch (this.f11125a) {
            case 0:
                Throwable th = (Throwable) obj;
                if (((Boolean) r.f3035d.f3038c.a(H7.fa)).booleanValue()) {
                    m.f2706B.f2714g.i("GetTopicsApiWithRecordObservationActionHandlerUnsampled", th);
                } else {
                    m.f2706B.f2714g.g("GetTopicsApiWithRecordObservationActionHandler", th);
                }
                Ku ku = Mu.f10874s;
                return C7.t0(new r0.c(C0960bv.f13573v));
            case 1:
                F.n("Error during loading assets.", (Exception) obj);
                return C1662rw.f16339s;
            case 2:
                Throwable th2 = (ExecutionException) obj;
                if (th2.getCause() != null) {
                    th2 = th2.getCause();
                }
                return C7.o0(th2);
            case 3:
                TimeoutException timeoutException = (TimeoutException) obj;
                return C7.o0(new Ll(5));
            case 4:
                InputStream inputStream = (InputStream) obj;
                return C1662rw.f16339s;
            case 5:
                return C7.t0(((C1171gm) obj).f14298a);
            case 6:
                Throwable th3 = (ExecutionException) obj;
                if (th3.getCause() != null) {
                    th3 = th3.getCause();
                }
                return C7.o0(th3);
            case 7:
                ParcelFileDescriptor[] createPipe = ParcelFileDescriptor.createPipe();
                ParcelFileDescriptor parcelFileDescriptor = createPipe[0];
                C0724Ed.f9481a.execute(new Km(7, (InputStream) obj, createPipe[1]));
                return C7.t0(parcelFileDescriptor);
            case 8:
                return C7.t0(new C1918xo((String) obj, 1));
            case 9:
                if (((Throwable) obj) instanceof TimeoutException) {
                    return C7.t0(new C1918xo(Integer.toString(17), 1));
                }
                return C7.t0(new C1918xo((String) null, 1));
            case 10:
                C0624b bVar = (C0624b) obj;
                if (bVar == null) {
                    return C7.t0(new Io((String) null, -1, 0));
                }
                return C7.t0(new Io(bVar.f8430a, bVar.f8431b, 0));
            case 11:
                r0.c cVar = (r0.c) obj;
                if (cVar == null) {
                    return C7.t0(new Io("", 1, 2));
                }
                C1679sC w6 = C1723tC.w();
                for (d dVar : cVar.f21242a) {
                    C1592qC w7 = C1635rC.w();
                    int i6 = dVar.f21246c;
                    w7.d();
                    ((C1635rC) w7.f17338s).zzc = i6;
                    w7.d();
                    ((C1635rC) w7.f17338s).zzd = dVar.f21245b;
                    w7.d();
                    ((C1635rC) w7.f17338s).zze = dVar.f21244a;
                    w6.d();
                    C1723tC.x((C1723tC) w6.f17338s, (C1635rC) w7.b());
                }
                return C7.t0(new Io(Base64.encodeToString(((C1723tC) w6.b()).d(), 1), 1, 2));
            case 12:
                C0624b bVar2 = (C0624b) obj;
                if (bVar2 == null) {
                    return C7.t0(new Io((String) null, -1, 3));
                }
                return C7.t0(new Io(bVar2.f8430a, bVar2.f8431b, 3));
            case 13:
                C1000cr crVar = (C1000cr) obj;
                return C1662rw.f16339s;
            default:
                Exception exc = (Exception) ((Throwable) obj);
                return C7.t0("");
        }
    }
}
