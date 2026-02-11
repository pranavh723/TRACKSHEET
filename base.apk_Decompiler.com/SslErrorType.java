package io.flutter.plugins.webviewflutter;

import f5.C2280a;
import n5.e;
import o2.C2502a;

public enum SslErrorType {
    DATE_INVALID(0),
    EXPIRED(1),
    ID_MISMATCH(2),
    INVALID(3),
    NOT_YET_VALID(4),
    UNTRUSTED(5),
    UNKNOWN(6);
    
    public static final Companion Companion = null;
    private final int raw;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final SslErrorType ofRaw(int i6) {
            for (SslErrorType sslErrorType : SslErrorType.values()) {
                if (sslErrorType.getRaw() == i6) {
                    return sslErrorType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    static {
        SslErrorType[] $values;
        $ENTRIES = C2502a.d($values);
        Companion = new Companion((e) null);
    }

    private SslErrorType(int i6) {
        this.raw = i6;
    }

    public static C2280a getEntries() {
        return $ENTRIES;
    }

    public final int getRaw() {
        return this.raw;
    }
}
