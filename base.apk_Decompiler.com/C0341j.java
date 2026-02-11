package P1;

import L1.m;
import M1.r;
import Q1.j;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import com.google.android.gms.internal.ads.C1440mt;
import com.google.android.gms.internal.ads.Cl;
import com.google.android.gms.internal.ads.H7;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import n.C2477s;

/* renamed from: P1.j  reason: case insensitive filesystem */
public final class C0341j {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4555a;

    /* renamed from: b  reason: collision with root package name */
    public final Cl f4556b;

    /* renamed from: c  reason: collision with root package name */
    public String f4557c;

    /* renamed from: d  reason: collision with root package name */
    public String f4558d;

    /* renamed from: e  reason: collision with root package name */
    public String f4559e;

    /* renamed from: f  reason: collision with root package name */
    public String f4560f;

    /* renamed from: g  reason: collision with root package name */
    public int f4561g = 0;

    /* renamed from: h  reason: collision with root package name */
    public final int f4562h;

    /* renamed from: i  reason: collision with root package name */
    public PointF f4563i;
    public PointF j;

    /* renamed from: k  reason: collision with root package name */
    public final C1440mt f4564k;

    /* renamed from: l  reason: collision with root package name */
    public final C0333b f4565l = new C0333b(this, 1);

    public C0341j(Context context) {
        this.f4555a = context;
        this.f4562h = ViewConfiguration.get(context).getScaledTouchSlop();
        m mVar = m.f2706B;
        mVar.f2725s.f();
        this.f4564k = (C1440mt) mVar.f2725s.f19371c;
        this.f4556b = (Cl) mVar.f2720n.f4578g;
    }

    public static final int e(ArrayList arrayList, String str, boolean z3) {
        if (!z3) {
            return -1;
        }
        arrayList.add(str);
        return arrayList.size() - 1;
    }

    public final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int historySize = motionEvent.getHistorySize();
        int pointerCount = motionEvent.getPointerCount();
        if (actionMasked == 0) {
            this.f4561g = 0;
            this.f4563i = new PointF(motionEvent.getX(0), motionEvent.getY(0));
            return;
        }
        int i6 = this.f4561g;
        if (i6 != -1) {
            C0333b bVar = this.f4565l;
            C1440mt mtVar = this.f4564k;
            if (i6 == 0) {
                if (actionMasked == 5) {
                    this.f4561g = 5;
                    this.j = new PointF(motionEvent.getX(1), motionEvent.getY(1));
                    mtVar.postDelayed(bVar, ((Long) r.f3035d.f3038c.a(H7.f9860F4)).longValue());
                }
            } else if (i6 == 5) {
                if (pointerCount == 2) {
                    if (actionMasked == 2) {
                        boolean z3 = false;
                        for (int i7 = 0; i7 < historySize; i7++) {
                            z3 |= !d(motionEvent.getHistoricalX(0, i7), motionEvent.getHistoricalY(0, i7), motionEvent.getHistoricalX(1, i7), motionEvent.getHistoricalY(1, i7));
                        }
                        if (d(motionEvent.getX(), motionEvent.getY(), motionEvent.getX(1), motionEvent.getY(1)) && !z3) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.f4561g = -1;
                mtVar.removeCallbacks(bVar);
            }
        }
    }

    public final void b() {
        String str;
        Context context = this.f4555a;
        try {
            if (!(context instanceof Activity)) {
                j.h("Can not create dialog without Activity Context");
                return;
            }
            m mVar = m.f2706B;
            C0344m mVar2 = mVar.f2720n;
            synchronized (mVar2.f4574c) {
                str = (String) mVar2.f4576e;
            }
            String str2 = "Creative preview (enabled)";
            if (true == TextUtils.isEmpty(str)) {
                str2 = "Creative preview";
            }
            String str3 = "Troubleshooting (enabled)";
            if (true != mVar.f2720n.o()) {
                str3 = "Troubleshooting";
            }
            ArrayList arrayList = new ArrayList();
            int e4 = e(arrayList, "Ad information", true);
            int e6 = e(arrayList, str2, true);
            int e7 = e(arrayList, str3, true);
            boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.V8)).booleanValue();
            int e8 = e(arrayList, "Open ad inspector", booleanValue);
            int e9 = e(arrayList, "Ad inspector settings", booleanValue);
            AlertDialog.Builder j5 = K.j(context);
            j5.setTitle("Select a debug mode").setItems((CharSequence[]) arrayList.toArray(new String[0]), new C0337f(this, e4, e6, e7, e8, e9));
            j5.create().show();
        } catch (WindowManager.BadTokenException e10) {
            F.n("", e10);
        }
    }

    public final void c(Context context) {
        int i6;
        ArrayList arrayList = new ArrayList();
        int e4 = e(arrayList, "None", true);
        int e6 = e(arrayList, "Shake", true);
        int e7 = e(arrayList, "Flick", true);
        int ordinal = this.f4556b.f9209r.ordinal();
        if (ordinal == 1) {
            i6 = e6;
        } else if (ordinal != 2) {
            i6 = e4;
        } else {
            i6 = e7;
        }
        K k5 = m.f2706B.f2710c;
        AlertDialog.Builder j5 = K.j(context);
        AtomicInteger atomicInteger = new AtomicInteger(i6);
        j5.setTitle("Setup gesture");
        j5.setSingleChoiceItems((CharSequence[]) arrayList.toArray(new String[0]), i6, new C0338g(0, atomicInteger));
        j5.setNegativeButton("Dismiss", new C0338g(1, this));
        j5.setPositiveButton("Save", new C0339h(this, atomicInteger, i6, e6, e7));
        j5.setOnCancelListener(new C0340i(this));
        j5.create().show();
    }

    public final boolean d(float f6, float f7, float f8, float f9) {
        float abs = Math.abs(this.f4563i.x - f6);
        int i6 = this.f4562h;
        if (abs >= ((float) i6) || Math.abs(this.f4563i.y - f7) >= ((float) i6) || Math.abs(this.j.x - f8) >= ((float) i6) || Math.abs(this.j.y - f9) >= ((float) i6)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append("{Dialog: ");
        sb.append(this.f4557c);
        sb.append(",DebugSignal: ");
        sb.append(this.f4560f);
        sb.append(",AFMA Version: ");
        sb.append(this.f4559e);
        sb.append(",Ad Unit ID: ");
        return C2477s.h(sb, this.f4558d, "}");
    }
}
