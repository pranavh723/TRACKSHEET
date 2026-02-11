package io.flutter.plugins.firebase.firebaseremoteconfig;

import A.d;
import android.support.v4.media.session.b;
import java.util.List;
import n.C2477s;
import n5.e;
import n5.h;

public final class RemoteConfigPigeonSettings {
    public static final Companion Companion = new Companion((e) null);
    private final long fetchTimeoutSeconds;
    private final long minimumFetchIntervalSeconds;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final RemoteConfigPigeonSettings fromList(List<? extends Object> list) {
            h.e("pigeonVar_list", list);
            Object obj = list.get(0);
            h.c("null cannot be cast to non-null type kotlin.Long", obj);
            long longValue = ((Long) obj).longValue();
            Object obj2 = list.get(1);
            h.c("null cannot be cast to non-null type kotlin.Long", obj2);
            return new RemoteConfigPigeonSettings(longValue, ((Long) obj2).longValue());
        }

        private Companion() {
        }
    }

    public RemoteConfigPigeonSettings(long j, long j5) {
        this.fetchTimeoutSeconds = j;
        this.minimumFetchIntervalSeconds = j5;
    }

    public static /* synthetic */ RemoteConfigPigeonSettings copy$default(RemoteConfigPigeonSettings remoteConfigPigeonSettings, long j, long j5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            j = remoteConfigPigeonSettings.fetchTimeoutSeconds;
        }
        if ((i6 & 2) != 0) {
            j5 = remoteConfigPigeonSettings.minimumFetchIntervalSeconds;
        }
        return remoteConfigPigeonSettings.copy(j, j5);
    }

    public final long component1() {
        return this.fetchTimeoutSeconds;
    }

    public final long component2() {
        return this.minimumFetchIntervalSeconds;
    }

    public final RemoteConfigPigeonSettings copy(long j, long j5) {
        return new RemoteConfigPigeonSettings(j, j5);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RemoteConfigPigeonSettings)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return GeneratedAndroidFirebaseRemoteConfigPigeonUtils.INSTANCE.deepEquals(toList(), ((RemoteConfigPigeonSettings) obj).toList());
    }

    public final long getFetchTimeoutSeconds() {
        return this.fetchTimeoutSeconds;
    }

    public final long getMinimumFetchIntervalSeconds() {
        return this.minimumFetchIntervalSeconds;
    }

    public int hashCode() {
        return toList().hashCode();
    }

    public final List<Object> toList() {
        return b.z(Long.valueOf(this.fetchTimeoutSeconds), Long.valueOf(this.minimumFetchIntervalSeconds));
    }

    public String toString() {
        long j = this.fetchTimeoutSeconds;
        return d.m(C2477s.j(j, "RemoteConfigPigeonSettings(fetchTimeoutSeconds=", ", minimumFetchIntervalSeconds="), this.minimumFetchIntervalSeconds, ")");
    }
}
