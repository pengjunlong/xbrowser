package p000;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class a6 {

    /* renamed from: a */
    public static final Map<EnumC0007b, u5> f24a;

    /* renamed from: a6$a */
    public static /* synthetic */ class C0006a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f25a;

        static {
            int[] iArr = new int[EnumC0007b.values().length];
            f25a = iArr;
            try {
                iArr[EnumC0007b.PUBLIC_API.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25a[EnumC0007b.CORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25a[EnumC0007b.DATA_PROCESSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25a[EnumC0007b.PROVIDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25a[EnumC0007b.CONFIG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a6$b */
    public enum EnumC0007b {
        CORE,
        DATA_PROCESSOR,
        PROVIDER,
        PUBLIC_API,
        REPORTS,
        CONFIG,
        MISC
    }

    /* renamed from: a6$c */
    public static class RejectedExecutionHandlerC0008c implements RejectedExecutionHandler {
        public RejectedExecutionHandlerC0008c() {
        }

        public /* synthetic */ RejectedExecutionHandlerC0008c(byte b) {
            this();
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            v4.m3280c(6, "ActorFactory", runnable.toString() + "is rejected");
        }
    }

    /* renamed from: a6$d */
    public static class ThreadFactoryC0009d implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f34a = new AtomicInteger(0);

        /* renamed from: b */
        public final String f35b = "Flurry #";

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f35b + this.f34a.incrementAndGet());
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            thread.setPriority(10);
            return thread;
        }
    }

    static {
        Executor m49b;
        HashMap hashMap = new HashMap();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        for (EnumC0007b enumC0007b : EnumC0007b.values()) {
            String name = enumC0007b.name();
            int i = C0006a.f25a[enumC0007b.ordinal()];
            if (i != 1 && (i == 2 || (i != 3 && i == 4))) {
                m49b = m50c(availableProcessors);
                hashMap.put(enumC0007b, new u5(m49b, name));
            }
            m49b = m49b();
            hashMap.put(enumC0007b, new u5(m49b, name));
        }
        f24a = Collections.unmodifiableMap(hashMap);
    }

    /* renamed from: a */
    public static synchronized u5 m48a(EnumC0007b enumC0007b) {
        u5 u5Var;
        synchronized (a6.class) {
            u5Var = f24a.get(enumC0007b);
        }
        return u5Var;
    }

    /* renamed from: b */
    public static Executor m49b() {
        return new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0009d(), new RejectedExecutionHandlerC0008c((byte) 0));
    }

    /* renamed from: c */
    public static Executor m50c(int i) {
        return new ThreadPoolExecutor(0, i, 6L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0009d(), new RejectedExecutionHandlerC0008c((byte) 0));
    }
}
