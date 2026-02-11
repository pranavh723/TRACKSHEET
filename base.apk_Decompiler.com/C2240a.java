package e1;

import B2.i2;
import Y0.A;
import android.content.Context;
import android.content.IntentFilter;
import com.google.android.gms.internal.ads.C0986cd;

/* renamed from: e1.a  reason: case insensitive filesystem */
public final class C2240a extends e {

    /* renamed from: f  reason: collision with root package name */
    public final i2 f19317f = new i2(8, this, false);

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f19318g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2240a(Context context, C0986cd cdVar, int i6) {
        super(context, cdVar);
        this.f19318g = i6;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0036, code lost:
        if (r0.equals("android.intent.action.DEVICE_STORAGE_OK") == false) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a() {
        /*
            r5 = this;
            int r0 = r5.f19318g
            switch(r0) {
                case 0: goto L_0x008a;
                case 1: goto L_0x0045;
                default: goto L_0x0005;
            }
        L_0x0005:
            android.content.IntentFilter r0 = r5.e()
            android.content.Context r1 = r5.f19323b
            r2 = 0
            android.content.Intent r0 = r1.registerReceiver(r2, r0)
            r1 = 1
            if (r0 == 0) goto L_0x0040
            java.lang.String r2 = r0.getAction()
            if (r2 != 0) goto L_0x001a
            goto L_0x0040
        L_0x001a:
            java.lang.String r0 = r0.getAction()
            r2 = 0
            if (r0 == 0) goto L_0x003f
            int r3 = r0.hashCode()
            r4 = -1181163412(0xffffffffb998e06c, float:-2.9158907E-4)
            if (r3 == r4) goto L_0x0039
            r4 = -730838620(0xffffffffd47049a4, float:-4.12811054E12)
            if (r3 == r4) goto L_0x0030
            goto L_0x003f
        L_0x0030:
            java.lang.String r3 = "android.intent.action.DEVICE_STORAGE_OK"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0040
            goto L_0x003f
        L_0x0039:
            java.lang.String r1 = "android.intent.action.DEVICE_STORAGE_LOW"
            boolean r0 = r0.equals(r1)
        L_0x003f:
            r1 = r2
        L_0x0040:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L_0x0045:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r0.<init>(r1)
            r1 = 0
            android.content.Context r2 = r5.f19323b
            android.content.Intent r0 = r2.registerReceiver(r1, r0)
            if (r0 != 0) goto L_0x0063
            Y0.A r0 = Y0.A.e()
            java.lang.String r1 = e1.c.f19320a
            java.lang.String r2 = "getInitialState - null intent received"
            r0.c(r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x0089
        L_0x0063:
            java.lang.String r1 = "status"
            r2 = -1
            int r1 = r0.getIntExtra(r1, r2)
            java.lang.String r3 = "level"
            int r3 = r0.getIntExtra(r3, r2)
            java.lang.String r4 = "scale"
            int r0 = r0.getIntExtra(r4, r2)
            float r2 = (float) r3
            float r0 = (float) r0
            float r2 = r2 / r0
            r0 = 1
            if (r1 == r0) goto L_0x0085
            r1 = 1041865114(0x3e19999a, float:0.15)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x0084
            goto L_0x0085
        L_0x0084:
            r0 = 0
        L_0x0085:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L_0x0089:
            return r0
        L_0x008a:
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r0.<init>(r1)
            r1 = 0
            android.content.Context r2 = r5.f19323b
            android.content.Intent r0 = r2.registerReceiver(r1, r0)
            if (r0 != 0) goto L_0x00a8
            Y0.A r0 = Y0.A.e()
            java.lang.String r1 = e1.b.f19319a
            java.lang.String r2 = "getInitialState - null intent received"
            r0.c(r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x00bd
        L_0x00a8:
            java.lang.String r1 = "status"
            r2 = -1
            int r0 = r0.getIntExtra(r1, r2)
            r1 = 2
            if (r0 == r1) goto L_0x00b8
            r1 = 5
            if (r0 != r1) goto L_0x00b6
            goto L_0x00b8
        L_0x00b6:
            r0 = 0
            goto L_0x00b9
        L_0x00b8:
            r0 = 1
        L_0x00b9:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L_0x00bd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e1.C2240a.a():java.lang.Object");
    }

    public final void c() {
        A.e().a(d.f19321a, getClass().getSimpleName().concat(": registering receiver"));
        this.f19323b.registerReceiver(this.f19317f, e());
    }

    public final void d() {
        A.e().a(d.f19321a, getClass().getSimpleName().concat(": unregistering receiver"));
        this.f19323b.unregisterReceiver(this.f19317f);
    }

    public final IntentFilter e() {
        switch (this.f19318g) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.CHARGING");
                intentFilter.addAction("android.os.action.DISCHARGING");
                return intentFilter;
            case 1:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.BATTERY_OKAY");
                intentFilter2.addAction("android.intent.action.BATTERY_LOW");
                return intentFilter2;
            default:
                IntentFilter intentFilter3 = new IntentFilter();
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_OK");
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_LOW");
                return intentFilter3;
        }
    }
}
