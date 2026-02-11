package io.flutter.plugins.sharedpreferences;

import A5.C0006g;
import A5.C0007h;
import W.f;
import Y4.l;
import c5.C0686c;
import d5.a;

public final class SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1 implements C0006g {
    final /* synthetic */ f $preferencesKey$inlined;
    final /* synthetic */ C0006g $this_unsafeTransform$inlined;
    final /* synthetic */ SharedPreferencesPlugin this$0;

    public SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1(C0006g gVar, f fVar, SharedPreferencesPlugin sharedPreferencesPlugin) {
        this.$this_unsafeTransform$inlined = gVar;
        this.$preferencesKey$inlined = fVar;
        this.this$0 = sharedPreferencesPlugin;
    }

    public Object collect(final C0007h hVar, C0686c cVar) {
        C0006g gVar = this.$this_unsafeTransform$inlined;
        final f fVar = this.$preferencesKey$inlined;
        final SharedPreferencesPlugin sharedPreferencesPlugin = this.this$0;
        Object collect = gVar.collect(new C0007h() {
            /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r5, c5.C0686c r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                    if (r0 == 0) goto L_0x0013
                    r0 = r6
                    io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2$1 r0 = (io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L_0x0018
                L_0x0013:
                    io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2$1 r0 = new io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2$1
                    r0.<init>(r4, r6)
                L_0x0018:
                    java.lang.Object r6 = r0.result
                    d5.a r1 = d5.a.f19221r
                    int r2 = r0.label
                    r3 = 1
                    if (r2 == 0) goto L_0x002f
                    if (r2 != r3) goto L_0x0027
                    w4.C2801C.A(r6)
                    goto L_0x0051
                L_0x0027:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L_0x002f:
                    w4.C2801C.A(r6)
                    A5.h r6 = r5
                    W.b r5 = (W.b) r5
                    W.f r2 = r2
                    java.lang.Object r5 = r5.c(r2)
                    io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin r2 = r3
                    io.flutter.plugins.sharedpreferences.SharedPreferencesListEncoder r2 = r2.listEncoder
                    java.lang.Object r5 = io.flutter.plugins.sharedpreferences.SharedPreferencesPluginKt.transformPref(r5, r2)
                    java.lang.Double r5 = (java.lang.Double) r5
                    r0.label = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L_0x0051
                    return r1
                L_0x0051:
                    Y4.l r5 = Y4.l.f6971a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, c5.c):java.lang.Object");
            }
        }, cVar);
        if (collect == a.f19221r) {
            return collect;
        }
        return l.f6971a;
    }
}
