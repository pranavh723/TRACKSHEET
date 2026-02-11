package z4;

import io.flutter.plugin.common.MethodCall;
import java.io.PrintWriter;
import java.io.StringWriter;

/* renamed from: z4.i  reason: case insensitive filesystem */
public final class C2964i implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final MethodCall f23185r;

    /* renamed from: s  reason: collision with root package name */
    public final C2962g f23186s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C2965j f23187t;

    public C2964i(C2965j jVar, MethodCall methodCall, C2962g gVar) {
        this.f23187t = jVar;
        this.f23185r = methodCall;
        this.f23186s = gVar;
    }

    public static void a(C2964i iVar, Exception exc) {
        String str;
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        if (exc.getMessage() != null) {
            str = exc.getMessage();
        } else {
            str = "Unknown error";
        }
        iVar.f23186s.error("Exception encountered", str, stringWriter.toString());
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ee A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r14 = this;
            io.flutter.plugin.common.MethodCall r0 = r14.f23185r
            java.lang.Object r0 = r0.arguments
            java.util.Map r0 = (java.util.Map) r0
            java.lang.String r1 = "options"
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r0 = (java.util.Map) r0
            z4.f r1 = new z4.f
            r1.<init>(r0)
            z4.j r0 = r14.f23187t
            z4.e r3 = r0.f23189s
            z4.h r7 = new z4.h
            r7.<init>(r14, r1)
            r3.f23167a = r1
            android.content.SharedPreferences r0 = r3.f23169c
            r2 = 0
            if (r0 == 0) goto L_0x0027
            r7.c(r2)
            return
        L_0x0027:
            android.content.Context r0 = r3.f23168b
            java.lang.String r4 = r1.f23172a
            r5 = 0
            android.content.SharedPreferences r4 = r0.getSharedPreferences(r4, r5)
            java.lang.String r6 = "FlutterSecureStorageConfiguration"
            android.content.SharedPreferences r6 = r0.getSharedPreferences(r6, r5)
            java.lang.String r8 = "ENCRYPTED_PREFERENCES_MIGRATED"
            boolean r8 = r6.getBoolean(r8, r5)
            java.lang.String r9 = "FlutterSecureStorage"
            boolean r10 = r1.f23176e
            if (r8 != 0) goto L_0x00e9
            B4.b r0 = r3.h(r0)     // Catch:{ Exception -> 0x0097 }
            java.util.Map r11 = r0.getAll()     // Catch:{ Exception -> 0x0097 }
            java.util.HashMap r11 = (java.util.HashMap) r11     // Catch:{ Exception -> 0x0097 }
            java.util.Set r11 = r11.keySet()     // Catch:{ Exception -> 0x0097 }
            java.util.Iterator r11 = r11.iterator()     // Catch:{ Exception -> 0x0097 }
        L_0x0054:
            boolean r12 = r11.hasNext()     // Catch:{ Exception -> 0x0097 }
            if (r12 == 0) goto L_0x006b
            java.lang.Object r12 = r11.next()     // Catch:{ Exception -> 0x0097 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x0097 }
            z4.f r13 = r3.f23167a     // Catch:{ Exception -> 0x0097 }
            java.lang.String r13 = r13.f23173b     // Catch:{ Exception -> 0x0097 }
            boolean r12 = r12.contains(r13)     // Catch:{ Exception -> 0x0097 }
            if (r12 == 0) goto L_0x0054
            r5 = 1
        L_0x006b:
            boolean r1 = r1.f23175d
            if (r5 == 0) goto L_0x00cd
            java.lang.String r5 = "Found data in EncryptedSharedPreferences (deprecated)"
            android.util.Log.w(r9, r5)     // Catch:{ Exception -> 0x0097 }
            java.lang.String r5 = "EncryptedSharedPreferences is DEPRECATED and will be removed in a later version"
            android.util.Log.w(r9, r5)     // Catch:{ Exception -> 0x0097 }
            java.lang.String r5 = "The Jetpack Security library has been deprecated by Google."
            android.util.Log.w(r9, r5)     // Catch:{ Exception -> 0x0097 }
            if (r1 != 0) goto L_0x00af
            java.lang.String r1 = "Data found in EncryptedSharedPreferences, but migrateOnAlgorithmChange is set to false."
            android.util.Log.w(r9, r1)     // Catch:{ Exception -> 0x0097 }
            java.lang.String r1 = "Set migrateOnAlgorithmChange=true to migrate to custom cipher storage."
            android.util.Log.w(r9, r1)     // Catch:{ Exception -> 0x0097 }
            if (r10 == 0) goto L_0x009a
            java.lang.String r1 = "Using EncryptedSharedPreferences (migration disabled)."
            android.util.Log.i(r9, r1)     // Catch:{ Exception -> 0x0097 }
            r3.f23169c = r0     // Catch:{ Exception -> 0x0097 }
            r7.c(r2)     // Catch:{ Exception -> 0x0097 }
            return
        L_0x0097:
            r0 = move-exception
            r5 = r4
            goto L_0x00e3
        L_0x009a:
            java.lang.String r0 = "Data exists in EncryptedSharedPreferences but encryptedSharedPreferences=false and migrateOnAlgorithmChange=false."
            android.util.Log.e(r9, r0)     // Catch:{ Exception -> 0x0097 }
            java.lang.String r0 = "Either set encryptedSharedPreferences=true to use the old data, or set migrateOnAlgorithmChange=true to migrate it."
            android.util.Log.e(r9, r0)     // Catch:{ Exception -> 0x0097 }
            java.lang.Exception r0 = new java.lang.Exception     // Catch:{ Exception -> 0x0097 }
            java.lang.String r1 = "EncryptedSharedPreferences data found but migration is disabled. Set migrateOnAlgorithmChange=true to migrate."
            r0.<init>(r1)     // Catch:{ Exception -> 0x0097 }
            r7.e(r0)     // Catch:{ Exception -> 0x0097 }
            return
        L_0x00af:
            java.lang.String r1 = "Migrating data from EncryptedSharedPreferences to custom cipher storage..."
            android.util.Log.i(r9, r1)     // Catch:{ Exception -> 0x0097 }
            if (r10 == 0) goto L_0x00bb
            java.lang.String r1 = "Your data will be automatically migrated. You can safely remove encryptedSharedPreferences from your config after migration."
            android.util.Log.w(r9, r1)     // Catch:{ Exception -> 0x0097 }
        L_0x00bb:
            java.lang.String r1 = "Migrating data from EncryptedSharedPreferences to selected custom cipher storage..."
            android.util.Log.i(r9, r1)     // Catch:{ Exception -> 0x0097 }
            z4.c r2 = new z4.c     // Catch:{ Exception -> 0x0097 }
            r5 = r4
            r4 = r0
            r2.<init>((z4.C2960e) r3, (B4.b) r4, (android.content.SharedPreferences) r5, (android.content.SharedPreferences) r6, (z4.C2963h) r7)     // Catch:{ Exception -> 0x00cb }
            r3.i(r6, r2)     // Catch:{ Exception -> 0x00cb }
            return
        L_0x00cb:
            r0 = move-exception
            goto L_0x00e3
        L_0x00cd:
            r5 = r4
            r4 = r0
            java.lang.String r0 = "No data found in EncryptedSharedPreferences."
            android.util.Log.d(r9, r0)     // Catch:{ Exception -> 0x00cb }
            if (r10 == 0) goto L_0x00ea
            if (r1 != 0) goto L_0x00ea
            java.lang.String r0 = "Using EncryptedSharedPreferences (deprecated). Consider migrating to custom ciphers."
            android.util.Log.w(r9, r0)     // Catch:{ Exception -> 0x00cb }
            r3.f23169c = r4     // Catch:{ Exception -> 0x00cb }
            r7.c(r2)     // Catch:{ Exception -> 0x00cb }
            return
        L_0x00e3:
            java.lang.String r1 = "EncryptedSharedPreferences initialization failed. Falling back to custom ciphers."
            android.util.Log.e(r9, r1, r0)
            goto L_0x00ea
        L_0x00e9:
            r5 = r4
        L_0x00ea:
            android.content.SharedPreferences r0 = r3.f23169c
            if (r0 != 0) goto L_0x00fc
            if (r10 == 0) goto L_0x00f7
            if (r8 == 0) goto L_0x00f7
            java.lang.String r0 = "Data already migrated, encryptedSharedPreferences ignored and can be safely removed."
            android.util.Log.i(r9, r0)
        L_0x00f7:
            r3.f23169c = r5
            r3.i(r6, r7)
        L_0x00fc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.C2964i.run():void");
    }
}
