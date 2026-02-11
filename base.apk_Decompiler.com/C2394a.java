package m;

import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;
import n.C2436V;
import n.C2449e;
import n.C2451f;
import n.C2453g;

/* renamed from: m.a  reason: case insensitive filesystem */
public final class C2394a implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: A  reason: collision with root package name */
    public final /* synthetic */ int f20406A;

    /* renamed from: B  reason: collision with root package name */
    public final /* synthetic */ View f20407B;

    /* renamed from: r  reason: collision with root package name */
    public final float f20408r;

    /* renamed from: s  reason: collision with root package name */
    public final int f20409s;

    /* renamed from: t  reason: collision with root package name */
    public final int f20410t;

    /* renamed from: u  reason: collision with root package name */
    public final View f20411u;

    /* renamed from: v  reason: collision with root package name */
    public C2436V f20412v;

    /* renamed from: w  reason: collision with root package name */
    public C2436V f20413w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f20414x;

    /* renamed from: y  reason: collision with root package name */
    public int f20415y;

    /* renamed from: z  reason: collision with root package name */
    public final int[] f20416z;

    public C2394a(View view) {
        this.f20416z = new int[2];
        this.f20411u = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f20408r = (float) ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f20409s = tapTimeout;
        this.f20410t = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void b() {
        C2436V v6 = this.f20413w;
        View view = this.f20411u;
        if (v6 != null) {
            view.removeCallbacks(v6);
        }
        C2436V v7 = this.f20412v;
        if (v7 != null) {
            view.removeCallbacks(v7);
        }
    }

    public final k e() {
        C2449e eVar;
        switch (this.f20406A) {
            case 0:
                C2395b bVar = ((ActionMenuItemView) this.f20407B).f7329D;
                if (bVar == null || (eVar = ((C2451f) bVar).f20715a.f20724J) == null) {
                    return null;
                }
                return eVar.a();
            default:
                C2449e eVar2 = ((C2453g) this.f20407B).f20716u.I;
                if (eVar2 == null) {
                    return null;
                }
                return eVar2.a();
        }
    }

    public final boolean f() {
        k e4;
        switch (this.f20406A) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f20407B;
                h hVar = actionMenuItemView.f7327B;
                if (hVar == null || !hVar.a(actionMenuItemView.f7333y) || (e4 = e()) == null || !e4.h()) {
                    return false;
                }
                return true;
            default:
                ((C2453g) this.f20407B).f20716u.k();
                return true;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005b, code lost:
        if (r14 != false) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0072, code lost:
        r14 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0084, code lost:
        if (r14 != false) goto L_0x0089;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0086, code lost:
        r14 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0089, code lost:
        r14 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x009f, code lost:
        if (r4 != 3) goto L_0x0121;
     */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0124  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            r12 = this;
            boolean r13 = r12.f20414x
            android.view.View r0 = r12.f20411u
            r1 = 3
            r2 = 1
            r3 = 0
            if (r13 == 0) goto L_0x008c
            m.k r4 = r12.e()
            if (r4 == 0) goto L_0x005e
            boolean r5 = r4.h()
            if (r5 != 0) goto L_0x0016
            goto L_0x005e
        L_0x0016:
            android.widget.ListView r4 = r4.c()
            n.T r4 = (n.C2434T) r4
            if (r4 == 0) goto L_0x005e
            boolean r5 = r4.isShown()
            if (r5 != 0) goto L_0x0025
            goto L_0x005e
        L_0x0025:
            android.view.MotionEvent r5 = android.view.MotionEvent.obtainNoHistory(r14)
            int[] r6 = r12.f20416z
            r0.getLocationOnScreen(r6)
            r0 = r6[r3]
            float r0 = (float) r0
            r7 = r6[r2]
            float r7 = (float) r7
            r5.offsetLocation(r0, r7)
            r4.getLocationOnScreen(r6)
            r0 = r6[r3]
            int r0 = -r0
            float r0 = (float) r0
            r6 = r6[r2]
            int r6 = -r6
            float r6 = (float) r6
            r5.offsetLocation(r0, r6)
            int r0 = r12.f20415y
            boolean r0 = r4.b(r5, r0)
            r5.recycle()
            int r14 = r14.getActionMasked()
            if (r14 == r2) goto L_0x0058
            if (r14 == r1) goto L_0x0058
            r14 = r2
            goto L_0x0059
        L_0x0058:
            r14 = r3
        L_0x0059:
            if (r0 == 0) goto L_0x005e
            if (r14 == 0) goto L_0x005e
            goto L_0x0086
        L_0x005e:
            int r14 = r12.f20406A
            switch(r14) {
                case 1: goto L_0x0074;
                default: goto L_0x0063;
            }
        L_0x0063:
            m.k r14 = r12.e()
            if (r14 == 0) goto L_0x0072
            boolean r0 = r14.h()
            if (r0 == 0) goto L_0x0072
            r14.dismiss()
        L_0x0072:
            r14 = 1
            goto L_0x0084
        L_0x0074:
            android.view.View r14 = r12.f20407B
            n.g r14 = (n.C2453g) r14
            n.h r14 = r14.f20716u
            N2.b r0 = r14.f20725K
            if (r0 == 0) goto L_0x0080
            r14 = 0
            goto L_0x0084
        L_0x0080:
            r14.h()
            goto L_0x0072
        L_0x0084:
            if (r14 != 0) goto L_0x0089
        L_0x0086:
            r14 = r2
            goto L_0x0137
        L_0x0089:
            r14 = r3
            goto L_0x0137
        L_0x008c:
            boolean r4 = r0.isEnabled()
            if (r4 != 0) goto L_0x0094
            goto L_0x0121
        L_0x0094:
            int r4 = r14.getActionMasked()
            if (r4 == 0) goto L_0x00f3
            if (r4 == r2) goto L_0x00ef
            r5 = 2
            if (r4 == r5) goto L_0x00a3
            if (r4 == r1) goto L_0x00ef
            goto L_0x0121
        L_0x00a3:
            int r1 = r12.f20415y
            int r1 = r14.findPointerIndex(r1)
            if (r1 < 0) goto L_0x0121
            float r4 = r14.getX(r1)
            float r14 = r14.getY(r1)
            float r1 = r12.f20408r
            float r5 = -r1
            int r6 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r6 < 0) goto L_0x00dd
            int r5 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r5 < 0) goto L_0x00dd
            int r5 = r0.getRight()
            int r6 = r0.getLeft()
            int r5 = r5 - r6
            float r5 = (float) r5
            float r5 = r5 + r1
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L_0x00dd
            int r4 = r0.getBottom()
            int r5 = r0.getTop()
            int r4 = r4 - r5
            float r4 = (float) r4
            float r4 = r4 + r1
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 >= 0) goto L_0x00dd
            goto L_0x0121
        L_0x00dd:
            r12.b()
            android.view.ViewParent r14 = r0.getParent()
            r14.requestDisallowInterceptTouchEvent(r2)
            boolean r14 = r12.f()
            if (r14 == 0) goto L_0x0121
            r14 = r2
            goto L_0x0122
        L_0x00ef:
            r12.b()
            goto L_0x0121
        L_0x00f3:
            int r14 = r14.getPointerId(r3)
            r12.f20415y = r14
            n.V r14 = r12.f20412v
            if (r14 != 0) goto L_0x0105
            n.V r14 = new n.V
            r1 = 0
            r14.<init>(r12, r1)
            r12.f20412v = r14
        L_0x0105:
            n.V r14 = r12.f20412v
            int r1 = r12.f20409s
            long r4 = (long) r1
            r0.postDelayed(r14, r4)
            n.V r14 = r12.f20413w
            if (r14 != 0) goto L_0x0119
            n.V r14 = new n.V
            r1 = 1
            r14.<init>(r12, r1)
            r12.f20413w = r14
        L_0x0119:
            n.V r14 = r12.f20413w
            int r1 = r12.f20410t
            long r4 = (long) r1
            r0.postDelayed(r14, r4)
        L_0x0121:
            r14 = r3
        L_0x0122:
            if (r14 == 0) goto L_0x0137
            long r4 = android.os.SystemClock.uptimeMillis()
            r8 = 3
            r9 = 0
            r10 = 0
            r11 = 0
            r6 = r4
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r4, r6, r8, r9, r10, r11)
            r0.onTouchEvent(r1)
            r1.recycle()
        L_0x0137:
            r12.f20414x = r14
            if (r14 != 0) goto L_0x013f
            if (r13 == 0) goto L_0x013e
            goto L_0x013f
        L_0x013e:
            return r3
        L_0x013f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: m.C2394a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public final void onViewDetachedFromWindow(View view) {
        this.f20414x = false;
        this.f20415y = -1;
        C2436V v6 = this.f20412v;
        if (v6 != null) {
            this.f20411u.removeCallbacks(v6);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C2394a(ActionMenuItemView actionMenuItemView) {
        this((View) actionMenuItemView);
        this.f20406A = 0;
        this.f20407B = actionMenuItemView;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C2394a(C2453g gVar, C2453g gVar2) {
        this((View) gVar2);
        this.f20406A = 1;
        this.f20407B = gVar;
    }

    public final void onViewAttachedToWindow(View view) {
    }
}
