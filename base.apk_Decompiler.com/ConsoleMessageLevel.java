package io.flutter.plugins.webviewflutter;

import f5.C2280a;
import n5.e;
import o2.C2502a;

public enum ConsoleMessageLevel {
    DEBUG(0),
    ERROR(1),
    LOG(2),
    TIP(3),
    WARNING(4),
    UNKNOWN(5);
    
    public static final Companion Companion = null;
    private final int raw;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final ConsoleMessageLevel ofRaw(int i6) {
            for (ConsoleMessageLevel consoleMessageLevel : ConsoleMessageLevel.values()) {
                if (consoleMessageLevel.getRaw() == i6) {
                    return consoleMessageLevel;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    static {
        ConsoleMessageLevel[] $values;
        $ENTRIES = C2502a.d($values);
        Companion = new Companion((e) null);
    }

    private ConsoleMessageLevel(int i6) {
        this.raw = i6;
    }

    public static C2280a getEntries() {
        return $ENTRIES;
    }

    public final int getRaw() {
        return this.raw;
    }
}
