package p000;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class qf extends ye {

    /* renamed from: a */
    public BrowserActivity f2724a;

    /* renamed from: b */
    public String f2725b;

    /* renamed from: c */
    public String f2726c;

    /* renamed from: d */
    public String f2727d;

    /* renamed from: e */
    public String f2728e;

    /* renamed from: f */
    public PopupWindow f2729f;

    /* renamed from: g */
    public CheckBox f2730g;

    /* renamed from: h */
    public C0555h f2731h;

    /* renamed from: i */
    public TextView f2732i;

    /* renamed from: j */
    public boolean f2733j;

    /* renamed from: k */
    public boolean f2734k;

    /* renamed from: qf$a */
    public class ViewOnClickListenerC0548a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f2735a;

        /* renamed from: b */
        public final /* synthetic */ ImageView f2736b;

        public ViewOnClickListenerC0548a(qf qfVar, TextView textView, ImageView imageView) {
            this.f2735a = textView;
            this.f2736b = imageView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f2735a.setEnabled(true);
            this.f2735a.setTextColor(-16777216);
            this.f2735a.setBackgroundResource(R.drawable.default_search_box_bg);
            this.f2736b.setVisibility(8);
        }
    }

    /* renamed from: qf$b */
    public class ViewOnClickListenerC0549b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ View f2737a;

        public ViewOnClickListenerC0549b(View view) {
            this.f2737a = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            qf qfVar = qf.this;
            if (qfVar.f2733j) {
                return;
            }
            qfVar.m2808h(this.f2737a);
        }
    }

    /* renamed from: qf$c */
    public class C0550c implements CompoundButton.OnCheckedChangeListener {
        public C0550c(qf qfVar) {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            rd.m2851M().A0("bind_default_downloader", z ? rd.m2851M().m2879T("default_downloader", "") : "");
        }
    }

    /* renamed from: qf$d */
    public class ViewOnClickListenerC0551d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f2739a;

        public ViewOnClickListenerC0551d(TextView textView) {
            this.f2739a = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TextUtils.isEmpty(this.f2739a.getEditableText().toString())) {
                Toast.makeText(qf.this.f2724a, R.string.toast_invalid_url, 0).show();
            } else {
                qf.this.mo735f();
                qf.this.dismiss();
            }
        }
    }

    /* renamed from: qf$e */
    public class ViewOnClickListenerC0552e implements View.OnClickListener {
        public ViewOnClickListenerC0552e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            qf.this.mo734e();
        }
    }

    /* renamed from: qf$f */
    public class ViewOnClickListenerC0553f implements View.OnClickListener {
        public ViewOnClickListenerC0553f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            qf.this.mo733d();
            qf.this.dismiss();
        }
    }

    /* renamed from: qf$g */
    public class C0554g implements PopupWindow.OnDismissListener {

        /* renamed from: qf$g$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                qf.this.f2733j = false;
            }
        }

        public C0554g() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            qf.this.f2724a.r0().postDelayed(new a(), 100L);
        }
    }

    /* renamed from: qf$h */
    public class C0555h extends BaseAdapter {

        /* renamed from: a */
        public ArrayList<C0556i> f2745a = new ArrayList<>();

        /* renamed from: qf$h$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ int f2747a;

            public a(int i) {
                this.f2747a = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CheckBox checkBox;
                int i;
                C0556i c0556i = (C0556i) C0555h.this.f2745a.get(this.f2747a);
                qf.this.f2732i.setText(c0556i.f2749a);
                rd.m2851M().A0("default_downloader", c0556i.f2750b);
                qf.this.f2729f.dismiss();
                if (qf.this.f2730g != null) {
                    if (c0556i.f2750b.equals("com.x.browser.downloader") || c0556i.f2750b.equals("com.android.providers.downloads")) {
                        checkBox = qf.this.f2730g;
                        i = 8;
                    } else {
                        checkBox = qf.this.f2730g;
                        i = 0;
                    }
                    checkBox.setVisibility(i);
                }
            }
        }

        public C0555h() {
        }

        /* renamed from: b */
        public void m2810b(C0556i c0556i) {
            this.f2745a.add(c0556i);
        }

        /* renamed from: c */
        public C0556i m2811c(String str) {
            for (int i = 0; i < this.f2745a.size(); i++) {
                C0556i c0556i = this.f2745a.get(i);
                if (c0556i.f2750b.equals(str)) {
                    return c0556i;
                }
            }
            return null;
        }

        @Override // android.widget.Adapter
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C0556i getItem(int i) {
            return this.f2745a.get(i);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f2745a.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            TextView textView = (TextView) View.inflate(qf.this.f2724a, R.layout.downloader_item, null).findViewById(R.id.downloader_title);
            textView.setClickable(true);
            textView.setOnClickListener(new a(i));
            textView.setText(this.f2745a.get(i).f2749a);
            return textView;
        }
    }

    /* renamed from: qf$i */
    public class C0556i {

        /* renamed from: a */
        public String f2749a;

        /* renamed from: b */
        public String f2750b;

        public C0556i(qf qfVar) {
        }
    }

    public qf(BrowserActivity browserActivity) {
        this(browserActivity, true);
    }

    public qf(BrowserActivity browserActivity, boolean z) {
        super(browserActivity);
        this.f2724a = null;
        this.f2725b = null;
        this.f2726c = null;
        this.f2727d = null;
        this.f2728e = null;
        this.f2729f = null;
        this.f2730g = null;
        this.f2731h = new C0555h();
        this.f2732i = null;
        this.f2733j = false;
        this.f2734k = true;
        this.f2724a = browserActivity;
        this.f2734k = z;
        m2806c();
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_download_confirm);
        ImageView imageView = (ImageView) findViewById(R.id.rename);
        TextView textView = (TextView) findViewById(R.id.title_info);
        TextView textView2 = (TextView) findViewById(R.id.text_info);
        TextView textView3 = (TextView) findViewById(R.id.file_name);
        TextView textView4 = (TextView) findViewById(R.id.file_size);
        textView.setText(this.f2725b);
        textView2.setText(this.f2726c);
        textView3.setText(this.f2727d);
        textView4.setText(this.f2728e);
        imageView.setOnClickListener(new ViewOnClickListenerC0548a(this, textView3, imageView));
        View findViewById = findViewById(R.id.downloader_selector);
        if (this.f2734k) {
            findViewById.setOnClickListener(new ViewOnClickListenerC0549b(findViewById));
            String m2879T = rd.m2851M().m2879T("default_downloader", "com.x.browser.downloader");
            CheckBox checkBox = (CheckBox) findViewById(R.id.as_default_downloader);
            this.f2730g = checkBox;
            if (checkBox != null) {
                if (!TextUtils.isEmpty(m2879T) && !m2879T.equals("com.x.browser.downloader") && !m2879T.equals("com.android.providers.downloads") && oe.m2550g().m2552b(m2879T)) {
                    this.f2730g.setVisibility(0);
                }
                this.f2730g.setOnCheckedChangeListener(new C0550c(this));
            }
            this.f2732i = (TextView) findViewById.findViewById(R.id.download_name);
            C0556i m2811c = this.f2731h.m2811c(m2879T);
            if (m2811c != null) {
                this.f2732i.setText(m2811c.f2749a);
            } else {
                rd.m2851M().A0("default_downloader", "com.x.browser.downloader");
                this.f2732i.setText(R.string.title_default_downloader);
            }
        } else {
            findViewById.setVisibility(8);
        }
        ((Button) findViewById(R.id.btn_ok)).setOnClickListener(new ViewOnClickListenerC0551d(textView3));
        ((Button) findViewById(R.id.btn_copy_link)).setOnClickListener(new ViewOnClickListenerC0552e());
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0553f());
    }

    /* renamed from: c */
    public final void m2806c() {
        C0556i c0556i = new C0556i(this);
        c0556i.f2749a = this.f2724a.getString(R.string.title_default_downloader);
        c0556i.f2750b = "com.x.browser.downloader";
        this.f2731h.m2810b(c0556i);
        if (pd.m2624s().m2641g()) {
            C0556i c0556i2 = new C0556i(this);
            c0556i2.f2749a = this.f2724a.getString(R.string.title_system_downloader);
            c0556i2.f2750b = "com.android.providers.downloads";
            this.f2731h.m2810b(c0556i2);
        }
        if (oe.m2550g().m2552b("com.dv.adm.pay")) {
            C0556i c0556i3 = new C0556i(this);
            c0556i3.f2749a = this.f2724a.getString(R.string.addon_adm_title);
            c0556i3.f2750b = "com.dv.adm.pay";
            this.f2731h.m2810b(c0556i3);
        }
        if (oe.m2550g().m2552b("com.dv.adm")) {
            C0556i c0556i4 = new C0556i(this);
            c0556i4.f2749a = this.f2724a.getString(R.string.addon_adm_title);
            c0556i4.f2750b = "com.dv.adm";
            this.f2731h.m2810b(c0556i4);
        }
        if (oe.m2550g().m2552b("idm.internet.download.manager.plus")) {
            C0556i c0556i5 = new C0556i(this);
            c0556i5.f2749a = this.f2724a.getString(R.string.addon_idm_title);
            c0556i5.f2750b = "idm.internet.download.manager.plus";
            this.f2731h.m2810b(c0556i5);
        }
        if (oe.m2550g().m2552b("idm.internet.download.manager")) {
            C0556i c0556i6 = new C0556i(this);
            c0556i6.f2749a = this.f2724a.getString(R.string.addon_idm_title);
            c0556i6.f2750b = "idm.internet.download.manager";
            this.f2731h.m2810b(c0556i6);
        }
    }

    /* renamed from: d */
    public abstract void mo733d();

    /* renamed from: e */
    public abstract void mo734e();

    /* renamed from: f */
    public abstract void mo735f();

    /* renamed from: g */
    public void m2807g(String str, String str2, String str3, String str4) {
        this.f2725b = str;
        this.f2726c = str2;
        this.f2727d = str3;
        String string = this.f2724a.getString(R.string.dlg_download_size);
        Object[] objArr = new Object[1];
        if (str4.indexOf("--") >= 0 || str4.indexOf("0B") >= 0) {
            str4 = this.f2724a.getString(R.string.dlg_download_size_unknown);
        }
        objArr[0] = str4;
        this.f2728e = String.format(string, objArr);
        show();
    }

    /* renamed from: h */
    public final void m2808h(View view) {
        int dimension = (int) this.f2724a.getResources().getDimension(R.dimen.popmenu_offset_y);
        View inflate = View.inflate(this.f2724a, R.layout.select_downloader_pop_win, null);
        this.f2729f = new PopupWindow(inflate, view.getMeasuredWidth(), -2);
        ListView listView = (ListView) inflate.findViewById(R.id.downloader_list_view);
        listView.setAdapter((ListAdapter) this.f2731h);
        listView.setFocusable(true);
        this.f2729f.setTouchable(true);
        this.f2729f.setOnDismissListener(new C0554g());
        this.f2729f.setBackgroundDrawable(new ColorDrawable(0));
        this.f2729f.setOutsideTouchable(true);
        this.f2729f.showAsDropDown(view, 0, dimension);
        this.f2733j = true;
    }
}
