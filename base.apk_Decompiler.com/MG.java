package com.google.android.gms.internal.ads;

import B2.C0044k0;
import M1.C0153n;
import android.content.Context;
import android.media.Spatializer;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class MG {

    /* renamed from: i  reason: collision with root package name */
    public static final Bu f10805i = new Bu(new C1845w2(6));

    /* renamed from: a  reason: collision with root package name */
    public UD f10806a;

    /* renamed from: b  reason: collision with root package name */
    public VG f10807b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f10808c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final Context f10809d;

    /* renamed from: e  reason: collision with root package name */
    public GG f10810e;

    /* renamed from: f  reason: collision with root package name */
    public C0044k0 f10811f;

    /* renamed from: g  reason: collision with root package name */
    public C1960ym f10812g;

    /* renamed from: h  reason: collision with root package name */
    public final C1945yE f10813h;

    public MG(Context context) {
        Context context2;
        C1945yE yEVar = new C1945yE(17);
        GG gg = GG.f9732C;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.f10809d = context2;
        this.f10813h = yEVar;
        if (gg != null) {
            this.f10810e = gg;
        } else {
            FG fg = new FG(gg);
            fg.a(gg);
            this.f10810e = new GG(fg);
        }
        this.f10812g = C1960ym.f17882b;
        if (this.f10810e.f9739x && context == null) {
            Ih.M("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static int a(WG wg, String str, boolean z3) {
        if (!TextUtils.isEmpty(str) && str.equals(wg.f12545d)) {
            return 4;
        }
        String b6 = b(str);
        String b7 = b(wg.f12545d);
        if (b7 == null || b6 == null) {
            if (!z3 || b7 != null) {
                return 0;
            }
            return 1;
        } else if (b7.startsWith(b6) || b6.startsWith(b7)) {
            return 3;
        } else {
            int i6 = So.f11890a;
            if (b7.split("-", 2)[0].equals(b6.split("-", 2)[0])) {
                return 2;
            }
            return 0;
        }
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static final Pair f(int i6, C0153n nVar, int[][][] iArr, JG jg, Comparator comparator) {
        Object obj;
        C0153n nVar2 = nVar;
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (i7 < 2) {
            if (i6 == ((int[]) nVar2.f3022s)[i7]) {
                C1903xG xGVar = ((C1903xG[]) nVar2.f3023t)[i7];
                int i8 = 0;
                while (i8 < xGVar.f17567a) {
                    C0707Ca a6 = xGVar.a(i8);
                    C0960bv b6 = jg.b(i7, a6, iArr[i7][i8]);
                    int i9 = a6.f9127a;
                    boolean[] zArr = new boolean[i9];
                    int i10 = 0;
                    while (i10 < i9) {
                        int i11 = i10 + 1;
                        KG kg = (KG) b6.get(i10);
                        int a7 = kg.a();
                        if (!zArr[i10] && a7 != 0) {
                            if (a7 == 1) {
                                obj = Mu.r(kg);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(kg);
                                int i12 = i11;
                                while (i12 < i9) {
                                    KG kg2 = (KG) b6.get(i12);
                                    if (kg2.a() == 2 && kg.b(kg2)) {
                                        arrayList2.add(kg2);
                                        zArr[i12] = true;
                                    }
                                    i12++;
                                    C0153n nVar3 = nVar;
                                }
                                obj = arrayList2;
                            }
                            arrayList.add(obj);
                        }
                        C0153n nVar4 = nVar;
                        i10 = i11;
                    }
                    i8++;
                    C0153n nVar5 = nVar;
                }
            }
            JG jg2 = jg;
            i7++;
            nVar2 = nVar;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i13 = 0; i13 < list.size(); i13++) {
            iArr2[i13] = ((KG) list.get(i13)).f10542t;
        }
        KG kg3 = (KG) list.get(0);
        return Pair.create(new NG(kg3.f10541s, iArr2), Integer.valueOf(kg3.f10540r));
    }

    public final void c() {
        C0044k0 k0Var;
        Spatializer spatializer;
        HG hg;
        Handler handler;
        if (!(So.f11890a < 32 || (k0Var = this.f10811f) == null || (spatializer = (Spatializer) k0Var.f1197s) == null || (hg = (HG) k0Var.f1200v) == null || (handler = (Handler) k0Var.f1199u) == null)) {
            spatializer.removeOnSpatializerStateChangedListener(hg);
            handler.removeCallbacksAndMessages((Object) null);
        }
        this.f10806a = null;
        this.f10807b = null;
    }

    public final void d(C1960ym ymVar) {
        if (!this.f10812g.equals(ymVar)) {
            this.f10812g = ymVar;
            e();
        }
    }

    public final void e() {
        boolean z3;
        UD ud;
        C0044k0 k0Var;
        synchronized (this.f10808c) {
            try {
                z3 = false;
                if (this.f10810e.f9739x && So.f11890a >= 32 && (k0Var = this.f10811f) != null && k0Var.f1198t) {
                    z3 = true;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (z3 && (ud = this.f10806a) != null) {
            ud.f12158y.c(10);
        }
    }
}
