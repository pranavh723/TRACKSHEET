package io.flutter.plugins.googlemobileads;

import K1.a;
import K1.b;
import java.util.HashMap;
import java.util.Map;

class FlutterInitializationStatus {
    final Map<String, FlutterAdapterStatus> adapterStatuses;

    public FlutterInitializationStatus(Map<String, FlutterAdapterStatus> map) {
        this.adapterStatuses = map;
    }

    public FlutterInitializationStatus(b bVar) {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : bVar.b().entrySet()) {
            hashMap.put((String) entry.getKey(), new FlutterAdapterStatus((a) entry.getValue()));
        }
        this.adapterStatuses = hashMap;
    }
}
