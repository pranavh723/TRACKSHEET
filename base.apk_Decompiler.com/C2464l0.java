package n;

import K0.a;
import L1.k;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.stoopidideas.attendex.R;
import java.util.WeakHashMap;
import s.h;
import s.i;
import t.C2647a;

/* renamed from: n.l0  reason: case insensitive filesystem */
public final class C2464l0 {

    /* renamed from: f  reason: collision with root package name */
    public static final PorterDuff.Mode f20752f = PorterDuff.Mode.SRC_IN;

    /* renamed from: g  reason: collision with root package name */
    public static C2464l0 f20753g;

    /* renamed from: h  reason: collision with root package name */
    public static final C2462k0 f20754h = new i(6);

    /* renamed from: a  reason: collision with root package name */
    public WeakHashMap f20755a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakHashMap f20756b = new WeakHashMap(0);

    /* renamed from: c  reason: collision with root package name */
    public TypedValue f20757c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f20758d;

    /* renamed from: e  reason: collision with root package name */
    public k f20759e;

    public static synchronized C2464l0 b() {
        C2464l0 l0Var;
        synchronized (C2464l0.class) {
            try {
                if (f20753g == null) {
                    f20753g = new C2464l0();
                }
                l0Var = f20753g;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return l0Var;
    }

    public static synchronized PorterDuffColorFilter e(int i6, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (C2464l0.class) {
            C2462k0 k0Var = f20754h;
            k0Var.getClass();
            int i7 = (31 + i6) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) k0Var.b(Integer.valueOf(mode.hashCode() + i7));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i6, mode);
                PorterDuffColorFilter porterDuffColorFilter2 = (PorterDuffColorFilter) k0Var.c(Integer.valueOf(mode.hashCode() + i7), porterDuffColorFilter);
            }
        }
        return porterDuffColorFilter;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0054, code lost:
        r6 = r3.f21294t;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable a(android.content.Context r10, int r11) {
        /*
            r9 = this;
            android.util.TypedValue r0 = r9.f20757c
            if (r0 != 0) goto L_0x000b
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r9.f20757c = r0
        L_0x000b:
            android.util.TypedValue r0 = r9.f20757c
            android.content.res.Resources r1 = r10.getResources()
            r2 = 1
            r1.getValue(r11, r0, r2)
            int r1 = r0.assetCookie
            long r1 = (long) r1
            r3 = 32
            long r1 = r1 << r3
            int r3 = r0.data
            long r3 = (long) r3
            long r1 = r1 | r3
            monitor-enter(r9)
            java.util.WeakHashMap r3 = r9.f20756b     // Catch:{ all -> 0x0047 }
            java.lang.Object r3 = r3.get(r10)     // Catch:{ all -> 0x0047 }
            s.g r3 = (s.g) r3     // Catch:{ all -> 0x0047 }
            r4 = 0
            if (r3 != 0) goto L_0x002d
            monitor-exit(r9)
            goto L_0x0062
        L_0x002d:
            java.lang.Object r5 = r3.b(r1)     // Catch:{ all -> 0x0047 }
            java.lang.ref.WeakReference r5 = (java.lang.ref.WeakReference) r5     // Catch:{ all -> 0x0047 }
            if (r5 == 0) goto L_0x0061
            java.lang.Object r5 = r5.get()     // Catch:{ all -> 0x0047 }
            android.graphics.drawable.Drawable$ConstantState r5 = (android.graphics.drawable.Drawable.ConstantState) r5     // Catch:{ all -> 0x0047 }
            if (r5 == 0) goto L_0x004a
            android.content.res.Resources r3 = r10.getResources()     // Catch:{ all -> 0x0047 }
            android.graphics.drawable.Drawable r4 = r5.newDrawable(r3)     // Catch:{ all -> 0x0047 }
            monitor-exit(r9)
            goto L_0x0062
        L_0x0047:
            r10 = move-exception
            goto L_0x00e2
        L_0x004a:
            long[] r5 = r3.f21293s     // Catch:{ all -> 0x0047 }
            int r6 = r3.f21295u     // Catch:{ all -> 0x0047 }
            int r5 = t.C2647a.b(r5, r6, r1)     // Catch:{ all -> 0x0047 }
            if (r5 < 0) goto L_0x0061
            java.lang.Object[] r6 = r3.f21294t     // Catch:{ all -> 0x0047 }
            r7 = r6[r5]     // Catch:{ all -> 0x0047 }
            java.lang.Object r8 = s.h.f21296a     // Catch:{ all -> 0x0047 }
            if (r7 == r8) goto L_0x0061
            r6[r5] = r8     // Catch:{ all -> 0x0047 }
            r5 = 1
            r3.f21292r = r5     // Catch:{ all -> 0x0047 }
        L_0x0061:
            monitor-exit(r9)
        L_0x0062:
            if (r4 == 0) goto L_0x0065
            return r4
        L_0x0065:
            L1.k r3 = r9.f20759e
            r4 = 0
            if (r3 != 0) goto L_0x006b
            goto L_0x00ae
        L_0x006b:
            r3 = 2131165202(0x7f070012, float:1.7944614E38)
            if (r11 != r3) goto L_0x0088
            android.graphics.drawable.LayerDrawable r4 = new android.graphics.drawable.LayerDrawable
            r11 = 2131165201(0x7f070011, float:1.7944612E38)
            android.graphics.drawable.Drawable r11 = r9.c(r10, r11)
            r3 = 2131165203(0x7f070013, float:1.7944616E38)
            android.graphics.drawable.Drawable r3 = r9.c(r10, r3)
            android.graphics.drawable.Drawable[] r11 = new android.graphics.drawable.Drawable[]{r11, r3}
            r4.<init>(r11)
            goto L_0x00ae
        L_0x0088:
            r3 = 2131165237(0x7f070035, float:1.7944685E38)
            if (r11 != r3) goto L_0x0095
            r11 = 2131099707(0x7f06003b, float:1.7811775E38)
            android.graphics.drawable.LayerDrawable r4 = L1.k.g(r9, r10, r11)
            goto L_0x00ae
        L_0x0095:
            r3 = 2131165236(0x7f070034, float:1.7944683E38)
            if (r11 != r3) goto L_0x00a2
            r11 = 2131099708(0x7f06003c, float:1.7811777E38)
            android.graphics.drawable.LayerDrawable r4 = L1.k.g(r9, r10, r11)
            goto L_0x00ae
        L_0x00a2:
            r3 = 2131165238(0x7f070036, float:1.7944687E38)
            if (r11 != r3) goto L_0x00ae
            r11 = 2131099709(0x7f06003d, float:1.7811779E38)
            android.graphics.drawable.LayerDrawable r4 = L1.k.g(r9, r10, r11)
        L_0x00ae:
            if (r4 == 0) goto L_0x00e1
            int r11 = r0.changingConfigurations
            r4.setChangingConfigurations(r11)
            monitor-enter(r9)
            android.graphics.drawable.Drawable$ConstantState r11 = r4.getConstantState()     // Catch:{ all -> 0x00d1 }
            if (r11 == 0) goto L_0x00dd
            java.util.WeakHashMap r0 = r9.f20756b     // Catch:{ all -> 0x00d1 }
            java.lang.Object r0 = r0.get(r10)     // Catch:{ all -> 0x00d1 }
            s.g r0 = (s.g) r0     // Catch:{ all -> 0x00d1 }
            if (r0 != 0) goto L_0x00d3
            s.g r0 = new s.g     // Catch:{ all -> 0x00d1 }
            r0.<init>()     // Catch:{ all -> 0x00d1 }
            java.util.WeakHashMap r3 = r9.f20756b     // Catch:{ all -> 0x00d1 }
            r3.put(r10, r0)     // Catch:{ all -> 0x00d1 }
            goto L_0x00d3
        L_0x00d1:
            r10 = move-exception
            goto L_0x00df
        L_0x00d3:
            java.lang.ref.WeakReference r10 = new java.lang.ref.WeakReference     // Catch:{ all -> 0x00d1 }
            r10.<init>(r11)     // Catch:{ all -> 0x00d1 }
            r0.d(r10, r1)     // Catch:{ all -> 0x00d1 }
            monitor-exit(r9)
            goto L_0x00de
        L_0x00dd:
            monitor-exit(r9)
        L_0x00de:
            return r4
        L_0x00df:
            monitor-exit(r9)     // Catch:{ all -> 0x00d1 }
            throw r10
        L_0x00e1:
            return r4
        L_0x00e2:
            monitor-exit(r9)     // Catch:{ all -> 0x0047 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C2464l0.a(android.content.Context, int):android.graphics.drawable.Drawable");
    }

    public final synchronized Drawable c(Context context, int i6) {
        return d(context, i6);
    }

    public final synchronized Drawable d(Context context, int i6) {
        Drawable a6;
        try {
            if (!this.f20758d) {
                this.f20758d = true;
                Drawable c2 = c(context, R.drawable.abc_vector_test);
                if (c2 == null || (!(c2 instanceof a) && !"android.graphics.drawable.VectorDrawable".equals(c2.getClass().getName()))) {
                    this.f20758d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            a6 = a(context, i6);
            if (a6 == null) {
                a6 = context.getDrawable(i6);
            }
            if (a6 != null) {
                a6 = g(context, i6, a6);
            }
            if (a6 != null) {
                C2428M.a(a6);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a6;
    }

    public final synchronized ColorStateList f(Context context, int i6) {
        ColorStateList colorStateList;
        s.k kVar;
        Object obj;
        WeakHashMap weakHashMap = this.f20755a;
        ColorStateList colorStateList2 = null;
        if (weakHashMap == null || (kVar = (s.k) weakHashMap.get(context)) == null) {
            colorStateList = null;
        } else {
            int a6 = C2647a.a(kVar.f21309t, i6, kVar.f21307r);
            if (a6 < 0 || (obj = kVar.f21308s[a6]) == h.f21297b) {
                obj = null;
            }
            colorStateList = obj;
        }
        if (colorStateList == null) {
            k kVar2 = this.f20759e;
            if (kVar2 != null) {
                colorStateList2 = kVar2.h(context, i6);
            }
            if (colorStateList2 != null) {
                if (this.f20755a == null) {
                    this.f20755a = new WeakHashMap();
                }
                s.k kVar3 = (s.k) this.f20755a.get(context);
                if (kVar3 == null) {
                    kVar3 = new s.k();
                    this.f20755a.put(context, kVar3);
                }
                kVar3.a(i6, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x00e3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable g(android.content.Context r9, int r10, android.graphics.drawable.Drawable r11) {
        /*
            r8 = this;
            r0 = 2130903177(0x7f030089, float:1.7413165E38)
            r1 = 2130903175(0x7f030087, float:1.741316E38)
            android.content.res.ColorStateList r2 = r8.f(r9, r10)
            if (r2 == 0) goto L_0x0028
            int[] r9 = n.C2428M.f20610a
            android.graphics.drawable.Drawable r9 = r11.mutate()
            r9.setTintList(r2)
            L1.k r11 = r8.f20759e
            r0 = 0
            if (r11 != 0) goto L_0x001b
            goto L_0x0022
        L_0x001b:
            r11 = 2131165251(0x7f070043, float:1.7944714E38)
            if (r10 != r11) goto L_0x0022
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
        L_0x0022:
            if (r0 == 0) goto L_0x0027
            r9.setTintMode(r0)
        L_0x0027:
            return r9
        L_0x0028:
            L1.k r2 = r8.f20759e
            if (r2 == 0) goto L_0x0096
            r2 = 2131165246(0x7f07003e, float:1.7944704E38)
            r3 = 16908301(0x102000d, float:2.3877265E-38)
            r4 = 16908303(0x102000f, float:2.387727E-38)
            r5 = 16908288(0x1020000, float:2.387723E-38)
            if (r10 != r2) goto L_0x0060
            r10 = r11
            android.graphics.drawable.LayerDrawable r10 = (android.graphics.drawable.LayerDrawable) r10
            android.graphics.drawable.Drawable r2 = r10.findDrawableByLayerId(r5)
            int r5 = n.C2417D0.c(r9, r0)
            android.graphics.PorterDuff$Mode r6 = n.C2465m.f20760b
            L1.k.q(r2, r5, r6)
            android.graphics.drawable.Drawable r2 = r10.findDrawableByLayerId(r4)
            int r0 = n.C2417D0.c(r9, r0)
            L1.k.q(r2, r0, r6)
            android.graphics.drawable.Drawable r10 = r10.findDrawableByLayerId(r3)
            int r9 = n.C2417D0.c(r9, r1)
            L1.k.q(r10, r9, r6)
            return r11
        L_0x0060:
            r2 = 2131165237(0x7f070035, float:1.7944685E38)
            if (r10 == r2) goto L_0x006f
            r2 = 2131165236(0x7f070034, float:1.7944683E38)
            if (r10 == r2) goto L_0x006f
            r2 = 2131165238(0x7f070036, float:1.7944687E38)
            if (r10 != r2) goto L_0x0096
        L_0x006f:
            r10 = r11
            android.graphics.drawable.LayerDrawable r10 = (android.graphics.drawable.LayerDrawable) r10
            android.graphics.drawable.Drawable r2 = r10.findDrawableByLayerId(r5)
            int r0 = n.C2417D0.b(r9, r0)
            android.graphics.PorterDuff$Mode r5 = n.C2465m.f20760b
            L1.k.q(r2, r0, r5)
            android.graphics.drawable.Drawable r0 = r10.findDrawableByLayerId(r4)
            int r2 = n.C2417D0.c(r9, r1)
            L1.k.q(r0, r2, r5)
            android.graphics.drawable.Drawable r10 = r10.findDrawableByLayerId(r3)
            int r9 = n.C2417D0.c(r9, r1)
            L1.k.q(r10, r9, r5)
            return r11
        L_0x0096:
            L1.k r2 = r8.f20759e
            r3 = 0
            if (r2 == 0) goto L_0x0101
            android.graphics.PorterDuff$Mode r4 = n.C2465m.f20760b
            java.lang.Object r5 = r2.f2692t
            int[] r5 = (int[]) r5
            boolean r5 = L1.k.b(r5, r10)
            r6 = 1
            r7 = -1
            if (r5 == 0) goto L_0x00ac
        L_0x00a9:
            r3 = r6
        L_0x00aa:
            r10 = r7
            goto L_0x00e1
        L_0x00ac:
            java.lang.Object r0 = r2.f2693u
            int[] r0 = (int[]) r0
            boolean r0 = L1.k.b(r0, r10)
            if (r0 == 0) goto L_0x00b8
        L_0x00b6:
            r0 = r1
            goto L_0x00a9
        L_0x00b8:
            java.lang.Object r0 = r2.f2694v
            int[] r0 = (int[]) r0
            boolean r0 = L1.k.b(r0, r10)
            r1 = 16842801(0x1010031, float:2.3693695E-38)
            if (r0 == 0) goto L_0x00c8
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.MULTIPLY
            goto L_0x00b6
        L_0x00c8:
            r0 = 2131165223(0x7f070027, float:1.7944657E38)
            if (r10 != r0) goto L_0x00d9
            r10 = 1109603123(0x42233333, float:40.8)
            int r10 = java.lang.Math.round(r10)
            r0 = 16842800(0x1010030, float:2.3693693E-38)
            r3 = r6
            goto L_0x00e1
        L_0x00d9:
            r0 = 2131165205(0x7f070015, float:1.794462E38)
            if (r10 != r0) goto L_0x00df
            goto L_0x00b6
        L_0x00df:
            r0 = r3
            goto L_0x00aa
        L_0x00e1:
            if (r3 == 0) goto L_0x0101
            int[] r1 = n.C2428M.f20610a
            android.graphics.drawable.Drawable r1 = r11.mutate()
            int r9 = n.C2417D0.c(r9, r0)
            java.lang.Class<n.m> r0 = n.C2465m.class
            monitor-enter(r0)
            android.graphics.PorterDuffColorFilter r9 = e(r9, r4)     // Catch:{ all -> 0x00fe }
            monitor-exit(r0)
            r1.setColorFilter(r9)
            if (r10 == r7) goto L_0x0101
            r1.setAlpha(r10)
            goto L_0x0101
        L_0x00fe:
            r9 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00fe }
            throw r9
        L_0x0101:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: n.C2464l0.g(android.content.Context, int, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
