package C;

import N.C0207e;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.C0608p;
import androidx.lifecycle.C0612u;
import androidx.lifecycle.C0614w;
import androidx.lifecycle.L;
import androidx.lifecycle.N;
import com.google.android.gms.internal.measurement.C2051g2;
import n5.h;
import s.j;

/* renamed from: C.e  reason: case insensitive filesystem */
public abstract class C0095e extends Activity implements C0612u, C0207e {
    private final j extraDataMap = new j(0);
    private final C0614w lifecycleRegistry = new C0614w(this);

    /* JADX WARNING: type inference failed for: r3v9, types: [N.G, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean dispatchKeyEvent(android.view.KeyEvent r12) {
        /*
            r11 = this;
            java.lang.String r0 = "event"
            n5.h.e(r0, r12)
            android.view.Window r0 = r11.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "getDecorView(...)"
            n5.h.d(r1, r0)
            boolean r0 = com.google.android.gms.internal.measurement.C2051g2.i(r0, r12)
            r1 = 1
            if (r0 == 0) goto L_0x001a
            return r1
        L_0x001a:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r0 < r2) goto L_0x0025
            boolean r12 = r11.superDispatchKeyEvent(r12)
            return r12
        L_0x0025:
            r11.onUserInteraction()
            android.view.Window r0 = r11.getWindow()
            r3 = 8
            boolean r3 = r0.hasFeature(r3)
            r4 = 0
            if (r3 == 0) goto L_0x0075
            android.app.ActionBar r3 = r11.getActionBar()
            int r5 = r12.getKeyCode()
            r6 = 82
            if (r5 != r6) goto L_0x0075
            if (r3 == 0) goto L_0x0075
            boolean r5 = com.google.android.gms.internal.measurement.C2051g2.f18442d
            if (r5 != 0) goto L_0x005b
            java.lang.Class r5 = r3.getClass()     // Catch:{ NoSuchMethodException -> 0x0059 }
            java.lang.String r6 = "onMenuKeyEvent"
            java.lang.Class<android.view.KeyEvent> r7 = android.view.KeyEvent.class
            java.lang.Class[] r7 = new java.lang.Class[]{r7}     // Catch:{ NoSuchMethodException -> 0x0059 }
            java.lang.reflect.Method r5 = r5.getMethod(r6, r7)     // Catch:{ NoSuchMethodException -> 0x0059 }
            com.google.android.gms.internal.measurement.C2051g2.f18443e = r5     // Catch:{ NoSuchMethodException -> 0x0059 }
        L_0x0059:
            com.google.android.gms.internal.measurement.C2051g2.f18442d = r1
        L_0x005b:
            java.lang.reflect.Method r5 = com.google.android.gms.internal.measurement.C2051g2.f18443e
            if (r5 == 0) goto L_0x0069
            java.lang.Object[] r6 = new java.lang.Object[]{r12}     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0069 }
            java.lang.Object r3 = r5.invoke(r3, r6)     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0069 }
            if (r3 != 0) goto L_0x006b
        L_0x0069:
            r3 = r4
            goto L_0x0071
        L_0x006b:
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0069 }
            boolean r3 = r3.booleanValue()     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0069 }
        L_0x0071:
            if (r3 == 0) goto L_0x0075
            goto L_0x0145
        L_0x0075:
            boolean r3 = r0.superDispatchKeyEvent(r12)
            if (r3 == 0) goto L_0x007d
            goto L_0x0145
        L_0x007d:
            android.view.View r0 = r0.getDecorView()
            java.lang.reflect.Field r3 = N.H.f3262a
            int r3 = android.os.Build.VERSION.SDK_INT
            r5 = 0
            if (r3 < r2) goto L_0x008a
            goto L_0x0138
        L_0x008a:
            java.util.ArrayList r2 = N.G.f3258d
            r2 = 2131231667(0x7f0803b3, float:1.8079421E38)
            java.lang.Object r3 = r0.getTag(r2)
            N.G r3 = (N.G) r3
            if (r3 != 0) goto L_0x00a5
            N.G r3 = new N.G
            r3.<init>()
            r3.f3259a = r5
            r3.f3260b = r5
            r3.f3261c = r5
            r0.setTag(r2, r3)
        L_0x00a5:
            int r2 = r12.getAction()
            if (r2 != 0) goto L_0x010a
            java.util.WeakHashMap r2 = r3.f3259a
            if (r2 == 0) goto L_0x00b2
            r2.clear()
        L_0x00b2:
            java.util.ArrayList r2 = N.G.f3258d
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto L_0x00bb
            goto L_0x010a
        L_0x00bb:
            monitor-enter(r2)
            java.util.WeakHashMap r6 = r3.f3259a     // Catch:{ all -> 0x00c8 }
            if (r6 != 0) goto L_0x00ca
            java.util.WeakHashMap r6 = new java.util.WeakHashMap     // Catch:{ all -> 0x00c8 }
            r6.<init>()     // Catch:{ all -> 0x00c8 }
            r3.f3259a = r6     // Catch:{ all -> 0x00c8 }
            goto L_0x00ca
        L_0x00c8:
            r12 = move-exception
            goto L_0x0108
        L_0x00ca:
            int r6 = r2.size()     // Catch:{ all -> 0x00c8 }
            int r6 = r6 - r1
        L_0x00cf:
            if (r6 < 0) goto L_0x0106
            java.util.ArrayList r7 = N.G.f3258d     // Catch:{ all -> 0x00c8 }
            java.lang.Object r8 = r7.get(r6)     // Catch:{ all -> 0x00c8 }
            java.lang.ref.WeakReference r8 = (java.lang.ref.WeakReference) r8     // Catch:{ all -> 0x00c8 }
            java.lang.Object r8 = r8.get()     // Catch:{ all -> 0x00c8 }
            android.view.View r8 = (android.view.View) r8     // Catch:{ all -> 0x00c8 }
            if (r8 != 0) goto L_0x00e5
            r7.remove(r6)     // Catch:{ all -> 0x00c8 }
            goto L_0x0103
        L_0x00e5:
            java.util.WeakHashMap r7 = r3.f3259a     // Catch:{ all -> 0x00c8 }
            java.lang.Boolean r9 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x00c8 }
            r7.put(r8, r9)     // Catch:{ all -> 0x00c8 }
            android.view.ViewParent r7 = r8.getParent()     // Catch:{ all -> 0x00c8 }
        L_0x00f0:
            boolean r8 = r7 instanceof android.view.View     // Catch:{ all -> 0x00c8 }
            if (r8 == 0) goto L_0x0103
            java.util.WeakHashMap r8 = r3.f3259a     // Catch:{ all -> 0x00c8 }
            r9 = r7
            android.view.View r9 = (android.view.View) r9     // Catch:{ all -> 0x00c8 }
            java.lang.Boolean r10 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x00c8 }
            r8.put(r9, r10)     // Catch:{ all -> 0x00c8 }
            android.view.ViewParent r7 = r7.getParent()     // Catch:{ all -> 0x00c8 }
            goto L_0x00f0
        L_0x0103:
            int r6 = r6 + -1
            goto L_0x00cf
        L_0x0106:
            monitor-exit(r2)     // Catch:{ all -> 0x00c8 }
            goto L_0x010a
        L_0x0108:
            monitor-exit(r2)     // Catch:{ all -> 0x00c8 }
            throw r12
        L_0x010a:
            android.view.View r2 = r3.a(r0)
            int r6 = r12.getAction()
            if (r6 != 0) goto L_0x0135
            int r6 = r12.getKeyCode()
            if (r2 == 0) goto L_0x0135
            boolean r7 = android.view.KeyEvent.isModifierKey(r6)
            if (r7 != 0) goto L_0x0135
            android.util.SparseArray r7 = r3.f3260b
            if (r7 != 0) goto L_0x012b
            android.util.SparseArray r7 = new android.util.SparseArray
            r7.<init>()
            r3.f3260b = r7
        L_0x012b:
            android.util.SparseArray r3 = r3.f3260b
            java.lang.ref.WeakReference r7 = new java.lang.ref.WeakReference
            r7.<init>(r2)
            r3.put(r6, r7)
        L_0x0135:
            if (r2 == 0) goto L_0x0138
            r4 = r1
        L_0x0138:
            if (r4 == 0) goto L_0x013b
            goto L_0x0145
        L_0x013b:
            if (r0 == 0) goto L_0x0141
            android.view.KeyEvent$DispatcherState r5 = r0.getKeyDispatcherState()
        L_0x0141:
            boolean r1 = r12.dispatch(r11, r5, r11)
        L_0x0145:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: C.C0095e.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        h.e("event", keyEvent);
        View decorView = getWindow().getDecorView();
        h.d("getDecorView(...)", decorView);
        if (C2051g2.i(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    public <T extends C0094d> T getExtraData(Class<T> cls) {
        h.e("extraDataClass", cls);
        if (this.extraDataMap.get(cls) == null) {
            return null;
        }
        throw new ClassCastException();
    }

    public C0608p getLifecycle() {
        return this.lifecycleRegistry;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i6 = N.f8199s;
        L.b(this);
    }

    public void onSaveInstanceState(Bundle bundle) {
        h.e("outState", bundle);
        this.lifecycleRegistry.g();
        super.onSaveInstanceState(bundle);
    }

    public void putExtraData(C0094d dVar) {
        h.e("extraData", dVar);
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0021, code lost:
        r1 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0030, code lost:
        if (android.os.Build.VERSION.SDK_INT < 29) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0039, code lost:
        if (r4.equals("--list-dumpables") == false) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0042, code lost:
        if (r4.equals("--dump-dumpable") == false) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0049, code lost:
        if (android.os.Build.VERSION.SDK_INT < 33) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0059, code lost:
        if (android.os.Build.VERSION.SDK_INT < 31) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001f, code lost:
        if (android.os.Build.VERSION.SDK_INT < 26) goto L_0x005c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean shouldDumpInternalState(java.lang.String[] r4) {
        /*
            r3 = this;
            r0 = 1
            r1 = 0
            if (r4 == 0) goto L_0x005c
            int r2 = r4.length
            if (r2 != 0) goto L_0x0008
            goto L_0x005c
        L_0x0008:
            r4 = r4[r1]
            int r2 = r4.hashCode()
            switch(r2) {
                case -645125871: goto L_0x004c;
                case 100470631: goto L_0x003c;
                case 472614934: goto L_0x0033;
                case 1159329357: goto L_0x0023;
                case 1455016274: goto L_0x0012;
                default: goto L_0x0011;
            }
        L_0x0011:
            goto L_0x005c
        L_0x0012:
            java.lang.String r2 = "--autofill"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x001b
            goto L_0x005c
        L_0x001b:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r4 < r2) goto L_0x005c
        L_0x0021:
            r1 = r0
            goto L_0x005c
        L_0x0023:
            java.lang.String r2 = "--contentcapture"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x002c
            goto L_0x005c
        L_0x002c:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r4 < r2) goto L_0x005c
            goto L_0x0021
        L_0x0033:
            java.lang.String r2 = "--list-dumpables"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x0045
            goto L_0x005c
        L_0x003c:
            java.lang.String r2 = "--dump-dumpable"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x0045
            goto L_0x005c
        L_0x0045:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r4 < r2) goto L_0x005c
            goto L_0x0021
        L_0x004c:
            java.lang.String r2 = "--translation"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x0055
            goto L_0x005c
        L_0x0055:
            int r4 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r4 < r2) goto L_0x005c
            goto L_0x0021
        L_0x005c:
            r4 = r1 ^ 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: C.C0095e.shouldDumpInternalState(java.lang.String[]):boolean");
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        h.e("event", keyEvent);
        return super.dispatchKeyEvent(keyEvent);
    }
}
