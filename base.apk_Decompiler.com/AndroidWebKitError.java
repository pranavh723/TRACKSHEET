package io.flutter.plugins.webviewflutter;

import n5.e;
import n5.h;

public final class AndroidWebKitError extends Throwable {
    private final String code;
    private final Object details;
    private final String message;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AndroidWebKitError(String str, String str2, Object obj, int i6, e eVar) {
        this(str, (i6 & 2) != 0 ? null : str2, (i6 & 4) != 0 ? null : obj);
    }

    public final String getCode() {
        return this.code;
    }

    public final Object getDetails() {
        return this.details;
    }

    public String getMessage() {
        return this.message;
    }

    public AndroidWebKitError(String str, String str2, Object obj) {
        h.e("code", str);
        this.code = str;
        this.message = str2;
        this.details = obj;
    }
}
