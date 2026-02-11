package p0;

import B2.C0085y0;
import C5.o;
import N2.c;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import c5.C0686c;
import m0.C2397a;
import m0.C2398b;
import q2.C2600e;
import r0.b;
import r0.e;
import r0.h;
import x5.C2931v;
import x5.E;

/* renamed from: p0.b  reason: case insensitive filesystem */
public final class C2569b {

    /* renamed from: a  reason: collision with root package name */
    public final h f21123a;

    public C2569b(h hVar) {
        this.f21123a = hVar;
    }

    public static final C2569b a(Context context) {
        int i6;
        e eVar;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = Build.VERSION.SDK_INT;
        C2398b bVar = C2398b.f20533a;
        int i12 = 0;
        if (i11 >= 33) {
            i6 = bVar.a();
        } else {
            i6 = 0;
        }
        if (i6 >= 11) {
            Object systemService = context.getSystemService(C0085y0.C());
            n5.h.d("context.getSystemService…opicsManager::class.java)", systemService);
            eVar = new e(C0085y0.n(systemService), 2);
        } else {
            if (i11 >= 33) {
                i7 = bVar.a();
            } else {
                i7 = 0;
            }
            if (i7 >= 5) {
                Object systemService2 = context.getSystemService(C0085y0.C());
                n5.h.d("context.getSystemService…opicsManager::class.java)", systemService2);
                eVar = new e(C0085y0.n(systemService2), 4);
            } else {
                if (i11 >= 33) {
                    i8 = bVar.a();
                } else {
                    i8 = 0;
                }
                if (i8 == 4) {
                    Object systemService3 = context.getSystemService(C0085y0.C());
                    n5.h.d("context.getSystemService…opicsManager::class.java)", systemService3);
                    eVar = new e(C0085y0.n(systemService3), 3);
                } else {
                    C2397a aVar = C2397a.f20532a;
                    if (i11 == 31 || i11 == 32) {
                        i9 = aVar.a();
                    } else {
                        i9 = 0;
                    }
                    if (i9 >= 11) {
                        try {
                            TopicsManager m6 = TopicsManager.get(context);
                            n5.h.d("get(context)", m6);
                            eVar = new e(m6, 0);
                        } catch (NoClassDefFoundError unused) {
                            StringBuilder sb = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                            int i13 = Build.VERSION.SDK_INT;
                            if (i13 == 31 || i13 == 32) {
                                i12 = aVar.a();
                            }
                            sb.append(i12);
                            Log.d("TopicsManager", sb.toString());
                        }
                    } else {
                        if (i11 == 31 || i11 == 32) {
                            i10 = aVar.a();
                        } else {
                            i10 = 0;
                        }
                        if (i10 >= 9) {
                            try {
                                TopicsManager m7 = TopicsManager.get(context);
                                n5.h.d("get(context)", m7);
                                eVar = new e(m7, 1);
                            } catch (NoClassDefFoundError unused2) {
                                StringBuilder sb2 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                                int i14 = Build.VERSION.SDK_INT;
                                if (i14 == 31 || i14 == 32) {
                                    i12 = aVar.a();
                                }
                                sb2.append(i12);
                                Log.d("TopicsManager", sb2.toString());
                            }
                        }
                        eVar = null;
                    }
                }
            }
        }
        if (eVar != null) {
            return new C2569b(eVar);
        }
        return null;
    }

    public c b(b bVar) {
        n5.h.e("request", bVar);
        E5.e eVar = E.f22977a;
        return C2600e.a(C2931v.d(C2931v.b(o.f1735a), new C2568a(this, bVar, (C0686c) null)));
    }
}
