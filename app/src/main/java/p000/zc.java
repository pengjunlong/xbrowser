package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.BrowserFrameLayout;
import com.xbrowser.play.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class zc extends FrameLayout {

    /* renamed from: h */
    public static zc f3782h = null;

    /* renamed from: i */
    public static int f3783i = 0;

    /* renamed from: j */
    public static int f3784j = 1;

    /* renamed from: k */
    public static int f3785k = 2;

    /* renamed from: l */
    public static int f3786l = 3;

    /* renamed from: a */
    public View f3787a;

    /* renamed from: b */
    public BrowserFrameLayout f3788b;

    /* renamed from: c */
    public PopupWindow f3789c;

    /* renamed from: d */
    public String f3790d;

    /* renamed from: e */
    public boolean f3791e;

    /* renamed from: f */
    public ArrayList<C0763k> f3792f;

    /* renamed from: g */
    public BaseAdapter f3793g;

    /* renamed from: zc$a */
    public class C0753a implements PopupWindow.OnDismissListener {

        /* renamed from: zc$a$a */
        public class a implements Runnable {

            /* renamed from: zc$a$a$a, reason: collision with other inner class name */
            public class RunnableC0798a implements Runnable {
                public RunnableC0798a(a aVar) {
                }

                @Override // java.lang.Runnable
                public void run() {
                    BrowserActivity.M0().f541h = false;
                }
            }

            public a(C0753a c0753a) {
            }

            @Override // java.lang.Runnable
            public void run() {
                BrowserActivity.M0().r0().postDelayed(new RunnableC0798a(this), 100L);
            }
        }

        public C0753a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            zc.this.m3732n(false);
            BrowserActivity.M0().runOnUiThread(new a(this));
        }
    }

    /* renamed from: zc$b */
    public class C0754b extends BaseAdapter {
        public C0754b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return zc.this.f3792f.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return zc.this.f3792f.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = zh.m3761K().m3806t();
            }
            TextView textView = (TextView) view.findViewById(R.id.menu_item_title);
            C0763k c0763k = zc.this.f3792f.get(i);
            textView.setText(c0763k.f3803b);
            ((TextView) view.findViewById(R.id.check_flag)).setVisibility(c0763k.f3804c.equals(zc.this.f3790d) ? 0 : 4);
            return view;
        }
    }

    /* renamed from: zc$c */
    public class ViewOnClickListenerC0755c implements View.OnClickListener {
        public ViewOnClickListenerC0755c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BrowserActivity.M0().f541h) {
                return;
            }
            zc.this.m3733p();
            BrowserActivity.M0().f541h = true;
        }
    }

    /* renamed from: zc$d */
    public class ViewOnClickListenerC0756d implements View.OnClickListener {
        public ViewOnClickListenerC0756d(zc zcVar) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            oe.m2550g().m2562m(wd.m3379k().m3384g().f2126d);
        }
    }

    /* renamed from: zc$e */
    public class ViewOnClickListenerC0757e implements View.OnClickListener {
        public ViewOnClickListenerC0757e(zc zcVar) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str = wd.m3379k().m3384g().f2126d;
            if (str != null) {
                Log.i("video-sniff", "media url:" + str);
                wd.m3379k().m3386i();
            }
        }
    }

    /* renamed from: zc$f */
    public class ViewOnClickListenerC0758f implements View.OnClickListener {
        public ViewOnClickListenerC0758f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str = wd.m3379k().m3384g().f2126d;
            if (str != null) {
                C0763k currentOpener = zc.this.getCurrentOpener();
                if (currentOpener.f3802a == zc.f3783i) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setDataAndType(Uri.parse(str), "video/*");
                    intent.putExtra("title", wd.m3379k().m3384g().f2128f);
                    zc.this.getContext().startActivity(intent);
                    return;
                }
                if (currentOpener.f3802a == zc.f3784j) {
                    BrowserActivity.M0().i1("x:plyr", true, 256);
                    return;
                }
                if (currentOpener.f3802a == zc.f3785k) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    BrowserActivity.M0().i1(str, true, 0);
                } else if (currentOpener.f3802a == zc.f3786l) {
                    String[] split = currentOpener.f3804c.split("@");
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.setDataAndType(Uri.parse(str), "video/*");
                    intent2.setClassName(split[1], split[0]);
                    intent2.putExtra("title", wd.m3379k().m3384g().f2128f);
                    zc.this.getContext().startActivity(intent2);
                }
            }
        }
    }

    /* renamed from: zc$g */
    public class ViewOnClickListenerC0759g implements View.OnClickListener {
        public ViewOnClickListenerC0759g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str = wd.m3379k().m3384g().f2126d;
            if (str != null) {
                oc.m2530g(zc.this.getContext(), str);
                Toast.makeText(zc.this.getContext(), R.string.toast_copy_link_to_clipboard, 1).show();
            }
        }
    }

    /* renamed from: zc$h */
    public class C0760h extends TouchDelegate {
        public C0760h(Rect rect, View view) {
            super(rect, view);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!zc.this.f3791e || motionEvent.getActionMasked() != 0) {
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Rect rect = new Rect();
            zc.this.getHitRect(rect);
            if (rect.contains((int) x, (int) y)) {
                return false;
            }
            zc.this.m3728j();
            return true;
        }
    }

    /* renamed from: zc$i */
    public class C0761i implements AdapterView.OnItemClickListener {
        public C0761i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            C0763k c0763k = zc.this.f3792f.get(i);
            zc.this.f3790d = c0763k.f3804c;
            rd.m2851M().A0("video.opener", zc.this.f3790d);
            zc.this.f3793g.notifyDataSetChanged();
        }
    }

    /* renamed from: zc$j */
    public class ViewOnTouchListenerC0762j implements View.OnTouchListener {
        public ViewOnTouchListenerC0762j() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 4) {
                return false;
            }
            zc.this.f3789c.dismiss();
            return true;
        }
    }

    /* renamed from: zc$k */
    public class C0763k {

        /* renamed from: a */
        public int f3802a;

        /* renamed from: b */
        public CharSequence f3803b;

        /* renamed from: c */
        public String f3804c;

        public C0763k(zc zcVar) {
        }
    }

    public zc(Context context) {
        super(context);
        this.f3790d = "share";
        this.f3791e = false;
        this.f3792f = new ArrayList<>();
        this.f3793g = new C0754b();
        m3729k();
        View m3796j = zh.m3761K().m3796j();
        this.f3787a = m3796j;
        View findViewById = m3796j.findViewById(R.id.btn_down);
        View findViewById2 = this.f3787a.findViewById(R.id.btn_play);
        View findViewById3 = this.f3787a.findViewById(R.id.btn_plyr_setting);
        View findViewById4 = this.f3787a.findViewById(R.id.btn_copy_link);
        View findViewById5 = this.f3787a.findViewById(R.id.btn_cast);
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(new ViewOnClickListenerC0755c());
        }
        if (findViewById5 != null) {
            findViewById5.setOnClickListener(new ViewOnClickListenerC0756d(this));
        }
        if (findViewById != null) {
            findViewById.setOnClickListener(new ViewOnClickListenerC0757e(this));
        }
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(new ViewOnClickListenerC0758f());
        }
        if (findViewById4 != null) {
            findViewById4.setOnClickListener(new ViewOnClickListenerC0759g());
        }
        setId(13398);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C0763k getCurrentOpener() {
        C0763k c0763k = null;
        for (int i = 0; i < this.f3792f.size(); i++) {
            C0763k c0763k2 = this.f3792f.get(i);
            if (c0763k2.f3804c.equals(this.f3790d)) {
                c0763k = c0763k2;
            }
        }
        return c0763k;
    }

    private Animation getShowAnimation() {
        return AnimationUtils.loadAnimation(getContext(), R.anim.faid_in);
    }

    /* renamed from: i */
    public static void m3725i() {
        zc zcVar = f3782h;
        if (zcVar != null) {
            zcVar.m3728j();
        }
    }

    /* renamed from: o */
    public static void m3726o(BrowserFrameLayout browserFrameLayout) {
        if (f3782h == null) {
            f3782h = new zc(browserFrameLayout.getContext());
        }
        zc zcVar = f3782h;
        if (zcVar.f3791e) {
            return;
        }
        zcVar.m3731m(browserFrameLayout);
    }

    /* renamed from: h */
    public final void m3727h() {
        if (TextUtils.isEmpty(this.f3790d)) {
            this.f3790d = "share";
        }
        int i = -1;
        for (int i2 = 0; i2 < this.f3792f.size(); i2++) {
            if (this.f3792f.get(i2).f3804c.equals(this.f3790d)) {
                i = i2;
            }
        }
        if (i < 0) {
            this.f3790d = "share";
        }
    }

    /* renamed from: j */
    public void m3728j() {
        BrowserFrameLayout browserFrameLayout = this.f3788b;
        if (browserFrameLayout != null) {
            browserFrameLayout.removeView(this);
            this.f3788b.setTouchDelegate(null);
        }
        PopupWindow popupWindow = this.f3789c;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.f3789c.dismiss();
        }
        this.f3791e = false;
    }

    /* renamed from: k */
    public final void m3729k() {
        this.f3790d = rd.m2851M().m2879T("video.opener", "share");
        m3730l();
        m3727h();
    }

    /* renamed from: l */
    public final void m3730l() {
        C0763k c0763k = new C0763k(this);
        c0763k.f3802a = f3783i;
        c0763k.f3803b = getContext().getString(R.string.opt_forward_third_party);
        c0763k.f3804c = "share";
        this.f3792f.add(c0763k);
        C0763k c0763k2 = new C0763k(this);
        c0763k2.f3802a = f3784j;
        c0763k2.f3803b = getContext().getString(R.string.opt_build_in_player);
        c0763k2.f3804c = "xplayer";
        this.f3792f.add(c0763k2);
        C0763k c0763k3 = new C0763k(this);
        c0763k3.f3802a = f3785k;
        c0763k3.f3803b = getContext().getString(R.string.opt_open_in_new_tab);
        c0763k3.f3804c = "play_at_new_tab";
        this.f3792f.add(c0763k3);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(Uri.parse(wd.m3379k().m3384g().f2126d), "video/*");
        PackageManager packageManager = getContext().getPackageManager();
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        for (int i = 0; i < queryIntentActivities.size(); i++) {
            ActivityInfo activityInfo = queryIntentActivities.get(i).activityInfo;
            C0763k c0763k4 = new C0763k(this);
            c0763k4.f3802a = f3786l;
            c0763k4.f3803b = activityInfo.loadLabel(packageManager);
            c0763k4.f3804c = activityInfo.name + "@" + activityInfo.packageName;
            this.f3792f.add(c0763k4);
        }
    }

    /* renamed from: m */
    public void m3731m(BrowserFrameLayout browserFrameLayout) {
        this.f3788b = browserFrameLayout;
        Rect rect = new Rect();
        this.f3788b.getHitRect(rect);
        C0760h c0760h = new C0760h(rect, this.f3787a);
        if (this.f3788b.findViewById(13398) == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            removeAllViews();
            addView(this.f3787a);
            browserFrameLayout.getContext().getResources().getDimension(R.dimen.fcb_gravity_x);
            int dimension = (int) browserFrameLayout.getContext().getResources().getDimension(R.dimen.fcb_gravity_y);
            layoutParams.gravity = 83;
            layoutParams.bottomMargin = dimension;
            setLayoutParams(layoutParams);
            setAnimation(getShowAnimation());
            this.f3788b.addView(this);
            this.f3788b.setTouchDelegate(c0760h);
            this.f3791e = true;
        }
    }

    /* renamed from: n */
    public final void m3732n(boolean z) {
        float f = z ? 0.4f : 1.0f;
        WindowManager.LayoutParams attributes = BrowserActivity.M0().getWindow().getAttributes();
        attributes.alpha = f;
        BrowserActivity.M0().getWindow().setAttributes(attributes);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getAction() == 0 && (x < 0 || x >= getWidth() || y < 0 || y >= getHeight())) {
            m3728j();
            return true;
        }
        if (motionEvent.getAction() == 4) {
            m3728j();
            return true;
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    /* renamed from: p */
    public void m3733p() {
        View m3807u = zh.m3761K().m3807u();
        ListView listView = (ListView) m3807u.findViewById(R.id.open_method_list);
        listView.setAdapter((ListAdapter) this.f3793g);
        listView.setOnItemClickListener(new C0761i());
        int dimension = (int) getContext().getResources().getDimension(R.dimen.plyr_setting_menu_margin_x);
        int height = BrowserActivity.M0().findViewById(R.id.bottom_content).getHeight() + getMeasuredHeight();
        PopupWindow popupWindow = new PopupWindow(m3807u, (int) getContext().getResources().getDimension(R.dimen.plyr_setting_menu_width), -2);
        this.f3789c = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f3789c.setTouchable(true);
        this.f3789c.setBackgroundDrawable(new BitmapDrawable());
        this.f3789c.setTouchInterceptor(new ViewOnTouchListenerC0762j());
        this.f3789c.setOnDismissListener(new C0753a());
        this.f3789c.showAtLocation(this.f3788b, 83, dimension, height);
        m3732n(true);
    }
}
