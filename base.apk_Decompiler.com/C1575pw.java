package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0159q;
import M1.r;
import P1.H;
import Q1.e;
import Q1.j;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import i2.y;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.pw  reason: case insensitive filesystem */
public final class C1575pw implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f16000r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f16001s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f16002t;

    public /* synthetic */ C1575pw(int i6, Object obj, Object obj2) {
        this.f16000r = i6;
        this.f16001s = obj;
        this.f16002t = obj2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0035, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a() {
        /*
            r5 = this;
            com.google.android.gms.internal.ads.tt r0 = new com.google.android.gms.internal.ads.tt
            java.lang.Object r1 = r5.f16001s
            com.google.android.gms.internal.ads.Re r1 = (com.google.android.gms.internal.ads.C0816Re) r1
            r2 = 13
            r0.<init>(r2, r1)
            java.lang.Object r1 = r5.f16002t
            com.google.android.gms.internal.ads.Lm r1 = (com.google.android.gms.internal.ads.Lm) r1
            monitor-enter(r1)
            M1.n r2 = r1.f10721f     // Catch:{ all -> 0x0032 }
            if (r2 == 0) goto L_0x0034
            com.google.android.gms.internal.ads.Ke r3 = r1.f10719d     // Catch:{ all -> 0x0032 }
            if (r3 == 0) goto L_0x0034
            L1.m r3 = L1.m.f2706B     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.Fi r3 = r3.f2729w     // Catch:{ all -> 0x0032 }
            r3.getClass()     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.Km r3 = new com.google.android.gms.internal.ads.Km     // Catch:{ all -> 0x0032 }
            r4 = 1
            r3.<init>(r4, r2, r0)     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.Fi.u(r3)     // Catch:{ all -> 0x0032 }
            r0 = 0
            r1.f10721f = r0     // Catch:{ all -> 0x0032 }
            com.google.android.gms.internal.ads.Ke r2 = r1.f10719d     // Catch:{ all -> 0x0032 }
            r2.K0(r0)     // Catch:{ all -> 0x0032 }
            monitor-exit(r1)
            return
        L_0x0032:
            r0 = move-exception
            goto L_0x0036
        L_0x0034:
            monitor-exit(r1)
            return
        L_0x0036:
            monitor-exit(r1)     // Catch:{ all -> 0x0032 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1575pw.a():void");
    }

    private final void b() {
        View view;
        boolean z3;
        C1913xj xjVar = (C1913xj) this.f16001s;
        C1562pj pjVar = xjVar.f17635d;
        synchronized (pjVar) {
            view = pjVar.f15944o;
        }
        if (view != null) {
            if (((ViewGroup) this.f16002t) != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            int g6 = pjVar.g();
            Dq dq = xjVar.f17633b;
            H h6 = xjVar.f17632a;
            if (g6 == 2 || pjVar.g() == 1) {
                h6.e(dq.f9376f, String.valueOf(pjVar.g()), z3);
            } else if (pjVar.g() == 6) {
                h6.e(dq.f9376f, "2", z3);
                h6.e(dq.f9376f, "1", z3);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.Ij, com.google.android.gms.internal.ads.E5] */
    /* JADX WARNING: type inference failed for: r11v1, types: [com.google.android.gms.internal.ads.A8, android.widget.RelativeLayout, android.view.View, android.view.ViewGroup] */
    private final void c() {
        ViewGroup viewGroup;
        View view;
        View view2;
        ViewGroup viewGroup2;
        J8 j8;
        Drawable drawable;
        C0767Ke ke;
        C0767Ke ke2;
        C1913xj xjVar = (C1913xj) this.f16001s;
        boolean e4 = xjVar.f17634c.e();
        ? r22 = (E5) this.f16002t;
        Context context = null;
        if (e4 || xjVar.f17634c.d()) {
            String[] strArr = {"1098", "3011"};
            int i6 = 0;
            while (true) {
                if (i6 >= 2) {
                    break;
                }
                View N6 = r22.N(strArr[i6]);
                if (N6 != null && (N6 instanceof ViewGroup)) {
                    viewGroup = (ViewGroup) N6;
                    break;
                }
                i6++;
            }
        }
        viewGroup = null;
        Context context2 = r22.c().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        C1562pj pjVar = xjVar.f17635d;
        synchronized (pjVar) {
            view = pjVar.f15934d;
        }
        if (view != null) {
            synchronized (pjVar) {
                view2 = pjVar.f15934d;
            }
            D8 d8 = xjVar.f17640i;
            if (d8 != null && viewGroup == null) {
                C1913xj.b(layoutParams, d8.f9307v);
                view2.setLayoutParams(layoutParams);
                viewGroup = null;
            }
        } else if (!(pjVar.j() instanceof C1983z8)) {
            view2 = null;
        } else {
            C1983z8 z8Var = (C1983z8) pjVar.j();
            if (viewGroup == null) {
                C1913xj.b(layoutParams, z8Var.f17986y);
                viewGroup = null;
            }
            ? relativeLayout = new RelativeLayout(context2);
            y.h(z8Var);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(A8.f8731s, (RectF) null, (float[]) null));
            shapeDrawable.getPaint().setColor(z8Var.f17982u);
            relativeLayout.setLayoutParams(layoutParams);
            relativeLayout.setBackground(shapeDrawable);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            String str = z8Var.f17979r;
            if (!TextUtils.isEmpty(str)) {
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                TextView textView = new TextView(context2);
                textView.setLayoutParams(layoutParams3);
                textView.setId(1195835393);
                textView.setTypeface(Typeface.DEFAULT);
                textView.setText(str);
                textView.setTextColor(z8Var.f17983v);
                textView.setTextSize((float) z8Var.f17984w);
                e eVar = C0159q.f3029f.f3030a;
                textView.setPadding(e.o(context2, 4), 0, e.l(context2.getResources().getDisplayMetrics(), 4), 0);
                relativeLayout.addView(textView);
                layoutParams2.addRule(1, textView.getId());
            }
            ImageView imageView = new ImageView(context2);
            imageView.setLayoutParams(layoutParams2);
            imageView.setId(1195835394);
            ArrayList arrayList = z8Var.f17980s;
            if (arrayList != null && arrayList.size() > 1) {
                relativeLayout.f8732r = new AnimationDrawable();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        relativeLayout.f8732r.addFrame((Drawable) C2574b.j2(((B8) it.next()).c()), z8Var.f17985x);
                    } catch (Exception e6) {
                        j.g("Error while getting drawable.", e6);
                    }
                }
                imageView.setBackground(relativeLayout.f8732r);
            } else if (arrayList.size() == 1) {
                try {
                    imageView.setImageDrawable((Drawable) C2574b.j2(((B8) arrayList.get(0)).c()));
                } catch (Exception e7) {
                    j.g("Error while getting drawable.", e7);
                }
            }
            relativeLayout.addView(imageView);
            relativeLayout.setContentDescription((CharSequence) r.f3035d.f3038c.a(H7.f9924P3));
            view2 = relativeLayout;
        }
        if (view2 != null) {
            if (view2.getParent() instanceof ViewGroup) {
                ((ViewGroup) view2.getParent()).removeView(view2);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(view2);
            } else {
                RelativeLayout relativeLayout2 = new RelativeLayout(r22.c().getContext());
                relativeLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                relativeLayout2.addView(view2);
                FrameLayout g6 = r22.g();
                if (g6 != null) {
                    g6.addView(relativeLayout2);
                }
            }
            r22.O(view2, r22.k());
        }
        C0960bv bvVar = C1869wj.f17386G;
        int i7 = bvVar.f13575u;
        int i8 = 0;
        while (true) {
            if (i8 >= i7) {
                viewGroup2 = null;
                break;
            }
            View N7 = r22.N((String) bvVar.get(i8));
            i8++;
            if (N7 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) N7;
                break;
            }
        }
        xjVar.f17639h.execute(new C1575pw(21, xjVar, viewGroup2));
        if (viewGroup2 != null) {
            if (!xjVar.c(viewGroup2, true)) {
                D7 d7 = H7.K9;
                r rVar = r.f3035d;
                if (!((Boolean) rVar.f3038c.a(d7)).booleanValue() || !xjVar.c(viewGroup2, false)) {
                    viewGroup2.removeAllViews();
                    View c2 = r22.c();
                    if (c2 != null) {
                        context = c2.getContext();
                    }
                    if (context != null) {
                        C1474nj njVar = xjVar.j;
                        synchronized (njVar) {
                            j8 = njVar.f15420a;
                        }
                        if (j8 != null) {
                            try {
                                C2573a d6 = j8.d();
                                if (d6 != null && (drawable = (Drawable) C2574b.j2(d6)) != null) {
                                    ImageView imageView2 = new ImageView(context);
                                    imageView2.setImageDrawable(drawable);
                                    C2573a i9 = r22.i();
                                    if (i9 != null) {
                                        if (((Boolean) rVar.f3038c.a(H7.f9953T5)).booleanValue()) {
                                            imageView2.setScaleType((ImageView.ScaleType) C2574b.j2(i9));
                                            imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                                            viewGroup2.addView(imageView2);
                                        }
                                    }
                                    imageView2.setScaleType(C1913xj.f17631k);
                                    imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                                    viewGroup2.addView(imageView2);
                                }
                            } catch (RemoteException unused) {
                                j.i("Could not get main image drawable");
                            }
                        }
                    }
                } else {
                    synchronized (pjVar) {
                        ke = pjVar.j;
                    }
                    if (ke != null) {
                        synchronized (pjVar) {
                            ke2 = pjVar.j;
                        }
                        ke2.z(new Xi((Ij) r22, viewGroup2));
                    }
                }
            } else if (pjVar.m() != null) {
                pjVar.m().z(new Xi((Ij) r22, viewGroup2));
            }
        }
    }

    /* JADX WARNING: type inference failed for: r4v5, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv] */
    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processExcHandler(RegionMaker.java:1043)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:975)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x013a A[Catch:{ RemoteException -> 0x0153 }] */
    private final void d() {
        /*
            r17 = this;
            r1 = r17
            java.lang.Object r0 = r1.f16001s
            com.google.android.gms.internal.ads.tt r0 = (com.google.android.gms.internal.ads.C1747tt) r0
            java.lang.Object r0 = r0.f16815s
            r6 = r0
            com.google.android.gms.internal.ads.rl r6 = (com.google.android.gms.internal.ads.C1651rl) r6
            java.lang.Object r0 = r1.f16002t
            java.lang.String r0 = (java.lang.String) r0
            android.content.Context r2 = r6.f16288f
            r10 = 5
            com.google.android.gms.internal.ads.pr r11 = com.google.android.gms.internal.ads.J7.e(r2, r10)
            r11.d()
            java.util.ArrayList r13 = new java.util.ArrayList     // Catch:{ JSONException -> 0x011a }
            r13.<init>()     // Catch:{ JSONException -> 0x011a }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x011a }
            r2.<init>(r0)     // Catch:{ JSONException -> 0x011a }
            java.lang.String r0 = "initializer_settings"
            org.json.JSONObject r0 = r2.getJSONObject(r0)     // Catch:{ JSONException -> 0x011a }
            java.lang.String r2 = "config"
            org.json.JSONObject r14 = r0.getJSONObject(r2)     // Catch:{ JSONException -> 0x011a }
            java.util.Iterator r15 = r14.keys()     // Catch:{ JSONException -> 0x011a }
        L_0x0033:
            boolean r0 = r15.hasNext()     // Catch:{ JSONException -> 0x011a }
            if (r0 == 0) goto L_0x015f
            java.lang.Object r0 = r15.next()     // Catch:{ JSONException -> 0x011a }
            r9 = r0
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ JSONException -> 0x011a }
            android.content.Context r0 = r6.f16288f     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.pr r7 = com.google.android.gms.internal.ads.J7.e(r0, r10)     // Catch:{ JSONException -> 0x011a }
            r7.d()     // Catch:{ JSONException -> 0x011a }
            r7.H(r9)     // Catch:{ JSONException -> 0x011a }
            java.lang.Object r8 = new java.lang.Object     // Catch:{ JSONException -> 0x011a }
            r8.<init>()     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.Fd r5 = new com.google.android.gms.internal.ads.Fd     // Catch:{ JSONException -> 0x011a }
            r5.<init>()     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9929Q1     // Catch:{ JSONException -> 0x011a }
            M1.r r2 = M1.r.f3035d     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c     // Catch:{ JSONException -> 0x011a }
            java.lang.Object r0 = r2.a(r0)     // Catch:{ JSONException -> 0x011a }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ JSONException -> 0x011a }
            long r2 = r0.longValue()     // Catch:{ JSONException -> 0x011a }
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ JSONException -> 0x011a }
            java.util.concurrent.ScheduledExecutorService r4 = r6.f16292k     // Catch:{ JSONException -> 0x011a }
            N2.c r0 = com.google.android.gms.internal.ads.C7.F0(r5, r2, r0, r4)     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.dl r2 = r6.f16293l     // Catch:{ JSONException -> 0x011a }
            r2.b(r9)     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.ri r2 = r6.f16296o     // Catch:{ JSONException -> 0x011a }
            r2.C(r9)     // Catch:{ JSONException -> 0x011a }
            L1.m r2 = L1.m.f2706B     // Catch:{ JSONException -> 0x011a }
            m2.a r2 = r2.j     // Catch:{ JSONException -> 0x011a }
            r2.getClass()     // Catch:{ JSONException -> 0x011a }
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.pl r2 = new com.google.android.gms.internal.ads.pl     // Catch:{ JSONException -> 0x011a }
            r2.<init>(r3, r5, r6, r7, r8, r9)     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.vw r10 = r6.f16291i     // Catch:{ JSONException -> 0x011a }
            r0.a(r2, r10)     // Catch:{ JSONException -> 0x011a }
            r13.add(r0)     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.ql r2 = new com.google.android.gms.internal.ads.ql     // Catch:{ JSONException -> 0x011a }
            r2.<init>(r3, r5, r6, r7, r8, r9)     // Catch:{ JSONException -> 0x011a }
            org.json.JSONObject r0 = r14.optJSONObject(r9)     // Catch:{ JSONException -> 0x011a }
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ JSONException -> 0x011a }
            r7.<init>()     // Catch:{ JSONException -> 0x011a }
            if (r0 == 0) goto L_0x00f5
            java.lang.String r3 = "data"
            org.json.JSONArray r0 = r0.getJSONArray(r3)     // Catch:{ JSONException -> 0x00f5 }
            r3 = 0
        L_0x00a7:
            int r4 = r0.length()     // Catch:{ JSONException -> 0x00f5 }
            if (r3 >= r4) goto L_0x00f5
            org.json.JSONObject r4 = r0.getJSONObject(r3)     // Catch:{ JSONException -> 0x00f5 }
            java.lang.String r5 = "format"
            java.lang.String r8 = ""
            java.lang.String r5 = r4.optString(r5, r8)     // Catch:{ JSONException -> 0x00f5 }
            java.lang.String r8 = "data"
            org.json.JSONObject r4 = r4.optJSONObject(r8)     // Catch:{ JSONException -> 0x00f5 }
            android.os.Bundle r8 = new android.os.Bundle     // Catch:{ JSONException -> 0x00f5 }
            r8.<init>()     // Catch:{ JSONException -> 0x00f5 }
            if (r4 == 0) goto L_0x00e6
            java.util.Iterator r10 = r4.keys()     // Catch:{ JSONException -> 0x00f5 }
        L_0x00ca:
            boolean r16 = r10.hasNext()     // Catch:{ JSONException -> 0x00f5 }
            if (r16 == 0) goto L_0x00e6
            java.lang.Object r16 = r10.next()     // Catch:{ JSONException -> 0x00f5 }
            r12 = r16
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ JSONException -> 0x00f5 }
            r16 = r0
            java.lang.String r0 = ""
            java.lang.String r0 = r4.optString(r12, r0)     // Catch:{ JSONException -> 0x00f5 }
            r8.putString(r12, r0)     // Catch:{ JSONException -> 0x00f5 }
            r0 = r16
            goto L_0x00ca
        L_0x00e6:
            r16 = r0
            com.google.android.gms.internal.ads.V9 r0 = new com.google.android.gms.internal.ads.V9     // Catch:{ JSONException -> 0x00f5 }
            r0.<init>(r8, r5)     // Catch:{ JSONException -> 0x00f5 }
            r7.add(r0)     // Catch:{ JSONException -> 0x00f5 }
            int r3 = r3 + 1
            r0 = r16
            goto L_0x00a7
        L_0x00f5:
            java.lang.String r0 = ""
            r3 = 0
            r6.d(r9, r3, r0, r3)     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.Kk r0 = r6.f16290h     // Catch:{ Fq -> 0x011c }
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Fq -> 0x011c }
            r3.<init>()     // Catch:{ Fq -> 0x011c }
            com.google.android.gms.internal.ads.Lq r0 = r0.b(r9, r3)     // Catch:{ Fq -> 0x011c }
            java.util.concurrent.Executor r8 = r6.j     // Catch:{ Fq -> 0x011c }
            r5 = r2
            B2.G0 r2 = new B2.G0     // Catch:{ Fq -> 0x0124 }
            r3 = r6
            r4 = r9
            r6 = r0
            r2.<init>((com.google.android.gms.internal.ads.C1651rl) r3, (java.lang.String) r4, (com.google.android.gms.internal.ads.C1608ql) r5, (com.google.android.gms.internal.ads.Lq) r6, (java.util.ArrayList) r7)     // Catch:{ Fq -> 0x0121, JSONException -> 0x011e }
            r0 = r2
            r6 = r3
            r2 = r5
            r8.execute(r0)     // Catch:{ Fq -> 0x011c }
        L_0x0117:
            r10 = 5
            goto L_0x0033
        L_0x011a:
            r0 = move-exception
            goto L_0x017c
        L_0x011c:
            r0 = move-exception
            goto L_0x0126
        L_0x011e:
            r0 = move-exception
            r6 = r3
            goto L_0x017c
        L_0x0121:
            r0 = move-exception
            r6 = r3
            goto L_0x0125
        L_0x0124:
            r0 = move-exception
        L_0x0125:
            r2 = r5
        L_0x0126:
            java.lang.String r3 = "Failed to create Adapter."
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.Fc     // Catch:{ RemoteException -> 0x0153 }
            M1.r r5 = M1.r.f3035d     // Catch:{ RemoteException -> 0x0153 }
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c     // Catch:{ RemoteException -> 0x0153 }
            java.lang.Object r4 = r5.a(r4)     // Catch:{ RemoteException -> 0x0153 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ RemoteException -> 0x0153 }
            boolean r4 = r4.booleanValue()     // Catch:{ RemoteException -> 0x0153 }
            if (r4 == 0) goto L_0x0155
            java.lang.String r0 = r0.getMessage()     // Catch:{ RemoteException -> 0x0153 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ RemoteException -> 0x0153 }
            r4.<init>()     // Catch:{ RemoteException -> 0x0153 }
            r4.append(r3)     // Catch:{ RemoteException -> 0x0153 }
            java.lang.String r3 = " "
            r4.append(r3)     // Catch:{ RemoteException -> 0x0153 }
            r4.append(r0)     // Catch:{ RemoteException -> 0x0153 }
            java.lang.String r3 = r4.toString()     // Catch:{ RemoteException -> 0x0153 }
            goto L_0x0155
        L_0x0153:
            r0 = move-exception
            goto L_0x0159
        L_0x0155:
            r2.c4(r3)     // Catch:{ RemoteException -> 0x0153 }
            goto L_0x0117
        L_0x0159:
            java.lang.String r2 = ""
            Q1.j.g(r2, r0)     // Catch:{ JSONException -> 0x011a }
            goto L_0x0117
        L_0x015f:
            com.google.android.gms.internal.ads.Mu r0 = com.google.android.gms.internal.ads.Mu.p(r13)     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.E4 r2 = new com.google.android.gms.internal.ads.E4     // Catch:{ JSONException -> 0x011a }
            r3 = 4
            r2.<init>(r3, r6, r11)     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.vw r3 = r6.f16291i     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.iw r4 = new com.google.android.gms.internal.ads.iw     // Catch:{ JSONException -> 0x011a }
            r5 = 0
            r4.<init>(r0, r5, r5)     // Catch:{ JSONException -> 0x011a }
            com.google.android.gms.internal.ads.hw r0 = new com.google.android.gms.internal.ads.hw     // Catch:{ JSONException -> 0x011a }
            r0.<init>(r4, r2, r3)     // Catch:{ JSONException -> 0x011a }
            r4.f14613G = r0     // Catch:{ JSONException -> 0x011a }
            r4.w()     // Catch:{ JSONException -> 0x011a }
            goto L_0x01d5
        L_0x017c:
            java.lang.String r2 = "Malformed CLD response"
            P1.F.n(r2, r0)
            com.google.android.gms.internal.ads.ri r2 = r6.f16296o
            java.lang.String r3 = "MalformedJson"
            r2.e(r3)
            com.google.android.gms.internal.ads.dl r2 = r6.f16293l
            monitor-enter(r2)
            com.google.android.gms.internal.ads.D7 r3 = com.google.android.gms.internal.ads.H7.f10000b2     // Catch:{ all -> 0x01d6 }
            M1.r r4 = M1.r.f3035d     // Catch:{ all -> 0x01d6 }
            com.google.android.gms.internal.ads.F7 r4 = r4.f3038c     // Catch:{ all -> 0x01d6 }
            java.lang.Object r3 = r4.a(r3)     // Catch:{ all -> 0x01d6 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x01d6 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x01d6 }
            if (r3 != 0) goto L_0x019f
            monitor-exit(r2)
            goto L_0x01b7
        L_0x019f:
            java.util.HashMap r3 = r2.e()     // Catch:{ all -> 0x01d6 }
            java.lang.String r4 = "action"
            java.lang.String r5 = "aaia"
            r3.put(r4, r5)     // Catch:{ all -> 0x01d6 }
            java.lang.String r4 = "aair"
            java.lang.String r5 = "MalformedJson"
            r3.put(r4, r5)     // Catch:{ all -> 0x01d6 }
            java.util.ArrayList r4 = r2.f13918b     // Catch:{ all -> 0x01d6 }
            r4.add(r3)     // Catch:{ all -> 0x01d6 }
            monitor-exit(r2)
        L_0x01b7:
            com.google.android.gms.internal.ads.Fd r2 = r6.f16287e
            r2.c(r0)
            java.lang.String r2 = "AdapterInitializer.updateAdapterStatus"
            L1.m r3 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r3 = r3.f2714g
            r3.h(r2, r0)
            com.google.android.gms.internal.ads.ur r2 = r6.f16297p
            r11.g(r0)
            r3 = 0
            r11.f0(r3)
            com.google.android.gms.internal.ads.rr r0 = r11.m()
            r2.b(r0)
        L_0x01d5:
            return
        L_0x01d6:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x01d6 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1575pw.d():void");
    }

    private final void e() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Dl dl = (Dl) this.f16001s;
        String str = (String) this.f16002t;
        Cl cl = dl.f9357t;
        synchronized (cl) {
            try {
                jSONObject = new JSONObject();
                jSONObject.put("platform", "ANDROID");
                if (!TextUtils.isEmpty(cl.f9202k)) {
                    String str2 = cl.f9202k;
                    jSONObject.put("sdkVersion", "afma-sdk-a-v" + str2);
                }
                jSONObject.put("internalSdkVersion", cl.f9201i);
                jSONObject.put("osVersion", Build.VERSION.RELEASE);
                jSONObject.put("adapters", cl.f9196d.a());
                D7 d7 = H7.g9;
                r rVar = r.f3035d;
                if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
                    String str3 = m.f2706B.f2714g.f17594g;
                    if (!TextUtils.isEmpty(str3)) {
                        jSONObject.put("plugin", str3);
                    }
                }
                long j = cl.f9208q;
                m mVar = m.f2706B;
                mVar.j.getClass();
                if (j < System.currentTimeMillis() / 1000) {
                    cl.f9206o = "{}";
                }
                jSONObject.put("networkExtras", cl.f9206o);
                jSONObject.put("adSlots", cl.g());
                jSONObject.put("appInfo", cl.f9197e.f());
                String str4 = mVar.f2714g.d().n().f17214e;
                if (!TextUtils.isEmpty(str4)) {
                    jSONObject.put("cld", new JSONObject(str4));
                }
                if (((Boolean) rVar.f3038c.a(H7.W8)).booleanValue() && (jSONObject2 = cl.f9207p) != null) {
                    String obj = jSONObject2.toString();
                    j.d("Server data: " + obj);
                    jSONObject.put("serverData", cl.f9207p);
                }
                if (((Boolean) rVar.f3038c.a(H7.V8)).booleanValue()) {
                    jSONObject.put("openAction", cl.f9213v);
                    jSONObject.put("gesture", cl.f9209r);
                }
                jSONObject.put("isGamRegisteredTestDevice", mVar.f2720n.n());
                e eVar = C0159q.f3029f.f3030a;
                jSONObject.put("isSimulator", e.m());
                if (((Boolean) rVar.f3038c.a(H7.i9)).booleanValue()) {
                    jSONObject.put("uiStorage", new JSONObject(cl.f9215x));
                }
                if (!TextUtils.isEmpty((CharSequence) rVar.f3038c.a(H7.k9))) {
                    jSONObject.put("gmaDisk", (JSONObject) cl.f9200h.f14407b);
                }
                if (!TextUtils.isEmpty((CharSequence) rVar.f3038c.a(H7.j9))) {
                    jSONObject.put("userDisk", (JSONObject) cl.f9199g.f14407b);
                }
            } catch (JSONException e4) {
                m.f2706B.f2714g.g("Inspector.toJson", e4);
                j.j("Ad inspector encountered an error", e4);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put("redirectUrl", str);
            } catch (JSONException unused) {
            }
        }
        dl.f9358u.h("window.inspectorInfo", jSONObject.toString());
    }

    /* JADX WARNING: type inference failed for: r6v6, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: type inference failed for: r6v8, types: [com.google.android.gms.internal.ads.I5] */
    /* JADX WARNING: type inference failed for: r4v16, types: [java.lang.Object, B2.j0] */
    /* JADX WARNING: type inference failed for: r2v43, types: [N0.h, java.lang.Object] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:237:0x05ec, code lost:
        if (r2 == 0) goto L_0x05ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x0605, code lost:
        r0.f12350u.d(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:328:?, code lost:
        return;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0069 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r18 = this;
            r1 = r18
            r0 = 3
            r2 = 7
            r3 = 5
            r4 = 29
            r5 = 2
            r6 = 0
            r7 = 0
            r8 = 1
            int r9 = r1.f16000r
            switch(r9) {
                case 0: goto L_0x067c;
                case 1: goto L_0x065c;
                case 2: goto L_0x0633;
                case 3: goto L_0x061d;
                case 4: goto L_0x056e;
                case 5: goto L_0x055c;
                case 6: goto L_0x04fe;
                case 7: goto L_0x0391;
                case 8: goto L_0x037f;
                case 9: goto L_0x0373;
                case 10: goto L_0x031f;
                case 11: goto L_0x02fe;
                case 12: goto L_0x01d8;
                case 13: goto L_0x01c8;
                case 14: goto L_0x01c4;
                case 15: goto L_0x01b8;
                case 16: goto L_0x01a8;
                case 17: goto L_0x0188;
                case 18: goto L_0x015e;
                case 19: goto L_0x0124;
                case 20: goto L_0x010a;
                case 21: goto L_0x0106;
                case 22: goto L_0x0102;
                case 23: goto L_0x00ef;
                case 24: goto L_0x00d8;
                case 25: goto L_0x00d4;
                case 26: goto L_0x00d0;
                case 27: goto L_0x00b5;
                case 28: goto L_0x008c;
                default: goto L_0x0010;
            }
        L_0x0010:
            java.lang.Object r9 = r1.f16001s
            B2.i2 r9 = (B2.i2) r9
            java.lang.Object r10 = r1.f16002t
            android.content.Context r10 = (android.content.Context) r10
            java.lang.String r11 = "connectivity"
            java.lang.Object r11 = r10.getSystemService(r11)
            android.net.ConnectivityManager r11 = (android.net.ConnectivityManager) r11
            if (r11 != 0) goto L_0x0024
        L_0x0022:
            r0 = r7
            goto L_0x005f
        L_0x0024:
            android.net.NetworkInfo r11 = r11.getActiveNetworkInfo()     // Catch:{ SecurityException -> 0x0022 }
            if (r11 == 0) goto L_0x0030
            boolean r12 = r11.isConnected()
            if (r12 != 0) goto L_0x0032
        L_0x0030:
            r0 = r8
            goto L_0x005f
        L_0x0032:
            int r12 = r11.getType()
            r13 = 9
            r14 = 6
            r15 = 4
            if (r12 == 0) goto L_0x004f
            if (r12 == r8) goto L_0x004d
            if (r12 == r15) goto L_0x004f
            if (r12 == r3) goto L_0x004f
            if (r12 == r14) goto L_0x004b
            if (r12 == r13) goto L_0x0049
            r0 = 8
            goto L_0x005f
        L_0x0049:
            r0 = r2
            goto L_0x005f
        L_0x004b:
            r0 = r3
            goto L_0x005f
        L_0x004d:
            r0 = r5
            goto L_0x005f
        L_0x004f:
            int r2 = r11.getSubtype()
            switch(r2) {
                case 1: goto L_0x005f;
                case 2: goto L_0x005f;
                case 3: goto L_0x005e;
                case 4: goto L_0x005e;
                case 5: goto L_0x005e;
                case 6: goto L_0x005e;
                case 7: goto L_0x005e;
                case 8: goto L_0x005e;
                case 9: goto L_0x005e;
                case 10: goto L_0x005e;
                case 11: goto L_0x005e;
                case 12: goto L_0x005e;
                case 13: goto L_0x004b;
                case 14: goto L_0x005e;
                case 15: goto L_0x005e;
                case 16: goto L_0x0056;
                case 17: goto L_0x005e;
                case 18: goto L_0x004d;
                case 19: goto L_0x0056;
                case 20: goto L_0x0058;
                default: goto L_0x0056;
            }
        L_0x0056:
            r0 = r14
            goto L_0x005f
        L_0x0058:
            int r0 = com.google.android.gms.internal.ads.So.f11890a
            if (r0 < r4) goto L_0x0022
            r0 = r13
            goto L_0x005f
        L_0x005e:
            r0 = r15
        L_0x005f:
            int r2 = com.google.android.gms.internal.ads.So.f11890a
            r4 = 31
            java.lang.Object r5 = r9.f1168b
            com.google.android.gms.internal.ads.Jm r5 = (com.google.android.gms.internal.ads.Jm) r5
            if (r2 < r4) goto L_0x0088
            if (r0 != r3) goto L_0x0088
            java.lang.String r0 = "phone"
            java.lang.Object r0 = r10.getSystemService(r0)     // Catch:{ RuntimeException -> 0x0084 }
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0     // Catch:{ RuntimeException -> 0x0084 }
            if (r0 == 0) goto L_0x0083
            com.google.android.gms.internal.ads.Pl r2 = new com.google.android.gms.internal.ads.Pl     // Catch:{ RuntimeException -> 0x0084 }
            r2.<init>(r5)     // Catch:{ RuntimeException -> 0x0084 }
            java.util.concurrent.Executor r4 = r5.f10447a     // Catch:{ RuntimeException -> 0x0084 }
            r0.registerTelephonyCallback(r4, r2)     // Catch:{ RuntimeException -> 0x0084 }
            r0.unregisterTelephonyCallback(r2)     // Catch:{ RuntimeException -> 0x0084 }
            goto L_0x008b
        L_0x0083:
            throw r6     // Catch:{ RuntimeException -> 0x0084 }
        L_0x0084:
            r5.c(r3)
            goto L_0x008b
        L_0x0088:
            r5.c(r0)
        L_0x008b:
            return
        L_0x008c:
            java.lang.Object r0 = r1.f16001s
            com.google.android.gms.internal.ads.Ml r0 = (com.google.android.gms.internal.ads.Ml) r0
            com.google.android.gms.internal.ads.Yk r0 = r0.f10848s
            L1.m r2 = L1.m.f2706B
            com.google.android.gms.internal.ads.R7 r2 = r2.f2719m
            java.lang.Object r3 = r1.f16002t
            android.content.Context r3 = (android.content.Context) r3
            java.util.concurrent.atomic.AtomicBoolean r4 = r2.f11612s
            boolean r4 = r4.getAndSet(r8)
            if (r4 == 0) goto L_0x00a3
            goto L_0x00b4
        L_0x00a3:
            r2.f11613t = r3
            r2.f11614u = r0
            r.g r0 = r2.f11616w
            if (r0 != 0) goto L_0x00b4
            java.lang.String r0 = r.g.b(r3, r6)
            if (r0 == 0) goto L_0x00b4
            r.g.a(r3, r0, r2)
        L_0x00b4:
            return
        L_0x00b5:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            r0.<init>()
            java.lang.String r2 = "android.net.conn.CONNECTIVITY_CHANGE"
            r0.addAction(r2)
            B2.i2 r2 = new B2.i2
            java.lang.Object r4 = r1.f16001s
            com.google.android.gms.internal.ads.Jm r4 = (com.google.android.gms.internal.ads.Jm) r4
            r2.<init>(r3, r4, r7)
            java.lang.Object r3 = r1.f16002t
            android.content.Context r3 = (android.content.Context) r3
            r3.registerReceiver(r2, r0)
            return
        L_0x00d0:
            r1.e()
            return
        L_0x00d4:
            r1.d()
            return
        L_0x00d8:
            java.lang.Object r0 = r1.f16001s
            com.google.android.gms.internal.ads.rl r0 = (com.google.android.gms.internal.ads.C1651rl) r0
            java.lang.Object r2 = r1.f16002t
            com.google.android.gms.internal.ads.T9 r2 = (com.google.android.gms.internal.ads.T9) r2
            java.util.ArrayList r0 = r0.a()     // Catch:{ RemoteException -> 0x00e8 }
            r2.R1(r0)     // Catch:{ RemoteException -> 0x00e8 }
            goto L_0x00ee
        L_0x00e8:
            r0 = move-exception
            java.lang.String r2 = ""
            Q1.j.g(r2, r0)
        L_0x00ee:
            return
        L_0x00ef:
            com.google.android.gms.internal.ads.O4 r0 = new com.google.android.gms.internal.ads.O4
            java.lang.Object r2 = r1.f16002t
            com.google.android.gms.internal.ads.Fd r2 = (com.google.android.gms.internal.ads.C0731Fd) r2
            r0.<init>((int) r4, (java.lang.Object) r2)
            java.lang.Object r2 = r1.f16001s
            com.google.android.gms.internal.ads.rl r2 = (com.google.android.gms.internal.ads.C1651rl) r2
            com.google.android.gms.internal.ads.vw r2 = r2.f16291i
            r2.execute(r0)
            return
        L_0x0102:
            r1.c()
            return
        L_0x0106:
            r1.b()
            return
        L_0x010a:
            java.lang.Object r0 = r1.f16001s
            com.google.android.gms.internal.ads.li r0 = (com.google.android.gms.internal.ads.C1385li) r0
            java.lang.Object r2 = r1.f16002t
            r0.k(r2)     // Catch:{ all -> 0x0114 }
            goto L_0x0123
        L_0x0114:
            r0 = move-exception
            L1.m r2 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r2 = r2.f2714g
            java.lang.String r3 = "EventEmitter.notify"
            r2.g(r3, r0)
            java.lang.String r2 = "Event emitter exception."
            P1.F.n(r2, r0)
        L_0x0123:
            return
        L_0x0124:
            java.lang.Object r0 = r1.f16001s
            com.google.firebase.messaging.u r0 = (com.google.firebase.messaging.u) r0
            java.lang.Object r2 = r0.f18910u
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Object r3 = r1.f16002t
            java.lang.Integer r3 = (java.lang.Integer) r3
            r0.f18910u = r3
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x015d
            java.lang.Object r0 = r0.f18911v
            com.google.android.gms.internal.ads.iq r0 = (com.google.android.gms.internal.ads.C1262iq) r0
            r0.getClass()
            java.lang.Object r0 = r0.f14604s
            com.google.android.gms.internal.ads.PD r0 = (com.google.android.gms.internal.ads.PD) r0
            r0.C1()
            r2 = 10
            r0.x1(r8, r3, r2)
            r0.x1(r5, r3, r2)
            com.google.android.gms.internal.ads.pz r2 = new com.google.android.gms.internal.ads.pz
            r2.<init>(r4)
            r3 = 21
            com.google.android.gms.internal.ads.Nk r0 = r0.f11316D
            r0.c(r3, r2)
            r0.b()
        L_0x015d:
            return
        L_0x015e:
            java.lang.Object r0 = r1.f16002t
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            java.lang.String r2 = r0.toString()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Calling AFMA_updateActiveView("
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = ")"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            Q1.j.d(r2)
            java.lang.Object r2 = r1.f16001s
            com.google.android.gms.internal.ads.lg r2 = (com.google.android.gms.internal.ads.C1383lg) r2
            com.google.android.gms.internal.ads.Ke r2 = r2.f15070r
            java.lang.String r3 = "AFMA_updateActiveView"
            r2.k(r3, r0)
            return
        L_0x0188:
            java.lang.Object r0 = r1.f16002t
            java.lang.String r0 = (java.lang.String) r0
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.Object r2 = r1.f16001s
            com.google.android.gms.internal.ads.Xe r2 = (com.google.android.gms.internal.ads.C0858Xe) r2
            com.google.android.gms.internal.ads.X4 r2 = r2.f12722b
            java.lang.Object r2 = r2.f12678s
            com.google.android.gms.internal.ads.Ue r2 = (com.google.android.gms.internal.ads.C0837Ue) r2
            com.google.android.gms.internal.ads.Ye r2 = r2.E
            if (r2 != 0) goto L_0x01a4
            java.lang.String r0 = "Unable to pass GMSG, no AdWebViewClient for AdWebView!"
            Q1.j.f(r0)
            goto L_0x01a7
        L_0x01a4:
            r2.R(r0)
        L_0x01a7:
            return
        L_0x01a8:
            java.lang.Object r0 = r1.f16001s
            com.google.android.gms.internal.ads.We r0 = (com.google.android.gms.internal.ads.C0851We) r0
            com.google.android.gms.internal.ads.Ke r0 = r0.f12593r
            java.lang.Object r2 = r1.f16002t
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.String r3 = "pubVideoCmd"
            r0.a(r3, r2)
            return
        L_0x01b8:
            java.lang.Object r0 = r1.f16001s
            com.google.android.gms.internal.ads.Ue r0 = (com.google.android.gms.internal.ads.C0837Ue) r0
            java.lang.Object r2 = r1.f16002t
            java.lang.String r2 = (java.lang.String) r2
            com.google.android.gms.internal.ads.C1575pw.super.loadUrl(r2)
            return
        L_0x01c4:
            r1.a()
            return
        L_0x01c8:
            java.util.concurrent.atomic.AtomicInteger r0 = com.google.android.gms.internal.ads.C0697Ae.f8767L
            java.lang.Object r0 = r1.f16002t
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r2 = r1.f16001s
            com.google.android.gms.internal.ads.Ke r2 = (com.google.android.gms.internal.ads.C0767Ke) r2
            java.lang.String r3 = "onGcacheInfoEvent"
            r2.a(r3, r0)
            return
        L_0x01d8:
            java.lang.String r0 = "frameRate"
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f9943S1
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.Object r3 = r1.f16002t
            com.google.android.gms.internal.ads.Md r3 = (com.google.android.gms.internal.ads.C0780Md) r3
            if (r2 == 0) goto L_0x02f6
            com.google.android.gms.internal.ads.Re r2 = r3.f10824t
            if (r2 == 0) goto L_0x02f6
            java.lang.Object r4 = r1.f16001s
            android.media.MediaPlayer r4 = (android.media.MediaPlayer) r4
            if (r4 != 0) goto L_0x01fc
            goto L_0x02f6
        L_0x01fc:
            android.media.MediaPlayer$TrackInfo[] r4 = r4.getTrackInfo()     // Catch:{ RuntimeException -> 0x02ec }
            if (r4 == 0) goto L_0x02f6
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
        L_0x0207:
            int r9 = r4.length
            if (r7 >= r9) goto L_0x02e0
            r9 = r4[r7]
            if (r9 != 0) goto L_0x0210
            goto L_0x02dd
        L_0x0210:
            int r10 = r9.getTrackType()
            r11 = 30
            java.lang.String r12 = "codecs-string"
            java.lang.String r13 = "mime"
            if (r10 == r8) goto L_0x024a
            if (r10 == r5) goto L_0x0220
            goto L_0x02dd
        L_0x0220:
            android.media.MediaFormat r9 = r9.getFormat()
            if (r9 == 0) goto L_0x02dd
            boolean r10 = r9.containsKey(r13)
            if (r10 == 0) goto L_0x0235
            java.lang.String r10 = r9.getString(r13)
            java.lang.String r13 = "audioMime"
            r6.put(r13, r10)
        L_0x0235:
            int r10 = android.os.Build.VERSION.SDK_INT
            if (r10 < r11) goto L_0x02dd
            boolean r10 = r9.containsKey(r12)
            if (r10 == 0) goto L_0x02dd
            java.lang.String r9 = r9.getString(r12)
            java.lang.String r10 = "audioCodec"
            r6.put(r10, r9)
            goto L_0x02dd
        L_0x024a:
            android.media.MediaFormat r9 = r9.getFormat()
            if (r9 == 0) goto L_0x02dd
            java.lang.String r10 = "frame-rate"
            boolean r14 = r9.containsKey(r10)
            if (r14 == 0) goto L_0x026f
            float r14 = r9.getFloat(r10)     // Catch:{ ClassCastException -> 0x0264 }
            java.lang.String r14 = java.lang.String.valueOf(r14)     // Catch:{ ClassCastException -> 0x0264 }
            r6.put(r0, r14)     // Catch:{ ClassCastException -> 0x0264 }
            goto L_0x026f
        L_0x0264:
            int r10 = r9.getInteger(r10)
            java.lang.String r10 = java.lang.String.valueOf(r10)
            r6.put(r0, r10)
        L_0x026f:
            java.lang.String r10 = "bitrate"
            boolean r14 = r9.containsKey(r10)
            if (r14 == 0) goto L_0x028a
            int r10 = r9.getInteger(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r3.f10823J = r10
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.String r14 = "bitRate"
            r6.put(r14, r10)
        L_0x028a:
            java.lang.String r10 = "width"
            boolean r14 = r9.containsKey(r10)
            if (r14 == 0) goto L_0x02bb
            java.lang.String r14 = "height"
            boolean r15 = r9.containsKey(r14)
            if (r15 == 0) goto L_0x02bb
            int r10 = r9.getInteger(r10)
            int r14 = r9.getInteger(r14)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r10)
            java.lang.String r10 = "x"
            r15.append(r10)
            r15.append(r14)
            java.lang.String r10 = r15.toString()
            java.lang.String r14 = "resolution"
            r6.put(r14, r10)
        L_0x02bb:
            boolean r10 = r9.containsKey(r13)
            if (r10 == 0) goto L_0x02ca
            java.lang.String r10 = r9.getString(r13)
            java.lang.String r13 = "videoMime"
            r6.put(r13, r10)
        L_0x02ca:
            int r10 = android.os.Build.VERSION.SDK_INT
            if (r10 < r11) goto L_0x02dd
            boolean r10 = r9.containsKey(r12)
            if (r10 == 0) goto L_0x02dd
            java.lang.String r9 = r9.getString(r12)
            java.lang.String r10 = "videoCodec"
            r6.put(r10, r9)
        L_0x02dd:
            int r7 = r7 + r8
            goto L_0x0207
        L_0x02e0:
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L_0x02f6
            java.lang.String r0 = "onMetadataEvent"
            r2.a(r0, r6)
            goto L_0x02f6
        L_0x02ec:
            r0 = move-exception
            L1.m r2 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r2 = r2.f2714g
            java.lang.String r4 = "AdMediaPlayerView.reportMetadata"
            r2.h(r4, r0)
        L_0x02f6:
            com.google.android.gms.internal.ads.Qd r0 = r3.f10822H
            if (r0 == 0) goto L_0x02fd
            r0.g()
        L_0x02fd:
            return
        L_0x02fe:
            java.lang.Object r0 = r1.f16002t
            r2 = r0
            com.google.android.gms.internal.ads.Fd r2 = (com.google.android.gms.internal.ads.C0731Fd) r2
            java.lang.Object r0 = r1.f16001s     // Catch:{ IOException -> 0x0315, IllegalStateException -> 0x0313, g -> 0x0311, h -> 0x030f }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ IOException -> 0x0315, IllegalStateException -> 0x0313, g -> 0x0311, h -> 0x030f }
            J1.a r0 = J1.b.a(r0)     // Catch:{ IOException -> 0x0315, IllegalStateException -> 0x0313, g -> 0x0311, h -> 0x030f }
            r2.b(r0)     // Catch:{ IOException -> 0x0315, IllegalStateException -> 0x0313, g -> 0x0311, h -> 0x030f }
            goto L_0x031e
        L_0x030f:
            r0 = move-exception
            goto L_0x0316
        L_0x0311:
            r0 = move-exception
            goto L_0x0316
        L_0x0313:
            r0 = move-exception
            goto L_0x0316
        L_0x0315:
            r0 = move-exception
        L_0x0316:
            r2.c(r0)
            java.lang.String r2 = "Exception while getting advertising Id info"
            Q1.j.g(r2, r0)
        L_0x031e:
            return
        L_0x031f:
            java.lang.Object r0 = r1.f16001s
            com.google.android.gms.internal.ads.Uc r0 = (com.google.android.gms.internal.ads.C0835Uc) r0
            java.lang.Object r2 = r1.f16002t
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            com.google.android.gms.internal.ads.hB r3 = com.google.android.gms.internal.ads.C1283jB.f14671s
            com.google.android.gms.internal.ads.iB r3 = new com.google.android.gms.internal.ads.iB
            r3.<init>()
            android.graphics.Bitmap$CompressFormat r4 = android.graphics.Bitmap.CompressFormat.PNG
            r2.compress(r4, r7, r3)
            java.lang.Object r2 = r0.f12181h
            monitor-enter(r2)
            com.google.android.gms.internal.ads.wC r0 = r0.f12174a     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.PC r4 = com.google.android.gms.internal.ads.QC.w()     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.jB r3 = r3.a()     // Catch:{ all -> 0x0370 }
            r4.d()     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.yB r5 = r4.f17338s     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.QC r5 = (com.google.android.gms.internal.ads.QC) r5     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.QC.x(r5, r3)     // Catch:{ all -> 0x0370 }
            r4.d()     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.yB r3 = r4.f17338s     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.QC r3 = (com.google.android.gms.internal.ads.QC) r3     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.QC.y(r3)     // Catch:{ all -> 0x0370 }
            r4.d()     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.yB r3 = r4.f17338s     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.QC r3 = (com.google.android.gms.internal.ads.QC) r3     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.QC.z(r3)     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.yB r3 = r4.b()     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.QC r3 = (com.google.android.gms.internal.ads.QC) r3     // Catch:{ all -> 0x0370 }
            r0.d()     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.yB r0 = r0.f17338s     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.ZC r0 = (com.google.android.gms.internal.ads.ZC) r0     // Catch:{ all -> 0x0370 }
            com.google.android.gms.internal.ads.ZC.I(r0, r3)     // Catch:{ all -> 0x0370 }
            monitor-exit(r2)     // Catch:{ all -> 0x0370 }
            return
        L_0x0370:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0370 }
            throw r0
        L_0x0373:
            java.lang.Object r0 = r1.f16001s
            Q1.m r0 = (Q1.m) r0
            java.lang.Object r2 = r1.f16002t
            java.lang.String r2 = (java.lang.String) r2
            r0.e(r2)
            return
        L_0x037f:
            L1.m r0 = L1.m.f2706B
            B2.B r0 = r0.f2709b
            java.lang.Object r0 = r1.f16002t
            com.google.android.gms.internal.ads.zzbrg r0 = (com.google.android.gms.internal.ads.zzbrg) r0
            android.app.Activity r0 = r0.f18096a
            java.lang.Object r2 = r1.f16001s
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r2 = (com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel) r2
            B2.B.j(r0, r2, r8, r6)
            return
        L_0x0391:
            java.lang.Object r3 = r1.f16001s
            r9 = r3
            L5.m r9 = (L5.m) r9
            java.lang.Object r3 = r1.f16002t
            r10 = r3
            com.google.android.gms.internal.ads.ra r10 = (com.google.android.gms.internal.ads.C1640ra) r10
            L1.m r3 = L1.m.f2706B
            m2.a r3 = r3.j
            r3.getClass()
            long r13 = java.lang.System.currentTimeMillis()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.String r4 = "loadJavascriptEngine > Before createJavascriptEngine"
            P1.F.m(r4)     // Catch:{ all -> 0x04b8 }
            java.lang.Object r4 = r9.f2832c     // Catch:{ all -> 0x04b8 }
            android.content.Context r4 = (android.content.Context) r4     // Catch:{ all -> 0x04b8 }
            java.lang.Object r6 = r9.f2834e     // Catch:{ all -> 0x04b8 }
            Q1.a r6 = (Q1.a) r6     // Catch:{ all -> 0x04b8 }
            com.google.android.gms.internal.ads.ha r11 = new com.google.android.gms.internal.ads.ha     // Catch:{ all -> 0x04b8 }
            r11.<init>(r4, r6)     // Catch:{ all -> 0x04b8 }
            java.lang.String r4 = "loadJavascriptEngine > After createJavascriptEngine"
            P1.F.m(r4)     // Catch:{ all -> 0x04b8 }
            java.lang.String r4 = "loadJavascriptEngine > Before setting new engine loaded listener"
            P1.F.m(r4)
            B2.j0 r4 = new B2.j0
            r4.<init>()
            r4.f1171s = r9
            r4.f1172t = r3
            r4.f1170r = r13
            r4.f1173u = r10
            r4.f1174v = r11
            com.google.android.gms.internal.ads.Ke r6 = r11.f14405r
            com.google.android.gms.internal.ads.Ye r6 = r6.I()
            com.google.android.gms.internal.ads.ot r8 = new com.google.android.gms.internal.ads.ot
            r8.<init>((int) r2, (java.lang.Object) r4)
            r6.f12919y = r8
            java.lang.String r2 = "loadJavascriptEngine > Before registering GmsgHandler for /jsLoaded"
            P1.F.m(r2)
            com.google.android.gms.internal.ads.la r8 = new com.google.android.gms.internal.ads.la
            r12 = r10
            r16 = r13
            r13 = r11
            r10 = r16
            r8.<init>(r9, r10, r12, r13)
            r11 = r13
            r13 = r16
            r10 = r12
            java.lang.String r2 = "/jsLoaded"
            r11.b(r2, r8)
            N0.h r2 = new N0.h
            r2.<init>()
            com.google.android.gms.internal.ads.ma r4 = new com.google.android.gms.internal.ads.ma
            r4.<init>(r9, r11, r2)
            r2.f3354r = r4
            java.lang.String r2 = "loadJavascriptEngine > Before registering GmsgHandler for /requestReload"
            P1.F.m(r2)
            java.lang.String r2 = "/requestReload"
            r11.b(r2, r4)
            java.lang.Object r2 = r9.f2833d
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r4 = java.lang.String.valueOf(r2)
            java.lang.String r6 = "loadJavascriptEngine > javascriptPath: "
            java.lang.String r4 = r6.concat(r4)
            P1.F.m(r4)
            java.lang.String r4 = ".js"
            boolean r4 = r2.endsWith(r4)
            if (r4 == 0) goto L_0x045a
            java.lang.String r4 = "loadJavascriptEngine > Before newEngine.loadJavascript"
            P1.F.m(r4)
            java.lang.String r4 = "loadJavascript on adWebView from path: "
            java.lang.String r4 = r4.concat(r2)
            P1.F.m(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "<!DOCTYPE html><html><head><script src=\""
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = "\"></script></head><body></body></html>"
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.google.android.gms.internal.ads.ea r4 = new com.google.android.gms.internal.ads.ea
            r4.<init>(r11, r2, r0)
            com.google.android.gms.internal.ads.C1203ha.t(r4)
            java.lang.String r0 = "loadJavascriptEngine > After newEngine.loadJavascript"
            P1.F.m(r0)
            goto L_0x0495
        L_0x045a:
            java.lang.String r0 = "<html>"
            boolean r0 = r2.startsWith(r0)
            if (r0 == 0) goto L_0x047a
            java.lang.String r0 = "loadJavascriptEngine > Before newEngine.loadHtml"
            P1.F.m(r0)
            java.lang.String r0 = "loadHtml on adWebView from html"
            P1.F.m(r0)
            com.google.android.gms.internal.ads.ea r0 = new com.google.android.gms.internal.ads.ea
            r0.<init>(r11, r2, r5)
            com.google.android.gms.internal.ads.C1203ha.t(r0)
            java.lang.String r0 = "loadJavascriptEngine > After newEngine.loadHtml"
            P1.F.m(r0)
            goto L_0x0495
        L_0x047a:
            java.lang.String r0 = "loadJavascriptEngine > Before newEngine.loadHtmlWrapper"
            P1.F.m(r0)
            java.lang.String r0 = "loadHtmlWrapper on adWebView from path: "
            java.lang.String r0 = r0.concat(r2)
            P1.F.m(r0)
            com.google.android.gms.internal.ads.ea r0 = new com.google.android.gms.internal.ads.ea
            r0.<init>(r11, r2, r7)
            com.google.android.gms.internal.ads.C1203ha.t(r0)
            java.lang.String r0 = "loadJavascriptEngine > After newEngine.loadHtmlWrapper"
            P1.F.m(r0)
        L_0x0495:
            java.lang.String r0 = "loadJavascriptEngine > Before calling ADMOB_UI_HANDLER.postDelayed"
            P1.F.m(r0)
            P1.G r0 = P1.K.f4520l
            com.google.android.gms.internal.ads.ka r8 = new com.google.android.gms.internal.ads.ka
            r15 = 1
            r12 = r3
            r8.<init>(r9, r10, r11, r12, r13, r15)
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.f10004c
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            long r2 = (long) r2
            r0.postDelayed(r8, r2)
            goto L_0x04fd
        L_0x04b8:
            r0 = move-exception
            java.lang.String r2 = "Error creating webview."
            Q1.j.g(r2, r0)
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.w7
            M1.r r3 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r4 = r3.f3038c
            java.lang.Object r2 = r4.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x04d6
            java.lang.String r2 = "SdkJavascriptFactory.loadJavascriptEngine.createJavascriptEngine"
            r10.j(r2, r0)
            goto L_0x04fd
        L_0x04d6:
            com.google.android.gms.internal.ads.D7 r2 = com.google.android.gms.internal.ads.H7.y7
            com.google.android.gms.internal.ads.F7 r3 = r3.f3038c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.String r3 = "SdkJavascriptFactory.loadJavascriptEngine"
            if (r2 == 0) goto L_0x04f3
            L1.m r2 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r2 = r2.f2714g
            r2.g(r3, r0)
            r10.i()
            goto L_0x04fd
        L_0x04f3:
            L1.m r2 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r2 = r2.f2714g
            r2.h(r3, r0)
            r10.i()
        L_0x04fd:
            return
        L_0x04fe:
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9946S4
            M1.r r2 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r2.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.Object r2 = r1.f16001s
            com.google.android.gms.internal.measurement.L1 r2 = (com.google.android.gms.internal.measurement.L1) r2
            java.lang.Object r3 = r1.f16002t
            android.content.Context r3 = (android.content.Context) r3
            if (r0 == 0) goto L_0x055b
            java.lang.String r0 = "com.google.android.gms.ads.clearcut.DynamiteClearcutLogger"
            q2.d r4 = Q1.j.b(r3)     // Catch:{ Exception -> 0x054f }
            android.os.IBinder r0 = r4.b(r0)     // Catch:{ Exception -> 0x054f }
            android.os.IBinder r0 = (android.os.IBinder) r0     // Catch:{ Exception -> 0x054f }
            int r4 = com.google.android.gms.internal.ads.H5.f9822r     // Catch:{ Exception -> 0x054f }
            if (r0 != 0) goto L_0x0529
            goto L_0x053c
        L_0x0529:
            java.lang.String r4 = "com.google.android.gms.ads.clearcut.IClearcut"
            android.os.IInterface r5 = r0.queryLocalInterface(r4)     // Catch:{ Exception -> 0x054f }
            boolean r6 = r5 instanceof com.google.android.gms.internal.ads.I5     // Catch:{ Exception -> 0x054f }
            if (r6 == 0) goto L_0x0537
            r6 = r5
            com.google.android.gms.internal.ads.I5 r6 = (com.google.android.gms.internal.ads.I5) r6     // Catch:{ Exception -> 0x054f }
            goto L_0x053c
        L_0x0537:
            com.google.android.gms.internal.ads.G5 r6 = new com.google.android.gms.internal.ads.G5     // Catch:{ Exception -> 0x054f }
            r6.<init>(r0, r4, r7)     // Catch:{ Exception -> 0x054f }
        L_0x053c:
            r2.f18173s = r6     // Catch:{ k | RemoteException | NullPointerException -> 0x0556 }
            p2.b r0 = new p2.b     // Catch:{ k | RemoteException | NullPointerException -> 0x0556 }
            r0.<init>(r3)     // Catch:{ k | RemoteException | NullPointerException -> 0x0556 }
            java.lang.Object r3 = r2.f18173s     // Catch:{ k | RemoteException | NullPointerException -> 0x0556 }
            com.google.android.gms.internal.ads.I5 r3 = (com.google.android.gms.internal.ads.I5) r3     // Catch:{ k | RemoteException | NullPointerException -> 0x0556 }
            com.google.android.gms.internal.ads.G5 r3 = (com.google.android.gms.internal.ads.G5) r3     // Catch:{ k | RemoteException | NullPointerException -> 0x0556 }
            r3.F3(r0)     // Catch:{ k | RemoteException | NullPointerException -> 0x0556 }
            r2.f18172r = r8     // Catch:{ k | RemoteException | NullPointerException -> 0x0556 }
            goto L_0x055b
        L_0x054f:
            r0 = move-exception
            Q1.k r2 = new Q1.k     // Catch:{ k | RemoteException | NullPointerException -> 0x0556 }
            r2.<init>(r0)     // Catch:{ k | RemoteException | NullPointerException -> 0x0556 }
            throw r2     // Catch:{ k | RemoteException | NullPointerException -> 0x0556 }
        L_0x0556:
            java.lang.String r0 = "Cannot dynamite load clearcut"
            Q1.j.d(r0)
        L_0x055b:
            return
        L_0x055c:
            java.lang.Object r0 = r1.f16002t
            com.google.android.gms.internal.ads.u6 r0 = (com.google.android.gms.internal.ads.C1761u6) r0
            boolean r0 = r0.isCancelled()
            if (r0 == 0) goto L_0x056d
            java.lang.Object r0 = r1.f16001s
            N2.c r0 = (N2.c) r0
            r0.cancel(r8)
        L_0x056d:
            return
        L_0x056e:
            java.lang.Object r0 = r1.f16002t
            com.google.android.gms.internal.ads.V5 r0 = (com.google.android.gms.internal.ads.V5) r0
            java.lang.Object r2 = r1.f16001s
            android.view.View r2 = (android.view.View) r2
            com.google.android.gms.internal.ads.R5 r7 = new com.google.android.gms.internal.ads.R5     // Catch:{ Exception -> 0x05d2 }
            int r8 = r0.f12352w     // Catch:{ Exception -> 0x05d2 }
            int r9 = r0.f12353x     // Catch:{ Exception -> 0x05d2 }
            int r10 = r0.f12354y     // Catch:{ Exception -> 0x05d2 }
            int r11 = r0.f12355z     // Catch:{ Exception -> 0x05d2 }
            int r12 = r0.f12342A     // Catch:{ Exception -> 0x05d2 }
            int r13 = r0.f12343B     // Catch:{ Exception -> 0x05d2 }
            int r14 = r0.f12344C     // Catch:{ Exception -> 0x05d2 }
            boolean r15 = r0.f12346F     // Catch:{ Exception -> 0x05d2 }
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x05d2 }
            L1.m r3 = L1.m.f2706B     // Catch:{ Exception -> 0x05d2 }
            com.google.android.gms.internal.measurement.L1 r3 = r3.f2713f     // Catch:{ Exception -> 0x05d2 }
            java.lang.Object r4 = r3.f18173s     // Catch:{ Exception -> 0x05d2 }
            monitor-enter(r4)     // Catch:{ Exception -> 0x05d2 }
            java.lang.Object r3 = r3.f18174t     // Catch:{ all -> 0x060b }
            com.google.android.gms.internal.ads.S5 r3 = (com.google.android.gms.internal.ads.S5) r3     // Catch:{ all -> 0x060b }
            if (r3 == 0) goto L_0x059c
            android.app.Application r6 = r3.f11756s     // Catch:{ all -> 0x060b }
            monitor-exit(r4)     // Catch:{ all -> 0x060b }
            goto L_0x059d
        L_0x059c:
            monitor-exit(r4)     // Catch:{ all -> 0x060b }
        L_0x059d:
            if (r6 == 0) goto L_0x05d4
            java.lang.String r3 = r0.f12345D     // Catch:{ Exception -> 0x05d2 }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x05d2 }
            if (r3 != 0) goto L_0x05d4
            android.content.res.Resources r3 = r6.getResources()     // Catch:{ Exception -> 0x05d2 }
            com.google.android.gms.internal.ads.D7 r4 = com.google.android.gms.internal.ads.H7.f9998b0     // Catch:{ Exception -> 0x05d2 }
            M1.r r5 = M1.r.f3035d     // Catch:{ Exception -> 0x05d2 }
            com.google.android.gms.internal.ads.F7 r5 = r5.f3038c     // Catch:{ Exception -> 0x05d2 }
            java.lang.Object r4 = r5.a(r4)     // Catch:{ Exception -> 0x05d2 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x05d2 }
            java.lang.String r5 = "id"
            java.lang.String r6 = r6.getPackageName()     // Catch:{ Exception -> 0x05d2 }
            int r3 = r3.getIdentifier(r4, r5, r6)     // Catch:{ Exception -> 0x05d2 }
            java.lang.Object r3 = r2.getTag(r3)     // Catch:{ Exception -> 0x05d2 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x05d2 }
            if (r3 == 0) goto L_0x05d4
            java.lang.String r4 = r0.f12345D     // Catch:{ Exception -> 0x05d2 }
            boolean r3 = r3.equals(r4)     // Catch:{ Exception -> 0x05d2 }
            if (r3 != 0) goto L_0x061c
            goto L_0x05d4
        L_0x05d2:
            r0 = move-exception
            goto L_0x060e
        L_0x05d4:
            N.o r2 = r0.a(r2, r7)     // Catch:{ Exception -> 0x05d2 }
            r7.b()     // Catch:{ Exception -> 0x05d2 }
            int r3 = r2.f3327b     // Catch:{ Exception -> 0x05d2 }
            if (r3 != 0) goto L_0x05e3
            int r3 = r2.f3328c     // Catch:{ Exception -> 0x05d2 }
            if (r3 == 0) goto L_0x061c
        L_0x05e3:
            int r2 = r2.f3328c     // Catch:{ Exception -> 0x05d2 }
            if (r2 != 0) goto L_0x05ec
            int r2 = r7.f11605k     // Catch:{ Exception -> 0x05d2 }
            if (r2 == 0) goto L_0x061c
            goto L_0x05ee
        L_0x05ec:
            if (r2 != 0) goto L_0x0605
        L_0x05ee:
            com.google.android.gms.internal.ads.J3 r2 = r0.f12350u     // Catch:{ Exception -> 0x05d2 }
            java.lang.Object r3 = r2.f10389t     // Catch:{ Exception -> 0x05d2 }
            monitor-enter(r3)     // Catch:{ Exception -> 0x05d2 }
            java.lang.Object r2 = r2.f10390u     // Catch:{ all -> 0x05ff }
            java.util.LinkedList r2 = (java.util.LinkedList) r2     // Catch:{ all -> 0x05ff }
            boolean r2 = r2.contains(r7)     // Catch:{ all -> 0x05ff }
            if (r2 == 0) goto L_0x0601
            monitor-exit(r3)     // Catch:{ all -> 0x05ff }
            goto L_0x061c
        L_0x05ff:
            r0 = move-exception
            goto L_0x0603
        L_0x0601:
            monitor-exit(r3)     // Catch:{ all -> 0x05ff }
            goto L_0x0605
        L_0x0603:
            monitor-exit(r3)     // Catch:{ all -> 0x05ff }
            throw r0     // Catch:{ Exception -> 0x05d2 }
        L_0x0605:
            com.google.android.gms.internal.ads.J3 r0 = r0.f12350u     // Catch:{ Exception -> 0x05d2 }
            r0.d(r7)     // Catch:{ Exception -> 0x05d2 }
            goto L_0x061c
        L_0x060b:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x060b }
            throw r0     // Catch:{ Exception -> 0x05d2 }
        L_0x060e:
            java.lang.String r2 = "Exception in fetchContentOnUIThread"
            Q1.j.g(r2, r0)
            java.lang.String r2 = "ContentFetchTask.fetchContent"
            L1.m r3 = L1.m.f2706B
            com.google.android.gms.internal.ads.xd r3 = r3.f2714g
            r3.h(r2, r0)
        L_0x061c:
            return
        L_0x061d:
            java.lang.Object r0 = r1.f16002t     // Catch:{ InterruptedException -> 0x062b }
            com.google.android.gms.internal.ads.s3 r0 = (com.google.android.gms.internal.ads.C1670s3) r0     // Catch:{ InterruptedException -> 0x062b }
            java.util.concurrent.PriorityBlockingQueue r0 = r0.f16411s     // Catch:{ InterruptedException -> 0x062b }
            java.lang.Object r2 = r1.f16001s     // Catch:{ InterruptedException -> 0x062b }
            com.google.android.gms.internal.ads.C3 r2 = (com.google.android.gms.internal.ads.C3) r2     // Catch:{ InterruptedException -> 0x062b }
            r0.put(r2)     // Catch:{ InterruptedException -> 0x062b }
            goto L_0x0632
        L_0x062b:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L_0x0632:
            return
        L_0x0633:
            java.lang.Object r0 = r1.f16001s
            com.google.android.gms.internal.ads.Vb r0 = (com.google.android.gms.internal.ads.C0841Vb) r0
            java.lang.Object r2 = r1.f16002t
            com.google.android.gms.internal.ads.xD r2 = (com.google.android.gms.internal.ads.C1900xD) r2
            monitor-enter(r2)
            monitor-exit(r2)
            int r3 = com.google.android.gms.internal.ads.So.f11890a
            java.lang.Object r0 = r0.f12406t
            com.google.android.gms.internal.ads.MD r0 = (com.google.android.gms.internal.ads.MD) r0
            com.google.android.gms.internal.ads.PD r0 = r0.f10801r
            com.google.android.gms.internal.ads.AE r0 = r0.I
            com.google.android.gms.internal.ads.o6 r3 = r0.f8739d
            java.lang.Object r3 = r3.f15510v
            com.google.android.gms.internal.ads.WF r3 = (com.google.android.gms.internal.ads.WF) r3
            com.google.android.gms.internal.ads.vE r3 = r0.j(r3)
            com.google.android.gms.internal.ads.sr r4 = new com.google.android.gms.internal.ads.sr
            r4.<init>((com.google.android.gms.internal.ads.C1813vE) r3, (com.google.android.gms.internal.ads.C1900xD) r2)
            r2 = 1020(0x3fc, float:1.43E-42)
            r0.i(r3, r2, r4)
            return
        L_0x065c:
            int r0 = com.google.android.gms.internal.ads.So.f11890a
            java.lang.Object r0 = r1.f16001s
            com.google.android.gms.internal.ads.Vb r0 = (com.google.android.gms.internal.ads.C0841Vb) r0
            java.lang.Object r0 = r0.f12406t
            com.google.android.gms.internal.ads.MD r0 = (com.google.android.gms.internal.ads.MD) r0
            com.google.android.gms.internal.ads.PD r0 = r0.f10801r
            com.google.android.gms.internal.ads.Nk r0 = r0.f11316D
            com.google.android.gms.internal.ads.LD r2 = new com.google.android.gms.internal.ads.LD
            java.lang.Object r3 = r1.f16002t
            com.google.android.gms.internal.ads.he r3 = (com.google.android.gms.internal.ads.C1207he) r3
            r2.<init>(r3)
            r3 = 25
            r0.c(r3, r2)
            r0.b()
            return
        L_0x067c:
            java.lang.Object r0 = r1.f16001s
            N2.c r0 = (N2.c) r0
            boolean r2 = r0 instanceof com.google.android.gms.internal.ads.Hw
            java.lang.Object r3 = r1.f16002t
            com.google.android.gms.internal.ads.ow r3 = (com.google.android.gms.internal.ads.C1531ow) r3
            if (r2 == 0) goto L_0x0696
            r2 = r0
            com.google.android.gms.internal.ads.Hw r2 = (com.google.android.gms.internal.ads.Hw) r2
            java.lang.Throwable r2 = r2.b()
            if (r2 != 0) goto L_0x0692
            goto L_0x0696
        L_0x0692:
            r3.t(r2)
            goto L_0x06ab
        L_0x0696:
            java.lang.Object r0 = com.google.android.gms.internal.ads.C7.G0(r0)     // Catch:{ ExecutionException -> 0x06a3, all -> 0x069e }
            r3.p(r0)
            goto L_0x06ab
        L_0x069e:
            r0 = move-exception
            r3.t(r0)
            goto L_0x06ab
        L_0x06a3:
            r0 = move-exception
            java.lang.Throwable r0 = r0.getCause()
            r3.t(r0)
        L_0x06ab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1575pw.run():void");
    }

    public String toString() {
        switch (this.f16000r) {
            case 0:
                Kq kq = new Kq(C1575pw.class.getSimpleName(), 27);
                C0956br brVar = new C0956br(4);
                ((C0956br) kq.f10600u).f13569t = brVar;
                kq.f10600u = brVar;
                brVar.f13568s = (C1531ow) this.f16002t;
                return kq.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C1575pw(C1913xj xjVar, Ij ij) {
        this.f16000r = 22;
        this.f16001s = xjVar;
        this.f16002t = (E5) ij;
    }

    public /* synthetic */ C1575pw(Object obj, Object obj2, int i6, boolean z3) {
        this.f16000r = i6;
        this.f16001s = obj2;
        this.f16002t = obj;
    }
}
