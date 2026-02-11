package com.google.android.gms.internal.ads;

import C.T;
import M1.r;
import N1.a;
import O1.d;
import P1.K;
import Q1.j;
import Q1.m;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.stoopidideas.attendex.R;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p2.C2573a;
import p2.C2574b;

public final class Em extends E5 implements C0722Eb {

    /* renamed from: y  reason: collision with root package name */
    public static final /* synthetic */ int f9525y = 0;

    /* renamed from: r  reason: collision with root package name */
    public final HashMap f9526r = new HashMap();

    /* renamed from: s  reason: collision with root package name */
    public final Context f9527s;

    /* renamed from: t  reason: collision with root package name */
    public final Yk f9528t;

    /* renamed from: u  reason: collision with root package name */
    public final m f9529u;

    /* renamed from: v  reason: collision with root package name */
    public final C2004zm f9530v;

    /* renamed from: w  reason: collision with root package name */
    public String f9531w;

    /* renamed from: x  reason: collision with root package name */
    public String f9532x;

    public Em(Context context, C2004zm zmVar, m mVar, Yk yk) {
        super("com.google.android.gms.ads.internal.offline.IOfflineUtils");
        this.f9527s = context;
        this.f9528t = yk;
        this.f9529u = mVar;
        this.f9530v = zmVar;
    }

    public static void c4(Context context, Yk yk, C2004zm zmVar, String str, String str2, Map map) {
        String str3;
        String str4;
        L1.m mVar = L1.m.f2706B;
        if (true != mVar.f2714g.a(context)) {
            str3 = "offline";
        } else {
            str3 = "online";
        }
        if (yk != null) {
            C0841Vb a6 = yk.a();
            a6.l("gqi", str);
            a6.l("action", str2);
            a6.l("device_connectivity", str3);
            mVar.j.getClass();
            a6.l("event_timestamp", String.valueOf(System.currentTimeMillis()));
            for (Map.Entry entry : map.entrySet()) {
                a6.l((String) entry.getKey(), (String) entry.getValue());
            }
            str4 = ((Yk) a6.f12406t).f12929a.f13550f.a((ConcurrentHashMap) a6.f12405s);
        } else {
            str4 = "";
        }
        String str5 = str4;
        L1.m.f2706B.j.getClass();
        N3 n32 = new N3(2, System.currentTimeMillis(), str, str5);
        zmVar.getClass();
        zmVar.b(new Xi(25, (Object) zmVar, (Object) n32));
    }

    public static final PendingIntent e4(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setAction(str);
        intent.putExtra("offline_notification_action", str);
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str3);
        if (Build.VERSION.SDK_INT < 29 || !str.equals("offline_notification_clicked")) {
            intent.setClassName(context, "com.google.android.gms.ads.AdService");
            return PendingIntent.getService(context, 0, C1835vt.a(1140850688, intent), 1140850688);
        }
        intent.setClassName(context, "com.google.android.gms.ads.NotificationHandlerActivity");
        return PendingIntent.getActivity(context, 0, C1835vt.a(201326592, intent), 201326592);
    }

    public static String f4(int i6, String str) {
        Resources b6 = L1.m.f2706B.f2714g.b();
        if (b6 != null) {
            try {
                return b6.getString(i6);
            } catch (Resources.NotFoundException unused) {
            }
        }
        return str;
    }

    public final void a2(C2573a aVar) {
        C1916xm xmVar = (C1916xm) C2574b.j2(aVar);
        Activity activity = xmVar.f17645a;
        this.f9531w = xmVar.f17647c;
        this.f9532x = xmVar.f17648d;
        boolean booleanValue = ((Boolean) r.f3035d.f3038c.a(H7.i8)).booleanValue();
        d dVar = xmVar.f17646b;
        if (!booleanValue) {
            g4(this.f9531w, "dialog_impression", C1180gv.f14330x);
            K k5 = L1.m.f2706B.f2710c;
            AlertDialog.Builder j = K.j(activity);
            j.setTitle(f4(R.string.offline_opt_in_title, "Open ad when you're back online.")).setMessage(f4(R.string.offline_opt_in_message, "We'll send you a notification with a link to the advertiser site.")).setPositiveButton(f4(R.string.offline_opt_in_confirm, "OK"), new Am(this, activity, dVar, 1)).setNegativeButton(f4(R.string.offline_opt_in_decline, "No thanks"), new Bm(1, this, dVar)).setOnCancelListener(new Cm(this, dVar, 1));
            j.create().show();
            return;
        }
        i4(activity, dVar);
    }

    public final boolean b4(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 1:
                F5.b(parcel);
                l0((Intent) F5.a(parcel, Intent.CREATOR));
                break;
            case 2:
                C2573a L12 = C2574b.L1(parcel.readStrongBinder());
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                F5.b(parcel);
                m3(L12, new a(readString, readString2, ""));
                break;
            case 3:
                g();
                break;
            case 4:
                C2573a L13 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                a2(L13);
                break;
            case 5:
                String[] createStringArray = parcel.createStringArray();
                int[] createIntArray = parcel.createIntArray();
                C2573a L14 = C2574b.L1(parcel.readStrongBinder());
                F5.b(parcel);
                m2(createStringArray, createIntArray, L14);
                break;
            case 6:
                F5.b(parcel);
                m3(C2574b.L1(parcel.readStrongBinder()), (a) F5.a(parcel, a.CREATOR));
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    public final void d4(String str, C1562pj pjVar) {
        L8 l8;
        String p6 = pjVar.p();
        String b6 = pjVar.b();
        String str2 = "";
        if (TextUtils.isEmpty(p6)) {
            if (b6 != null) {
                p6 = b6;
            } else {
                p6 = str2;
            }
        }
        L8 k5 = pjVar.k();
        if (k5 != null) {
            try {
                str2 = k5.b().toString();
            } catch (RemoteException unused) {
            }
        }
        synchronized (pjVar) {
            l8 = pjVar.f15948s;
        }
        Drawable drawable = null;
        if (l8 != null) {
            try {
                C2573a c2 = l8.c();
                if (c2 != null) {
                    drawable = (Drawable) C2574b.j2(c2);
                }
            } catch (RemoteException unused2) {
            }
        }
        this.f9526r.put(str, new C1872wm(p6, str2, drawable));
    }

    public final void g() {
        this.f9530v.b(new Sn(22, this.f9529u));
    }

    public final void g4(String str, String str2, Map map) {
        c4(this.f9527s, this.f9528t, this.f9530v, str, str2, map);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h4() {
        /*
            r7 = this;
            android.content.Context r0 = r7.f9527s
            L1.m r1 = L1.m.f2706B     // Catch:{ RemoteException -> 0x0022 }
            P1.K r1 = r1.f2710c     // Catch:{ RemoteException -> 0x0022 }
            P1.w r1 = P1.K.a(r0)     // Catch:{ RemoteException -> 0x0022 }
            p2.b r2 = new p2.b     // Catch:{ RemoteException -> 0x0022 }
            r2.<init>(r0)     // Catch:{ RemoteException -> 0x0022 }
            N1.a r3 = new N1.a     // Catch:{ RemoteException -> 0x0022 }
            java.lang.String r4 = r7.f9532x     // Catch:{ RemoteException -> 0x0022 }
            java.lang.String r5 = r7.f9531w     // Catch:{ RemoteException -> 0x0022 }
            java.util.HashMap r6 = r7.f9526r     // Catch:{ RemoteException -> 0x0022 }
            java.lang.Object r6 = r6.get(r5)     // Catch:{ RemoteException -> 0x0022 }
            com.google.android.gms.internal.ads.wm r6 = (com.google.android.gms.internal.ads.C1872wm) r6     // Catch:{ RemoteException -> 0x0022 }
            if (r6 != 0) goto L_0x0024
            java.lang.String r6 = ""
            goto L_0x0026
        L_0x0022:
            r0 = move-exception
            goto L_0x003f
        L_0x0024:
            java.lang.String r6 = r6.f17416b     // Catch:{ RemoteException -> 0x0022 }
        L_0x0026:
            r3.<init>(r4, r5, r6)     // Catch:{ RemoteException -> 0x0022 }
            boolean r2 = r1.zzg(r2, r3)     // Catch:{ RemoteException -> 0x0022 }
            if (r2 != 0) goto L_0x0045
            p2.b r3 = new p2.b     // Catch:{ RemoteException -> 0x003d }
            r3.<init>(r0)     // Catch:{ RemoteException -> 0x003d }
            java.lang.String r0 = r7.f9532x     // Catch:{ RemoteException -> 0x003d }
            java.lang.String r4 = r7.f9531w     // Catch:{ RemoteException -> 0x003d }
            boolean r2 = r1.zzf(r3, r0, r4)     // Catch:{ RemoteException -> 0x003d }
            goto L_0x0045
        L_0x003d:
            r0 = move-exception
            goto L_0x0040
        L_0x003f:
            r2 = 0
        L_0x0040:
            java.lang.String r1 = "Failed to schedule offline notification poster."
            Q1.j.g(r1, r0)
        L_0x0045:
            if (r2 != 0) goto L_0x0057
            com.google.android.gms.internal.ads.zm r0 = r7.f9530v
            java.lang.String r1 = r7.f9531w
            r0.a(r1)
            java.lang.String r0 = r7.f9531w
            com.google.android.gms.internal.ads.gv r1 = com.google.android.gms.internal.ads.C1180gv.f14330x
            java.lang.String r2 = "offline_notification_worker_not_scheduled"
            r7.g4(r0, r2, r1)
        L_0x0057:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Em.h4():void");
    }

    public final void i4(Activity activity, d dVar) {
        K k5 = L1.m.f2706B.f2710c;
        if (!new T(activity).f1569b.areNotificationsEnabled()) {
            int i6 = Build.VERSION.SDK_INT;
            C1180gv gvVar = C1180gv.f14330x;
            if (i6 < 33) {
                AlertDialog.Builder j = K.j(activity);
                j.setTitle(f4(R.string.notifications_permission_title, "Allow app to send you notifications?")).setPositiveButton(f4(R.string.notifications_permission_confirm, "Allow"), new Am(this, activity, dVar, 0)).setNegativeButton(f4(R.string.notifications_permission_decline, "Don't allow"), new Bm(0, this, dVar)).setOnCancelListener(new Cm(this, dVar, 0));
                j.create().show();
                g4(this.f9531w, "rtsdi", gvVar);
                return;
            }
            activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 12345);
            g4(this.f9531w, "asnpdi", gvVar);
            return;
        }
        h4();
        j4(activity, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0037 A[SYNTHETIC, Splitter:B:10:0x0037] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j4(android.app.Activity r7, O1.d r8) {
        /*
            r6 = this;
            L1.m r0 = L1.m.f2706B
            P1.K r1 = r0.f2710c
            android.app.AlertDialog$Builder r1 = P1.K.j(r7)
            com.google.android.gms.internal.ads.Fe r2 = new com.google.android.gms.internal.ads.Fe
            r3 = 2
            r2.<init>(r3, r8)
            android.app.AlertDialog$Builder r1 = r1.setOnCancelListener(r2)
            com.google.android.gms.internal.ads.xd r0 = r0.f2714g
            android.content.res.Resources r0 = r0.b()
            r2 = 0
            if (r0 != 0) goto L_0x001d
        L_0x001b:
            r0 = r2
            goto L_0x0024
        L_0x001d:
            r3 = 2131427974(0x7f0b0286, float:1.847758E38)
            android.content.res.XmlResourceParser r0 = r0.getLayout(r3)     // Catch:{ NotFoundException -> 0x001b }
        L_0x0024:
            java.lang.String r3 = "Thanks for your interest.\nWe will share more once you're back online."
            r4 = 2131624014(0x7f0e004e, float:1.8875196E38)
            if (r0 != 0) goto L_0x0037
            java.lang.String r7 = f4(r4, r3)
            r1.setMessage(r7)
            android.app.AlertDialog r7 = r1.create()
            goto L_0x00a0
        L_0x0037:
            android.view.LayoutInflater r7 = r7.getLayoutInflater()     // Catch:{ NotFoundException -> 0x0095 }
            android.view.View r7 = r7.inflate(r0, r2)     // Catch:{ NotFoundException -> 0x0095 }
            r1.setView(r7)
            java.util.HashMap r0 = r6.f9526r
            java.lang.String r3 = r6.f9531w
            java.lang.Object r3 = r0.get(r3)
            com.google.android.gms.internal.ads.wm r3 = (com.google.android.gms.internal.ads.C1872wm) r3
            if (r3 != 0) goto L_0x0051
            java.lang.String r3 = ""
            goto L_0x0053
        L_0x0051:
            java.lang.String r3 = r3.f17415a
        L_0x0053:
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            r5 = 0
            if (r4 != 0) goto L_0x0069
            r4 = 2131231556(0x7f080344, float:1.8079196E38)
            android.view.View r4 = r7.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r4.setVisibility(r5)
            r4.setText(r3)
        L_0x0069:
            java.lang.String r3 = r6.f9531w
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.ads.wm r0 = (com.google.android.gms.internal.ads.C1872wm) r0
            if (r0 != 0) goto L_0x0074
            goto L_0x0076
        L_0x0074:
            android.graphics.drawable.Drawable r2 = r0.f17417c
        L_0x0076:
            if (r2 == 0) goto L_0x0084
            r0 = 2131231557(0x7f080345, float:1.8079198E38)
            android.view.View r7 = r7.findViewById(r0)
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r7.setImageDrawable(r2)
        L_0x0084:
            android.app.AlertDialog r7 = r1.create()
            android.view.Window r0 = r7.getWindow()
            android.graphics.drawable.ColorDrawable r1 = new android.graphics.drawable.ColorDrawable
            r1.<init>(r5)
            r0.setBackgroundDrawable(r1)
            goto L_0x00a0
        L_0x0095:
            java.lang.String r7 = f4(r4, r3)
            r1.setMessage(r7)
            android.app.AlertDialog r7 = r1.create()
        L_0x00a0:
            r7.show()
            java.util.Timer r0 = new java.util.Timer
            r0.<init>()
            com.google.android.gms.internal.ads.Dm r1 = new com.google.android.gms.internal.ads.Dm
            r1.<init>((android.app.AlertDialog) r7, (java.util.Timer) r0, (O1.d) r8)
            r7 = 3000(0xbb8, double:1.482E-320)
            r0.schedule(r1, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Em.j4(android.app.Activity, O1.d):void");
    }

    public final void l0(Intent intent) {
        C2004zm zmVar = this.f9530v;
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra == null) {
            return;
        }
        if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
            String stringExtra2 = intent.getStringExtra("gws_query_id");
            String stringExtra3 = intent.getStringExtra("uri");
            C1907xd xdVar = L1.m.f2706B.f2714g;
            Context context = this.f9527s;
            boolean a6 = xdVar.a(context);
            HashMap hashMap = new HashMap();
            char c2 = 2;
            if (stringExtra.equals("offline_notification_clicked")) {
                hashMap.put("offline_notification_action", "offline_notification_clicked");
                if (true == a6) {
                    c2 = 1;
                }
                hashMap.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                hashMap.put("olaih", String.valueOf(stringExtra3.startsWith("http")));
                try {
                    Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                    if (launchIntentForPackage == null) {
                        launchIntentForPackage = new Intent("android.intent.action.VIEW");
                        launchIntentForPackage.setData(Uri.parse(stringExtra3));
                    }
                    launchIntentForPackage.addFlags(268435456);
                    context.startActivity(launchIntentForPackage);
                    hashMap.put("olaa", "olas");
                } catch (ActivityNotFoundException unused) {
                    hashMap.put("olaa", "olaf");
                }
            } else {
                hashMap.put("offline_notification_action", "offline_notification_dismissed");
            }
            g4(stringExtra2, "offline_notification_action", hashMap);
            try {
                SQLiteDatabase writableDatabase = zmVar.getWritableDatabase();
                if (c2 == 1) {
                    zmVar.f18061s.execute(new C1710t((Object) writableDatabase, (Object) stringExtra2, (Object) this.f9529u, 5));
                    return;
                }
                writableDatabase.delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{stringExtra2, Integer.toString(0)});
            } catch (SQLiteException e4) {
                j.f("Failed to get writable offline buffering database: ".concat(e4.toString()));
            }
        }
    }

    public final void m2(String[] strArr, int[] iArr, C2573a aVar) {
        int i6 = 0;
        while (i6 < strArr.length) {
            if (!strArr[i6].equals("android.permission.POST_NOTIFICATIONS")) {
                i6++;
            } else {
                C1916xm xmVar = (C1916xm) C2574b.j2(aVar);
                Activity activity = xmVar.f17645a;
                HashMap hashMap = new HashMap();
                int i7 = iArr[i6];
                d dVar = xmVar.f17646b;
                if (i7 == 0) {
                    hashMap.put("dialog_action", "confirm");
                    h4();
                    j4(activity, dVar);
                } else {
                    hashMap.put("dialog_action", "dismiss");
                    if (dVar != null) {
                        dVar.r();
                    }
                }
                g4(this.f9531w, "asnpdc", hashMap);
                return;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v14, types: [C.k, C.I] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00b8 A[SYNTHETIC, Splitter:B:17:0x00b8] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m3(p2.C2573a r8, N1.a r9) {
        /*
            r7 = this;
            java.lang.Object r8 = p2.C2574b.j2(r8)
            android.content.Context r8 = (android.content.Context) r8
            java.lang.String r0 = r9.f3367r
            java.util.HashMap r1 = r7.f9526r
            java.lang.String r2 = r7.f9531w
            java.lang.Object r1 = r1.get(r2)
            com.google.android.gms.internal.ads.wm r1 = (com.google.android.gms.internal.ads.C1872wm) r1
            if (r1 != 0) goto L_0x0017
            java.lang.String r1 = ""
            goto L_0x0019
        L_0x0017:
            java.lang.String r1 = r1.f17415a
        L_0x0019:
            L1.m r2 = L1.m.f2706B
            B2.C r2 = r2.f2712e
            r2.r(r8)
            java.lang.String r2 = "offline_notification_clicked"
            java.lang.String r3 = r9.f3368s
            android.app.PendingIntent r2 = e4(r8, r2, r3, r0)
            java.lang.String r4 = "offline_notification_dismissed"
            android.app.PendingIntent r0 = e4(r8, r4, r3, r0)
            C.n r4 = new C.n
            java.lang.String r5 = "offline_notification_channel"
            r4.<init>(r8, r5)
            boolean r5 = android.text.TextUtils.isEmpty(r1)
            if (r5 != 0) goto L_0x0053
            r5 = 2131624016(0x7f0e0050, float:1.88752E38)
            java.lang.String r6 = "You are back online! Continue learning about %s"
            java.lang.String r5 = f4(r5, r6)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r1 = java.lang.String.format(r5, r1)
            java.lang.CharSequence r1 = C.C0104n.b(r1)
            r4.f1618e = r1
            goto L_0x0062
        L_0x0053:
            r1 = 2131624015(0x7f0e004f, float:1.8875198E38)
            java.lang.String r5 = "You are back online! Let's pick up where we left off"
            java.lang.String r1 = f4(r1, r5)
            java.lang.CharSequence r1 = C.C0104n.b(r1)
            r4.f1618e = r1
        L_0x0062:
            r1 = 16
            r5 = 1
            r4.c(r1, r5)
            android.app.Notification r1 = r4.f1612G
            r1.deleteIntent = r0
            r4.f1620g = r2
            android.content.pm.ApplicationInfo r0 = r8.getApplicationInfo()
            int r0 = r0.icon
            android.app.Notification r1 = r4.f1612G
            r1.icon = r0
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.j8
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r4.f1623k = r0
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.l8
            com.google.android.gms.internal.ads.F7 r1 = r1.f3038c
            java.lang.Object r0 = r1.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto L_0x00b5
            java.lang.String r9 = r9.f3369t
            boolean r0 = r9.isEmpty()
            if (r0 != 0) goto L_0x00b5
            java.net.URL r0 = new java.net.URL     // Catch:{ IOException -> 0x00b5 }
            r0.<init>(r9)     // Catch:{ IOException -> 0x00b5 }
            java.net.URLConnection r9 = r0.openConnection()     // Catch:{ IOException -> 0x00b5 }
            java.io.InputStream r9 = r9.getInputStream()     // Catch:{ IOException -> 0x00b5 }
            android.graphics.Bitmap r9 = android.graphics.BitmapFactory.decodeStream(r9)     // Catch:{ IOException -> 0x00b5 }
            goto L_0x00b6
        L_0x00b5:
            r9 = r1
        L_0x00b6:
            if (r9 == 0) goto L_0x00cc
            r4.d(r9)     // Catch:{ NotFoundException -> 0x00cc }
            C.k r0 = new C.k     // Catch:{ NotFoundException -> 0x00cc }
            r0.<init>()     // Catch:{ NotFoundException -> 0x00cc }
            androidx.core.graphics.drawable.IconCompat r9 = androidx.core.graphics.drawable.IconCompat.d(r9)     // Catch:{ NotFoundException -> 0x00cc }
            r0.f1601e = r9     // Catch:{ NotFoundException -> 0x00cc }
            r0.l(r1)     // Catch:{ NotFoundException -> 0x00cc }
            r4.f(r0)     // Catch:{ NotFoundException -> 0x00cc }
        L_0x00cc:
            java.lang.String r9 = "notification"
            java.lang.Object r8 = r8.getSystemService(r9)
            android.app.NotificationManager r8 = (android.app.NotificationManager) r8
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            android.app.Notification r0 = r4.a()     // Catch:{ IllegalArgumentException -> 0x00e6 }
            r1 = 54321(0xd431, float:7.612E-41)
            r8.notify(r3, r1, r0)     // Catch:{ IllegalArgumentException -> 0x00e6 }
            java.lang.String r8 = "offline_notification_impression"
            goto L_0x00f2
        L_0x00e6:
            r8 = move-exception
            java.lang.String r0 = "notification_not_shown_reason"
            java.lang.String r8 = r8.getMessage()
            r9.put(r0, r8)
            java.lang.String r8 = "offline_notification_failed"
        L_0x00f2:
            r7.g4(r3, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Em.m3(p2.a, N1.a):void");
    }
}
