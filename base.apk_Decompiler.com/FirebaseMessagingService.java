package com.google.firebase.messaging;

import android.content.Intent;
import e2.C2242b;
import java.util.ArrayDeque;
import java.util.Queue;

public class FirebaseMessagingService extends C2178g {
    public static final String ACTION_DIRECT_BOOT_REMOTE_INTENT = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT";
    static final String ACTION_NEW_TOKEN = "com.google.firebase.messaging.NEW_TOKEN";
    static final String ACTION_REMOTE_INTENT = "com.google.android.c2dm.intent.RECEIVE";
    static final String EXTRA_TOKEN = "token";
    private static final int RECENTLY_RECEIVED_MESSAGE_IDS_MAX_SIZE = 10;
    private static final Queue<String> recentlyReceivedMessageIds = new ArrayDeque(10);
    private C2242b rpc;

    public static void resetForTesting() {
        recentlyReceivedMessageIds.clear();
    }

    public Intent getStartCommandIntent(Intent intent) {
        return (Intent) ((ArrayDeque) u.n().f18911v).poll();
    }

    /* JADX WARNING: Removed duplicated region for block: B:68:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0172  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01b8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void handleIntent(android.content.Intent r11) {
        /*
            r10 = this;
            r0 = 3
            r1 = 1
            r2 = 0
            java.lang.String r3 = r11.getAction()
            java.lang.String r4 = "com.google.android.c2dm.intent.RECEIVE"
            boolean r4 = r4.equals(r3)
            java.lang.String r5 = "FirebaseMessaging"
            if (r4 != 0) goto L_0x0042
            java.lang.String r4 = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L_0x001a
            goto L_0x0042
        L_0x001a:
            java.lang.String r0 = "com.google.firebase.messaging.NEW_TOKEN"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x002c
            java.lang.String r0 = "token"
            java.lang.String r11 = r11.getStringExtra(r0)
            r10.onNewToken(r11)
            return
        L_0x002c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown intent action: "
            r0.<init>(r1)
            java.lang.String r11 = r11.getAction()
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            android.util.Log.d(r5, r11)
            return
        L_0x0042:
            java.lang.String r3 = "google.message_id"
            java.lang.String r4 = r11.getStringExtra(r3)
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            java.lang.String r7 = "message_id"
            if (r6 == 0) goto L_0x0051
            goto L_0x0080
        L_0x0051:
            java.util.Queue<java.lang.String> r6 = recentlyReceivedMessageIds
            boolean r8 = r6.contains(r4)
            if (r8 == 0) goto L_0x0072
            boolean r6 = android.util.Log.isLoggable(r5, r0)
            if (r6 == 0) goto L_0x0156
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "Received duplicate message: "
            r6.<init>(r8)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            android.util.Log.d(r5, r4)
            goto L_0x0156
        L_0x0072:
            int r8 = r6.size()
            r9 = 10
            if (r8 < r9) goto L_0x007d
            r6.remove()
        L_0x007d:
            r6.add(r4)
        L_0x0080:
            java.lang.String r4 = "message_type"
            java.lang.String r4 = r11.getStringExtra(r4)
            if (r4 != 0) goto L_0x008a
            java.lang.String r4 = "gcm"
        L_0x008a:
            r6 = -1
            int r8 = r4.hashCode()
            switch(r8) {
                case -2062414158: goto L_0x00b4;
                case 102161: goto L_0x00a9;
                case 814694033: goto L_0x009e;
                case 814800675: goto L_0x0093;
                default: goto L_0x0092;
            }
        L_0x0092:
            goto L_0x00be
        L_0x0093:
            java.lang.String r8 = "send_event"
            boolean r8 = r4.equals(r8)
            if (r8 != 0) goto L_0x009c
            goto L_0x00be
        L_0x009c:
            r6 = r0
            goto L_0x00be
        L_0x009e:
            java.lang.String r8 = "send_error"
            boolean r8 = r4.equals(r8)
            if (r8 != 0) goto L_0x00a7
            goto L_0x00be
        L_0x00a7:
            r6 = 2
            goto L_0x00be
        L_0x00a9:
            java.lang.String r8 = "gcm"
            boolean r8 = r4.equals(r8)
            if (r8 != 0) goto L_0x00b2
            goto L_0x00be
        L_0x00b2:
            r6 = r1
            goto L_0x00be
        L_0x00b4:
            java.lang.String r8 = "deleted_messages"
            boolean r8 = r4.equals(r8)
            if (r8 != 0) goto L_0x00bd
            goto L_0x00be
        L_0x00bd:
            r6 = r2
        L_0x00be:
            switch(r6) {
                case 0: goto L_0x0153;
                case 1: goto L_0x00fa;
                case 2: goto L_0x00d5;
                case 3: goto L_0x00cc;
                default: goto L_0x00c1;
            }
        L_0x00c1:
            java.lang.String r6 = "Received message with unknown type: "
            java.lang.String r4 = r6.concat(r4)
            android.util.Log.w(r5, r4)
            goto L_0x0156
        L_0x00cc:
            java.lang.String r4 = r11.getStringExtra(r3)
            r10.onMessageSent(r4)
            goto L_0x0156
        L_0x00d5:
            java.lang.String r4 = r11.getStringExtra(r3)
            if (r4 != 0) goto L_0x00df
            java.lang.String r4 = r11.getStringExtra(r7)
        L_0x00df:
            P0.i r5 = new P0.i
            java.lang.String r6 = "error"
            java.lang.String r6 = r11.getStringExtra(r6)
            r5.<init>(r6)
            if (r6 != 0) goto L_0x00ed
            goto L_0x00f6
        L_0x00ed:
            java.util.Locale r8 = java.util.Locale.US
            java.lang.String r6 = r6.toLowerCase(r8)
            r6.getClass()
        L_0x00f6:
            r10.onSendError(r4, r5)
            goto L_0x0156
        L_0x00fa:
            w4.C2801C.x(r11)
            android.os.Bundle r4 = r11.getExtras()
            if (r4 != 0) goto L_0x0108
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
        L_0x0108:
            java.lang.String r5 = "androidx.content.wakelockid"
            r4.remove(r5)
            boolean r5 = Q3.A.T(r4)
            if (r5 == 0) goto L_0x014a
            Q3.A r5 = new Q3.A
            r5.<init>((android.os.Bundle) r4)
            Q1.b r6 = new Q1.b
            java.lang.String r8 = "Firebase-Messaging-Network-Io"
            r6.<init>(r8, r1)
            java.util.concurrent.ExecutorService r6 = java.util.concurrent.Executors.newSingleThreadExecutor(r6)
            Y0.V r8 = new Y0.V
            r8.<init>((com.google.firebase.messaging.FirebaseMessagingService) r10, (Q3.A) r5, (java.util.concurrent.ExecutorService) r6)
            boolean r5 = r8.t()     // Catch:{ all -> 0x0145 }
            if (r5 == 0) goto L_0x0132
            r6.shutdown()
            goto L_0x0156
        L_0x0132:
            r6.shutdown()
            boolean r5 = w4.C2801C.z(r11)
            if (r5 == 0) goto L_0x014a
            java.lang.String r5 = "_nf"
            android.os.Bundle r6 = r11.getExtras()
            w4.C2801C.y(r6, r5)
            goto L_0x014a
        L_0x0145:
            r11 = move-exception
            r6.shutdown()
            throw r11
        L_0x014a:
            com.google.firebase.messaging.t r5 = new com.google.firebase.messaging.t
            r5.<init>(r4)
            r10.onMessageReceived(r5)
            goto L_0x0156
        L_0x0153:
            r10.onDeletedMessages()
        L_0x0156:
            e2.b r4 = r10.rpc
            if (r4 != 0) goto L_0x0165
            e2.b r4 = new e2.b
            android.content.Context r5 = r10.getApplicationContext()
            r4.<init>(r5)
            r10.rpc = r4
        L_0x0165:
            e2.b r4 = r10.rpc
            A.h r5 = r4.f19339c
            int r5 = r5.a()
            r6 = 233700000(0xdedfaa0, float:1.46665885E-30)
            if (r5 < r6) goto L_0x01b8
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r6 = r11.getStringExtra(r3)
            if (r6 != 0) goto L_0x0181
            java.lang.String r6 = r11.getStringExtra(r7)
        L_0x0181:
            r5.putString(r3, r6)
            java.lang.String r3 = "google.product_id"
            boolean r6 = r11.hasExtra(r3)
            if (r6 == 0) goto L_0x0195
            int r11 = r11.getIntExtra(r3, r2)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            goto L_0x0196
        L_0x0195:
            r11 = 0
        L_0x0196:
            if (r11 == 0) goto L_0x019f
            int r11 = r11.intValue()
            r5.putInt(r3, r11)
        L_0x019f:
            android.content.Context r11 = r4.f19338b
            e2.m r11 = e2.m.g(r11)
            e2.l r3 = new e2.l
            monitor-enter(r11)
            int r4 = r11.f19369a     // Catch:{ all -> 0x01b5 }
            int r1 = r1 + r4
            r11.f19369a = r1     // Catch:{ all -> 0x01b5 }
            monitor-exit(r11)
            r3.<init>(r4, r0, r5, r2)
            r11.h(r3)
            return
        L_0x01b5:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x01b5 }
            throw r0
        L_0x01b8:
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r0 = "SERVICE_NOT_AVAILABLE"
            r11.<init>(r0)
            W5.b.o(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.FirebaseMessagingService.handleIntent(android.content.Intent):void");
    }

    public void onDeletedMessages() {
    }

    public void onMessageReceived(t tVar) {
    }

    @Deprecated
    public void onMessageSent(String str) {
    }

    public void onNewToken(String str) {
    }

    @Deprecated
    public void onSendError(String str, Exception exc) {
    }

    public void setRpcForTesting(C2242b bVar) {
        this.rpc = bVar;
    }
}
