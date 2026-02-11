package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import P1.F;
import P1.G;
import P1.K;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.stoopidideas.attendex.R;
import i2.y;
import java.util.HashMap;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.Qd  reason: case insensitive filesystem */
public final class C0808Qd extends FrameLayout {

    /* renamed from: A  reason: collision with root package name */
    public boolean f11501A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f11502B;

    /* renamed from: C  reason: collision with root package name */
    public long f11503C;

    /* renamed from: D  reason: collision with root package name */
    public long f11504D;
    public String E;

    /* renamed from: F  reason: collision with root package name */
    public String[] f11505F;

    /* renamed from: G  reason: collision with root package name */
    public Bitmap f11506G;

    /* renamed from: H  reason: collision with root package name */
    public final ImageView f11507H;
    public boolean I;

    /* renamed from: r  reason: collision with root package name */
    public final C0816Re f11508r;

    /* renamed from: s  reason: collision with root package name */
    public final FrameLayout f11509s;

    /* renamed from: t  reason: collision with root package name */
    public final View f11510t;

    /* renamed from: u  reason: collision with root package name */
    public final N7 f11511u;

    /* renamed from: v  reason: collision with root package name */
    public final C0801Pd f11512v;

    /* renamed from: w  reason: collision with root package name */
    public final long f11513w;

    /* renamed from: x  reason: collision with root package name */
    public final C0787Nd f11514x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f11515y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f11516z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0808Qd(Context context, C0816Re re, int i6, boolean z3, N7 n7, C0843Vd vd, Yk yk) {
        super(context);
        N7 n72;
        C0787Nd nd;
        String str;
        C0787Nd md;
        N7 n73 = n7;
        this.f11508r = re;
        this.f11511u = n73;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f11509s = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        y.h(re.f11636r.f12254x);
        C0837Ue ue = re.f11636r;
        Object obj = ue.f12254x.f99s;
        C0850Wd wd = new C0850Wd(context, ue.f12252v, ue.L0(), n73, ue.f12234d0);
        if (i6 == 3) {
            nd = new C0725Ee(context, wd);
            n72 = n7;
        } else {
            if (i6 == 2) {
                ue.P().getClass();
                md = new C0987ce(context, wd, re, z3, vd, yk);
                n72 = n7;
            } else {
                boolean b6 = ue.P().b();
                Context context2 = context;
                N7 n74 = n7;
                C0850Wd wd2 = new C0850Wd(context2, ue.f12252v, ue.L0(), n74, ue.f12234d0);
                boolean z6 = b6;
                n72 = n74;
                md = new C0780Md(context2, re, z3, z6, wd2, yk);
            }
            nd = md;
        }
        this.f11514x = nd;
        View view = new View(context);
        this.f11510t = view;
        view.setBackgroundColor(0);
        frameLayout.addView(nd, new FrameLayout.LayoutParams(-1, -1, 17));
        D7 d7 = H7.f9893L;
        r rVar = r.f3035d;
        if (((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(view);
        }
        if (((Boolean) rVar.f3038c.a(H7.I)).booleanValue()) {
            k();
        }
        this.f11507H = new ImageView(context);
        this.f11513w = ((Long) rVar.f3038c.a(H7.f9907N)).longValue();
        boolean booleanValue = ((Boolean) rVar.f3038c.a(H7.f9887K)).booleanValue();
        this.f11502B = booleanValue;
        if (true != booleanValue) {
            str = "0";
        } else {
            str = "1";
        }
        n72.b("spinner_used", str);
        this.f11512v = new C0801Pd(this);
        nd.v(this);
    }

    public final void a(int i6, int i7, int i8, int i9) {
        if (F.o()) {
            StringBuilder k5 = C2477s.k("Set video bounds to x:", i6, ";y:", i7, ";w:");
            k5.append(i8);
            k5.append(";h:");
            k5.append(i9);
            F.m(k5.toString());
        }
        if (i8 != 0 && i9 != 0) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i8, i9);
            layoutParams.setMargins(i6, i7, 0, 0);
            this.f11509s.setLayoutParams(layoutParams);
            requestLayout();
        }
    }

    public final void b() {
        C0816Re re = this.f11508r;
        if (re.d() != null && this.f11516z && !this.f11501A) {
            re.d().getWindow().clearFlags(128);
            this.f11516z = false;
        }
    }

    public final void c(String str, String... strArr) {
        Integer num;
        HashMap hashMap = new HashMap();
        C0787Nd nd = this.f11514x;
        if (nd != null) {
            num = nd.A();
        } else {
            num = null;
        }
        if (num != null) {
            hashMap.put("playerId", num.toString());
        }
        hashMap.put("event", str);
        String str2 = null;
        for (String str3 : strArr) {
            if (str2 == null) {
                str2 = str3;
            } else {
                hashMap.put(str2, str3);
                str2 = null;
            }
        }
        this.f11508r.a("onVideoEvent", hashMap);
    }

    public final void d() {
        if (((Boolean) r.f3035d.f3038c.a(H7.f9955U1)).booleanValue()) {
            this.f11512v.a();
        }
        c("ended", new String[0]);
        b();
    }

    public final void e() {
        c("pause", new String[0]);
        b();
        this.f11515y = false;
    }

    public final void f() {
        boolean z3 = false;
        if (((Boolean) r.f3035d.f3038c.a(H7.f9955U1)).booleanValue()) {
            C0801Pd pd = this.f11512v;
            pd.f11393s = false;
            G g6 = K.f4520l;
            g6.removeCallbacks(pd);
            g6.postDelayed(pd, 250);
        }
        C0816Re re = this.f11508r;
        if (re.d() != null && !this.f11516z) {
            if ((re.d().getWindow().getAttributes().flags & 128) != 0) {
                z3 = true;
            }
            this.f11501A = z3;
            if (!z3) {
                re.d().getWindow().addFlags(128);
                this.f11516z = true;
            }
        }
        this.f11515y = true;
    }

    public final void finalize() {
        try {
            this.f11512v.a();
            C0787Nd nd = this.f11514x;
            if (nd != null) {
                C0724Ed.f9486f.execute(new O4(13, (Object) nd));
            }
        } finally {
            super.finalize();
        }
    }

    public final void g() {
        C0787Nd nd = this.f11514x;
        if (nd != null && this.f11504D == 0) {
            c("canplaythrough", "duration", String.valueOf(((float) nd.k()) / 1000.0f), "videoWidth", String.valueOf(nd.m()), "videoHeight", String.valueOf(nd.l()));
        }
    }

    public final void h() {
        this.f11510t.setVisibility(4);
        K.f4520l.post(new C0794Od(this, 0));
    }

    public final void i() {
        if (this.I && this.f11506G != null) {
            ImageView imageView = this.f11507H;
            if (imageView.getParent() == null) {
                imageView.setImageBitmap(this.f11506G);
                imageView.invalidate();
                FrameLayout frameLayout = this.f11509s;
                frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.bringChildToFront(imageView);
            }
        }
        this.f11512v.a();
        this.f11504D = this.f11503C;
        K.f4520l.post(new C0794Od(this, 2));
    }

    public final void j(int i6, int i7) {
        if (this.f11502B) {
            D7 d7 = H7.f9900M;
            r rVar = r.f3035d;
            int max = Math.max(i6 / ((Integer) rVar.f3038c.a(d7)).intValue(), 1);
            int max2 = Math.max(i7 / ((Integer) rVar.f3038c.a(d7)).intValue(), 1);
            Bitmap bitmap = this.f11506G;
            if (bitmap == null || bitmap.getWidth() != max || this.f11506G.getHeight() != max2) {
                this.f11506G = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                this.I = false;
            }
        }
    }

    public final void k() {
        String str;
        C0787Nd nd = this.f11514x;
        if (nd != null) {
            TextView textView = new TextView(nd.getContext());
            Resources b6 = m.f2706B.f2714g.b();
            if (b6 == null) {
                str = "AdMob - ";
            } else {
                str = b6.getString(R.string.watermark_label_prefix);
            }
            textView.setText(String.valueOf(str).concat(nd.r()));
            textView.setTextColor(-65536);
            textView.setBackgroundColor(-256);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
            FrameLayout frameLayout = this.f11509s;
            frameLayout.addView(textView, layoutParams);
            frameLayout.bringChildToFront(textView);
        }
    }

    public final void l() {
        C0787Nd nd = this.f11514x;
        if (nd != null) {
            long i6 = (long) nd.i();
            if (this.f11503C != i6 && i6 > 0) {
                float f6 = ((float) i6) / 1000.0f;
                if (((Boolean) r.f3035d.f3038c.a(H7.f9943S1)).booleanValue()) {
                    String valueOf = String.valueOf(f6);
                    String valueOf2 = String.valueOf(nd.q());
                    String valueOf3 = String.valueOf(nd.o());
                    String valueOf4 = String.valueOf(nd.p());
                    String valueOf5 = String.valueOf(nd.j());
                    m.f2706B.j.getClass();
                    c("timeupdate", "time", valueOf, "totalBytes", valueOf2, "qoeCachedBytes", valueOf3, "qoeLoadedBytes", valueOf4, "droppedFrames", valueOf5, "reportTime", String.valueOf(System.currentTimeMillis()));
                } else {
                    c("timeupdate", "time", String.valueOf(f6));
                }
                this.f11503C = i6;
            }
        }
    }

    public final void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        C0801Pd pd = this.f11512v;
        if (z3) {
            pd.f11393s = false;
            G g6 = K.f4520l;
            g6.removeCallbacks(pd);
            g6.postDelayed(pd, 250);
        } else {
            pd.a();
            this.f11504D = this.f11503C;
        }
        K.f4520l.post(new C0801Pd(this, z3, 0));
    }

    public final void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        boolean z3 = false;
        C0801Pd pd = this.f11512v;
        if (i6 == 0) {
            pd.f11393s = false;
            G g6 = K.f4520l;
            g6.removeCallbacks(pd);
            g6.postDelayed(pd, 250);
            z3 = true;
        } else {
            pd.a();
            this.f11504D = this.f11503C;
        }
        K.f4520l.post(new C0801Pd(this, z3, 1));
    }
}
