package o3;

import M3.c;
import a4.C0501b;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class r implements C2506c {

    /* renamed from: a  reason: collision with root package name */
    public final Set f20906a;

    /* renamed from: b  reason: collision with root package name */
    public final Set f20907b;

    /* renamed from: c  reason: collision with root package name */
    public final Set f20908c;

    /* renamed from: d  reason: collision with root package name */
    public final Set f20909d;

    /* renamed from: e  reason: collision with root package name */
    public final Set f20910e;

    /* renamed from: f  reason: collision with root package name */
    public final Set f20911f;

    /* renamed from: g  reason: collision with root package name */
    public final C2506c f20912g;

    public r(C2505b bVar, C2506c cVar) {
        boolean z3;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (h hVar : bVar.f20869c) {
            int i6 = hVar.f20889c;
            if (i6 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            int i7 = hVar.f20888b;
            p pVar = hVar.f20887a;
            if (z3) {
                if (i7 == 2) {
                    hashSet4.add(pVar);
                } else {
                    hashSet.add(pVar);
                }
            } else if (i6 == 2) {
                hashSet3.add(pVar);
            } else if (i7 == 2) {
                hashSet5.add(pVar);
            } else {
                hashSet2.add(pVar);
            }
        }
        Set set = bVar.f20873g;
        if (!set.isEmpty()) {
            hashSet.add(p.a(c.class));
        }
        this.f20906a = Collections.unmodifiableSet(hashSet);
        this.f20907b = Collections.unmodifiableSet(hashSet2);
        this.f20908c = Collections.unmodifiableSet(hashSet3);
        this.f20909d = Collections.unmodifiableSet(hashSet4);
        this.f20910e = Collections.unmodifiableSet(hashSet5);
        this.f20911f = set;
        this.f20912g = cVar;
    }

    public final n a(p pVar) {
        if (this.f20908c.contains(pVar)) {
            return this.f20912g.a(pVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Deferred<" + pVar + ">.");
    }

    public final Set b(p pVar) {
        if (this.f20909d.contains(pVar)) {
            return this.f20912g.b(pVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Set<" + pVar + ">.");
    }

    public final C0501b c(Class cls) {
        return g(p.a(cls));
    }

    public final C0501b d(p pVar) {
        if (this.f20910e.contains(pVar)) {
            return this.f20912g.d(pVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Provider<Set<" + pVar + ">>.");
    }

    public final n e(Class cls) {
        return a(p.a(cls));
    }

    public final Object f(p pVar) {
        if (this.f20906a.contains(pVar)) {
            return this.f20912g.f(pVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency " + pVar + ".");
    }

    public final C0501b g(p pVar) {
        if (this.f20907b.contains(pVar)) {
            return this.f20912g.g(pVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Provider<" + pVar + ">.");
    }

    public final Object get(Class cls) {
        if (this.f20906a.contains(p.a(cls))) {
            Object obj = this.f20912g.get(cls);
            if (!cls.equals(c.class)) {
                return obj;
            }
            return new q(this.f20911f, (c) obj);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency " + cls + ".");
    }
}
