package M1;

import F1.j;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.E1;
import j2.C2371a;

public final class e1 extends C2371a {
    public static final Parcelable.Creator<e1> CREATOR = new C0136e0(9);

    /* renamed from: A  reason: collision with root package name */
    public boolean f2963A;

    /* renamed from: B  reason: collision with root package name */
    public final boolean f2964B;

    /* renamed from: C  reason: collision with root package name */
    public final boolean f2965C;

    /* renamed from: D  reason: collision with root package name */
    public final boolean f2966D;
    public final boolean E;

    /* renamed from: F  reason: collision with root package name */
    public final boolean f2967F;

    /* renamed from: r  reason: collision with root package name */
    public final String f2968r;

    /* renamed from: s  reason: collision with root package name */
    public final int f2969s;

    /* renamed from: t  reason: collision with root package name */
    public final int f2970t;

    /* renamed from: u  reason: collision with root package name */
    public final boolean f2971u;

    /* renamed from: v  reason: collision with root package name */
    public final int f2972v;

    /* renamed from: w  reason: collision with root package name */
    public final int f2973w;

    /* renamed from: x  reason: collision with root package name */
    public final e1[] f2974x;

    /* renamed from: y  reason: collision with root package name */
    public final boolean f2975y;

    /* renamed from: z  reason: collision with root package name */
    public final boolean f2976z;

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00e7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e1(android.content.Context r17, F1.j[] r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r0.<init>()
            r3 = 0
            r4 = r2[r3]
            r0.f2971u = r3
            int r5 = r4.f1933a
            r6 = 1
            r7 = -3
            int r8 = r4.f1934b
            if (r5 != r7) goto L_0x001b
            r7 = -4
            if (r8 != r7) goto L_0x001b
            r7 = r6
            goto L_0x001c
        L_0x001b:
            r7 = r3
        L_0x001c:
            r0.f2976z = r7
            boolean r9 = r4.f1936d
            r0.f2966D = r9
            boolean r9 = r4.f1937e
            r0.E = r9
            boolean r10 = r4.f1939g
            r0.f2967F = r10
            if (r7 == 0) goto L_0x0037
            F1.j r5 = F1.j.f1930i
            int r8 = r5.f1933a
            r0.f2972v = r8
            int r8 = r5.f1934b
            r0.f2969s = r8
            goto L_0x004d
        L_0x0037:
            if (r9 == 0) goto L_0x0040
            r0.f2972v = r5
            int r8 = r4.f1938f
            r0.f2969s = r8
            goto L_0x004d
        L_0x0040:
            if (r10 == 0) goto L_0x0049
            r0.f2972v = r5
            int r8 = r4.f1940h
            r0.f2969s = r8
            goto L_0x004d
        L_0x0049:
            r0.f2972v = r5
            r0.f2969s = r8
        L_0x004d:
            int r5 = r0.f2972v
            r11 = -1
            if (r5 != r11) goto L_0x0054
            r5 = r6
            goto L_0x0055
        L_0x0054:
            r5 = r3
        L_0x0055:
            r11 = -2
            if (r8 != r11) goto L_0x005a
            r8 = r6
            goto L_0x005b
        L_0x005a:
            r8 = r3
        L_0x005b:
            android.content.res.Resources r11 = r1.getResources()
            android.util.DisplayMetrics r11 = r11.getDisplayMetrics()
            if (r5 == 0) goto L_0x00ea
            M1.q r12 = M1.C0159q.f3029f
            Q1.e r12 = r12.f3030a
            android.content.res.Resources r12 = r1.getResources()
            android.content.res.Configuration r12 = r12.getConfiguration()
            int r12 = r12.orientation
            r13 = 2
            if (r12 == r13) goto L_0x0077
            goto L_0x00d2
        L_0x0077:
            android.content.res.Resources r12 = r1.getResources()
            android.util.DisplayMetrics r12 = r12.getDisplayMetrics()
            int r13 = r12.heightPixels
            float r13 = (float) r13
            float r12 = r12.density
            float r13 = r13 / r12
            int r12 = (int) r13
            r13 = 600(0x258, float:8.41E-43)
            if (r12 >= r13) goto L_0x00d2
            android.content.res.Resources r12 = r1.getResources()
            android.util.DisplayMetrics r12 = r12.getDisplayMetrics()
            java.lang.String r13 = "window"
            java.lang.Object r13 = r1.getSystemService(r13)
            android.view.WindowManager r13 = (android.view.WindowManager) r13
            if (r13 == 0) goto L_0x00d2
            android.view.Display r13 = r13.getDefaultDisplay()
            r13.getRealMetrics(r12)
            int r14 = r12.heightPixels
            int r15 = r12.widthPixels
            r13.getMetrics(r12)
            int r13 = r12.heightPixels
            int r12 = r12.widthPixels
            if (r13 != r14) goto L_0x00d2
            if (r12 != r15) goto L_0x00d2
            int r12 = r11.widthPixels
            android.content.res.Resources r13 = r1.getResources()
            java.lang.String r14 = "android"
            java.lang.String r15 = "navigation_bar_width"
            java.lang.String r3 = "dimen"
            int r3 = r13.getIdentifier(r15, r3, r14)
            if (r3 <= 0) goto L_0x00cd
            android.content.res.Resources r13 = r1.getResources()
            int r3 = r13.getDimensionPixelSize(r3)
            goto L_0x00ce
        L_0x00cd:
            r3 = 0
        L_0x00ce:
            int r12 = r12 - r3
            r0.f2973w = r12
            goto L_0x00d6
        L_0x00d2:
            int r12 = r11.widthPixels
            r0.f2973w = r12
        L_0x00d6:
            float r3 = r11.density
            float r12 = (float) r12
            float r12 = r12 / r3
            double r12 = (double) r12
            int r3 = (int) r12
            double r14 = (double) r3
            double r12 = r12 - r14
            r14 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 < 0) goto L_0x00f6
            int r3 = r3 + 1
            goto L_0x00f6
        L_0x00ea:
            int r3 = r0.f2972v
            M1.q r12 = M1.C0159q.f3029f
            Q1.e r12 = r12.f3030a
            int r12 = Q1.e.l(r11, r3)
            r0.f2973w = r12
        L_0x00f6:
            if (r8 == 0) goto L_0x0110
            int r12 = r11.heightPixels
            float r12 = (float) r12
            float r13 = r11.density
            float r12 = r12 / r13
            int r12 = (int) r12
            r13 = 400(0x190, float:5.6E-43)
            if (r12 > r13) goto L_0x0106
            r12 = 32
            goto L_0x0112
        L_0x0106:
            r13 = 720(0x2d0, float:1.009E-42)
            if (r12 > r13) goto L_0x010d
            r12 = 50
            goto L_0x0112
        L_0x010d:
            r12 = 90
            goto L_0x0112
        L_0x0110:
            int r12 = r0.f2969s
        L_0x0112:
            M1.q r13 = M1.C0159q.f3029f
            Q1.e r13 = r13.f3030a
            int r11 = Q1.e.l(r11, r12)
            r0.f2970t = r11
            java.lang.String r11 = "_as"
            java.lang.String r13 = "x"
            if (r5 != 0) goto L_0x0150
            if (r8 == 0) goto L_0x0125
            goto L_0x0150
        L_0x0125:
            if (r9 != 0) goto L_0x0136
            if (r10 == 0) goto L_0x012a
            goto L_0x0136
        L_0x012a:
            if (r7 == 0) goto L_0x0131
            java.lang.String r3 = "320x50_mb"
        L_0x012e:
            r0.f2968r = r3
            goto L_0x0167
        L_0x0131:
            java.lang.String r3 = r4.f1935c
            r0.f2968r = r3
            goto L_0x0167
        L_0x0136:
            int r3 = r0.f2972v
            int r4 = r0.f2969s
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r13)
            r5.append(r4)
            r5.append(r11)
            java.lang.String r3 = r5.toString()
            goto L_0x012e
        L_0x0150:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            r4.append(r13)
            r4.append(r12)
            r4.append(r11)
            java.lang.String r3 = r4.toString()
            r0.f2968r = r3
        L_0x0167:
            int r3 = r2.length
            if (r3 <= r6) goto L_0x0182
            M1.e1[] r3 = new M1.e1[r3]
            r0.f2974x = r3
            r3 = 0
        L_0x016f:
            int r4 = r2.length
            if (r3 >= r4) goto L_0x0180
            M1.e1[] r4 = r0.f2974x
            M1.e1 r5 = new M1.e1
            r6 = r2[r3]
            r5.<init>((android.content.Context) r1, (F1.j) r6)
            r4[r3] = r5
            int r3 = r3 + 1
            goto L_0x016f
        L_0x0180:
            r1 = 0
            goto L_0x0186
        L_0x0182:
            r1 = 0
            r0.f2974x = r1
            goto L_0x0180
        L_0x0186:
            r0.f2975y = r1
            r0.f2963A = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M1.e1.<init>(android.content.Context, F1.j[]):void");
    }

    public static e1 b() {
        return new e1("interstitial_mb", 0, 0, false, 0, 0, (e1[]) null, false, false, false, false, true, false, false, false);
    }

    public static e1 c() {
        return new e1("320x50_mb", 0, 0, false, 0, 0, (e1[]) null, true, false, false, false, false, false, false, false);
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int R6 = E1.R(parcel, 20293);
        E1.L(parcel, 2, this.f2968r);
        E1.V(parcel, 3, 4);
        parcel.writeInt(this.f2969s);
        E1.V(parcel, 4, 4);
        parcel.writeInt(this.f2970t);
        E1.V(parcel, 5, 4);
        parcel.writeInt(this.f2971u ? 1 : 0);
        E1.V(parcel, 6, 4);
        parcel.writeInt(this.f2972v);
        E1.V(parcel, 7, 4);
        parcel.writeInt(this.f2973w);
        E1.O(parcel, 8, this.f2974x, i6);
        E1.V(parcel, 9, 4);
        parcel.writeInt(this.f2975y ? 1 : 0);
        E1.V(parcel, 10, 4);
        parcel.writeInt(this.f2976z ? 1 : 0);
        boolean z3 = this.f2963A;
        E1.V(parcel, 11, 4);
        parcel.writeInt(z3 ? 1 : 0);
        E1.V(parcel, 12, 4);
        parcel.writeInt(this.f2964B ? 1 : 0);
        E1.V(parcel, 13, 4);
        parcel.writeInt(this.f2965C ? 1 : 0);
        E1.V(parcel, 14, 4);
        parcel.writeInt(this.f2966D ? 1 : 0);
        E1.V(parcel, 15, 4);
        parcel.writeInt(this.E ? 1 : 0);
        E1.V(parcel, 16, 4);
        parcel.writeInt(this.f2967F ? 1 : 0);
        E1.T(parcel, R6);
    }

    public e1(String str, int i6, int i7, boolean z3, int i8, int i9, e1[] e1VarArr, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f2968r = str;
        this.f2969s = i6;
        this.f2970t = i7;
        this.f2971u = z3;
        this.f2972v = i8;
        this.f2973w = i9;
        this.f2974x = e1VarArr;
        this.f2975y = z6;
        this.f2976z = z7;
        this.f2963A = z8;
        this.f2964B = z9;
        this.f2965C = z10;
        this.f2966D = z11;
        this.E = z12;
        this.f2967F = z13;
    }

    public e1() {
        this("interstitial_mb", 0, 0, true, 0, 0, (e1[]) null, false, false, false, false, false, false, false, false);
    }

    public e1(Context context, j jVar) {
        this(context, new j[]{jVar});
    }
}
