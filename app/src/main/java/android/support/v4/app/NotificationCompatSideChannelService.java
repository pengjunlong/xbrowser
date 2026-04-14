package android.support.v4.app;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import p000.InterfaceC0607t;

/* loaded from: classes.dex */
public abstract class NotificationCompatSideChannelService extends Service {

    /* renamed from: android.support.v4.app.NotificationCompatSideChannelService$b */
    public class BinderC0028b extends InterfaceC0607t.a {
        public BinderC0028b() {
        }

        @Override // p000.InterfaceC0607t
        /* renamed from: a */
        public void mo180a(String str) {
            NotificationCompatSideChannelService.this.m178d(Binder.getCallingUid(), str);
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                NotificationCompatSideChannelService.this.m177c(str);
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }

        @Override // p000.InterfaceC0607t
        /* renamed from: b */
        public void mo181b(String str, int i, String str2, Notification notification) {
            NotificationCompatSideChannelService.this.m178d(Binder.getCallingUid(), str);
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                NotificationCompatSideChannelService.this.m179e(str, i, str2, notification);
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }

        @Override // p000.InterfaceC0607t
        /* renamed from: c */
        public void mo182c(String str, int i, String str2) {
            NotificationCompatSideChannelService.this.m178d(Binder.getCallingUid(), str);
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                NotificationCompatSideChannelService.this.m176b(str, i, str2);
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }

    /* renamed from: b */
    public abstract void m176b(String str, int i, String str2);

    /* renamed from: c */
    public abstract void m177c(String str);

    /* renamed from: d */
    public final void m178d(int i, String str) {
        for (String str2 : getPackageManager().getPackagesForUid(i)) {
            if (str2.equals(str)) {
                return;
            }
        }
        throw new SecurityException("NotificationSideChannelService: Uid " + i + " is not authorized for package " + str);
    }

    /* renamed from: e */
    public abstract void m179e(String str, int i, String str2, Notification notification);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (!intent.getAction().equals("android.support.BIND_NOTIFICATION_SIDE_CHANNEL") || Build.VERSION.SDK_INT > 19) {
            return null;
        }
        return new BinderC0028b();
    }
}
