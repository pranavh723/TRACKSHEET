package io.flutter.plugins.firebase.analytics;

import android.support.v4.media.session.b;
import java.util.List;
import java.util.Map;
import n5.e;
import n5.h;

public final class AnalyticsEvent {
    public static final Companion Companion = new Companion((e) null);
    private final String name;
    private final Map<String, Object> parameters;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final AnalyticsEvent fromList(List<? extends Object> list) {
            h.e("pigeonVar_list", list);
            Object obj = list.get(0);
            h.c("null cannot be cast to non-null type kotlin.String", obj);
            return new AnalyticsEvent((String) obj, (Map) list.get(1));
        }

        private Companion() {
        }
    }

    public AnalyticsEvent(String str, Map<String, ? extends Object> map) {
        h.e(Constants.NAME, str);
        this.name = str;
        this.parameters = map;
    }

    public static /* synthetic */ AnalyticsEvent copy$default(AnalyticsEvent analyticsEvent, String str, Map<String, Object> map, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = analyticsEvent.name;
        }
        if ((i6 & 2) != 0) {
            map = analyticsEvent.parameters;
        }
        return analyticsEvent.copy(str, map);
    }

    public final String component1() {
        return this.name;
    }

    public final Map<String, Object> component2() {
        return this.parameters;
    }

    public final AnalyticsEvent copy(String str, Map<String, ? extends Object> map) {
        h.e(Constants.NAME, str);
        return new AnalyticsEvent(str, map);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AnalyticsEvent)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE.deepEquals(toList(), ((AnalyticsEvent) obj).toList());
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, Object> getParameters() {
        return this.parameters;
    }

    public int hashCode() {
        return toList().hashCode();
    }

    public final List<Object> toList() {
        return b.z(this.name, this.parameters);
    }

    public String toString() {
        String str = this.name;
        Map<String, Object> map = this.parameters;
        return "AnalyticsEvent(name=" + str + ", parameters=" + map + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AnalyticsEvent(String str, Map map, int i6, e eVar) {
        this(str, (i6 & 2) != 0 ? null : map);
    }
}
