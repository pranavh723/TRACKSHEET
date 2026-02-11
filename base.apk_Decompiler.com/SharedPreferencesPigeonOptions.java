package io.flutter.plugins.sharedpreferences;

import android.support.v4.media.session.b;
import java.util.List;
import n5.e;
import n5.h;

public final class SharedPreferencesPigeonOptions {
    public static final Companion Companion = new Companion((e) null);
    private final String fileName;
    private final boolean useDataStore;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final SharedPreferencesPigeonOptions fromList(List<? extends Object> list) {
            h.e("pigeonVar_list", list);
            Object obj = list.get(1);
            h.c("null cannot be cast to non-null type kotlin.Boolean", obj);
            return new SharedPreferencesPigeonOptions((String) list.get(0), ((Boolean) obj).booleanValue());
        }

        private Companion() {
        }
    }

    public SharedPreferencesPigeonOptions(String str, boolean z3) {
        this.fileName = str;
        this.useDataStore = z3;
    }

    public static /* synthetic */ SharedPreferencesPigeonOptions copy$default(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, boolean z3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = sharedPreferencesPigeonOptions.fileName;
        }
        if ((i6 & 2) != 0) {
            z3 = sharedPreferencesPigeonOptions.useDataStore;
        }
        return sharedPreferencesPigeonOptions.copy(str, z3);
    }

    public final String component1() {
        return this.fileName;
    }

    public final boolean component2() {
        return this.useDataStore;
    }

    public final SharedPreferencesPigeonOptions copy(String str, boolean z3) {
        return new SharedPreferencesPigeonOptions(str, z3);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SharedPreferencesPigeonOptions)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesAsyncPigeonUtils.INSTANCE.deepEquals(toList(), ((SharedPreferencesPigeonOptions) obj).toList());
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final boolean getUseDataStore() {
        return this.useDataStore;
    }

    public int hashCode() {
        return toList().hashCode();
    }

    public final List<Object> toList() {
        return b.z(this.fileName, Boolean.valueOf(this.useDataStore));
    }

    public String toString() {
        String str = this.fileName;
        boolean z3 = this.useDataStore;
        return "SharedPreferencesPigeonOptions(fileName=" + str + ", useDataStore=" + z3 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SharedPreferencesPigeonOptions(String str, boolean z3, int i6, e eVar) {
        this((i6 & 1) != 0 ? null : str, z3);
    }
}
