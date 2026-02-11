package com.google.android.gms.ads.internal.util;

import C.I;
import N1.a;
import P1.w;
import P5.m;
import Q1.j;
import Y0.B;
import Y0.C0459b;
import Y0.C0462e;
import Y0.C0468k;
import Y0.D;
import Y0.E;
import Z0.v;
import Z4.l;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Parcel;
import android.support.v4.media.session.b;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.internal.ads.E5;
import com.google.android.gms.internal.ads.F5;
import g1.r;
import h1.g;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import n5.h;
import p2.C2573a;
import p2.C2574b;

public class WorkManagerUtil extends E5 implements w {
    public WorkManagerUtil() {
        super("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [Y0.C, java.lang.Object] */
    public static void c4(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            C0459b bVar = new C0459b(new Object());
            h.e("context", applicationContext);
            synchronized (v.f7091m) {
                v vVar = v.f7089k;
                if (vVar != null) {
                    if (v.f7090l != null) {
                        throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                    }
                }
                if (vVar == null) {
                    Context applicationContext2 = applicationContext.getApplicationContext();
                    if (v.f7090l == null) {
                        v.f7090l = m.i(applicationContext2, bVar);
                    }
                    v.f7089k = v.f7090l;
                }
            }
        } catch (IllegalStateException unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            C2573a L12 = C2574b.L1(parcel.readStrongBinder());
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            F5.b(parcel);
            boolean zzf = zzf(L12, readString, readString2);
            parcel2.writeNoException();
            parcel2.writeInt(zzf ? 1 : 0);
            return true;
        } else if (i6 == 2) {
            C2573a L13 = C2574b.L1(parcel.readStrongBinder());
            F5.b(parcel);
            zze(L13);
            parcel2.writeNoException();
            return true;
        } else if (i6 != 3) {
            return false;
        } else {
            F5.b(parcel);
            boolean zzg = zzg(C2574b.L1(parcel.readStrongBinder()), (a) F5.a(parcel, a.CREATOR));
            parcel2.writeNoException();
            parcel2.writeInt(zzg ? 1 : 0);
            return true;
        }
    }

    public final void zze(C2573a aVar) {
        Context context = (Context) C2574b.j2(aVar);
        c4(context);
        try {
            h.e("context", context);
            v z3 = v.z(context);
            z3.x("offline_ping_sender_work");
            B b6 = B.f6749r;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            C0462e eVar = new C0462e(new g((NetworkRequest) null), B.f6750s, false, false, false, false, -1, -1, l.n0(linkedHashSet));
            I i6 = new I(OfflinePingSender.class);
            ((r) i6.f1541c).j = eVar;
            z3.m((E) ((D) i6.b("offline_ping_sender_work")).d());
        } catch (IllegalStateException e4) {
            j.j("Failed to instantiate WorkManager.", e4);
        }
    }

    public final boolean zzf(C2573a aVar, String str, String str2) {
        return zzg(aVar, new a(str, str2, ""));
    }

    public final boolean zzg(C2573a aVar, a aVar2) {
        Context context = (Context) C2574b.j2(aVar);
        c4(context);
        B b6 = B.f6749r;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C0462e eVar = new C0462e(new g((NetworkRequest) null), B.f6750s, false, false, false, false, -1, -1, l.n0(linkedHashSet));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("uri", aVar2.f3367r);
        linkedHashMap.put("gws_query_id", aVar2.f3368s);
        linkedHashMap.put("image_url", aVar2.f3369t);
        C0468k kVar = new C0468k(linkedHashMap);
        b.L(kVar);
        I i6 = new I(OfflineNotificationPoster.class);
        ((r) i6.f1541c).j = eVar;
        ((r) i6.f1541c).f19573e = kVar;
        E e4 = (E) ((D) i6.b("offline_notification_work")).d();
        try {
            h.e("context", context);
            v.z(context).m(e4);
            return true;
        } catch (IllegalStateException e6) {
            j.j("Failed to instantiate WorkManager.", e6);
            return false;
        }
    }
}
