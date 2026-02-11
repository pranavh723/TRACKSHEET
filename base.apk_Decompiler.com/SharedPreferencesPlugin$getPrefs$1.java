package io.flutter.plugins.sharedpreferences;

import c5.C0686c;
import e5.C2250c;
import e5.C2252e;
import java.util.List;

@C2252e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", f = "SharedPreferencesPlugin.kt", l = {256, 258}, m = "getPrefs")
public final class SharedPreferencesPlugin$getPrefs$1 extends C2250c {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SharedPreferencesPlugin this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SharedPreferencesPlugin$getPrefs$1(SharedPreferencesPlugin sharedPreferencesPlugin, C0686c cVar) {
        super(cVar);
        this.this$0 = sharedPreferencesPlugin;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getPrefs((List<String>) null, this);
    }
}
