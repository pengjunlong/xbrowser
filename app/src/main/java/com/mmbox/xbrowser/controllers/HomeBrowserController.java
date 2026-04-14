package com.mmbox.xbrowser.controllers;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.Toast;
import com.mmbox.widget.DragableGridView;
import com.mmbox.xbrowser.BrowserActivity;
import com.mmbox.xbrowser.BrowserControllerListener;
import com.mmbox.xbrowser.BrowserFrameLayout;
import com.mmbox.xbrowser.provider.BrowserProvider;
import com.xbrowser.play.R;
import java.util.ArrayList;
import java.util.Iterator;
import p000.bd;
import p000.ec;
import p000.ee;
import p000.ge;
import p000.hb;
import p000.he;
import p000.ic;
import p000.kd;
import p000.kf;
import p000.nc;
import p000.nh;
import p000.ob;
import p000.oc;
import p000.oe;
import p000.rd;
import p000.th;
import p000.uh;
import p000.vd;
import p000.vh;
import p000.yc;
import p000.zh;
import p000.zi;

/* loaded from: classes.dex */
public class HomeBrowserController extends AbsBrowserController implements AdapterView.OnItemClickListener, kd.InterfaceC0422b, DragableGridView.InterfaceC0099c {

    /* renamed from: u */
    public static int[] f747u = {-1218000, -535244, -14306403, -970933, -12160791, -5941521};

    /* renamed from: j */
    public C0193h f748j;

    /* renamed from: k */
    public FrameLayout f749k;

    /* renamed from: l */
    public DragableGridView f750l;

    /* renamed from: m */
    public ArrayList<C0194i> f751m;

    /* renamed from: n */
    public boolean f752n;

    /* renamed from: o */
    public C0194i f753o;

    /* renamed from: p */
    public int f754p;

    /* renamed from: q */
    public WindowManager f755q;

    /* renamed from: r */
    public View f756r;

    /* renamed from: s */
    public boolean f757s;

    /* renamed from: t */
    public float f758t;

    /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$a */
    public class ViewOnTouchListenerC0186a implements View.OnTouchListener {
        public ViewOnTouchListenerC0186a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            DragableGridView dragableGridView = HomeBrowserController.this.f750l;
            if (dragableGridView == null) {
                return false;
            }
            dragableGridView.m562e(10);
            return true;
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$b */
    public class ViewOnClickListenerC0187b implements View.OnClickListener {
        public ViewOnClickListenerC0187b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toast.makeText(HomeBrowserController.this.f738a, R.string.toast_choose_home_bg, 1).show();
            HomeBrowserController.this.f738a.v1();
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$c */
    public class ViewOnLongClickListenerC0188c implements View.OnLongClickListener {

        /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$c$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                new kf(HomeBrowserController.this.f738a).show();
            }
        }

        public ViewOnLongClickListenerC0188c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            HomeBrowserController.this.f738a.runOnUiThread(new a());
            return true;
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$d */
    public class ViewOnClickListenerC0189d implements View.OnClickListener {

        /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$d$a */
        public class a implements BrowserFrameLayout.InterfaceC0169s {
            public a() {
            }

            @Override // com.mmbox.xbrowser.BrowserFrameLayout.InterfaceC0169s
            /* renamed from: a */
            public void mo683a() {
                HomeBrowserController.this.f738a.k0().m732z().mo840d().requestFocus();
            }
        }

        public ViewOnClickListenerC0189d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (rd.m2851M().m2866E() == 8193) {
                HomeBrowserController.this.f738a.v0().a0(new a());
            } else {
                HomeBrowserController.this.f738a.k0().m732z().mo840d().requestFocus();
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$e */
    public class ViewOnClickListenerC0190e implements View.OnClickListener {
        public ViewOnClickListenerC0190e(HomeBrowserController homeBrowserController) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            oe.m2550g().m2563n();
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$f */
    public class C0191f implements AdapterView.OnItemLongClickListener {

        /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$f$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                HomeBrowserController.this.f750l.m565h();
            }
        }

        public C0191f() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            C0194i c0194i = HomeBrowserController.this.f751m.get(i);
            if (HomeBrowserController.this.f750l.getState() != 10) {
                HomeBrowserController.this.f738a.runOnUiThread(new a());
                return true;
            }
            boolean m3790d = zh.m3761K().m3790d();
            int count = adapterView.getCount();
            if (!m3790d) {
                count--;
            }
            if (i >= count) {
                return false;
            }
            HomeBrowserController homeBrowserController = HomeBrowserController.this;
            homeBrowserController.f753o = c0194i;
            homeBrowserController.f750l.m565h();
            HomeBrowserController.this.m837V();
            return true;
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$g */
    public class RunnableC0192g implements Runnable {
        public RunnableC0192g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (zh.m3761K().m3777O()) {
                zh.m3761K().b0(zh.m3761K().m3772I());
            } else {
                zh.m3761K().a0();
            }
            BrowserControllerListener m807K = HomeBrowserController.this.m807K();
            HomeBrowserController homeBrowserController = HomeBrowserController.this;
            m807K.mo722j(homeBrowserController, homeBrowserController.mo810b());
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$h */
    public class C0193h extends BaseAdapter {

        /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$h$a */
        public class a implements ec.InterfaceC0287b {

            /* renamed from: a */
            public final /* synthetic */ ImageView f769a;

            public a(C0193h c0193h, ImageView imageView) {
                this.f769a = imageView;
            }

            @Override // p000.ec.InterfaceC0287b
            /* renamed from: a */
            public void mo471a(Drawable drawable) {
                if (drawable != null) {
                    this.f769a.setImageDrawable(drawable);
                }
            }

            @Override // p000.ec.InterfaceC0287b
            /* renamed from: b */
            public void mo472b() {
            }
        }

        /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$h$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ View f770a;

            public b(View view) {
                this.f770a = view;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Log.i("drag-view", " >>>>>>> do delete item");
                HomeBrowserController.this.f750l.m571n(this.f770a);
            }
        }

        public C0193h(Context context) {
            LayoutInflater.from(context);
            HomeBrowserController.this.f751m = new ArrayList<>(7);
            m845b();
        }

        /* renamed from: a */
        public void m844a(int i, View view) {
            Drawable bdVar;
            ImageView imageView = (ImageView) view.findViewById(R.id.item_icon);
            TextView textView = (TextView) view.findViewById(R.id.item_text);
            ImageView imageView2 = (ImageView) view.findViewById(R.id.delete_item);
            C0194i c0194i = HomeBrowserController.this.f751m.get(i);
            view.setTag(c0194i);
            textView.setText(c0194i.f773b);
            if (c0194i.f772a.equals("x:add-qa")) {
                if (rd.m2851M().f2823X == 0) {
                    bdVar = new yc(BitmapFactory.decodeResource(HomeBrowserController.this.f738a.getResources(), R.drawable.ic_add_new_qa));
                } else if (rd.m2851M().f2823X == 1) {
                    bdVar = new bd(BitmapFactory.decodeResource(HomeBrowserController.this.f738a.getResources(), R.drawable.ic_add_new_qa), ic.m1611d().m1614c());
                } else {
                    imageView.setImageResource(R.drawable.ic_add_new_qa);
                }
                imageView.setImageDrawable(bdVar);
            } else {
                String m1063a = ee.m1062d().m1063a(c0194i.f772a, 0);
                Drawable m3313e = vd.m3309c().m3313e(c0194i.f772a, m1063a, rd.m2851M().f2823X);
                if (m3313e == null && m1063a != null) {
                    HomeBrowserController.this.m836U(imageView, c0194i);
                    if (HomeBrowserController.this.f754p <= (!oc.m2508F(HomeBrowserController.this.f738a) ? 3 : 10)) {
                        ec.m1059a().m1060b(m1063a, new a(this, imageView));
                    }
                } else if (m1063a == null) {
                    HomeBrowserController.this.m836U(imageView, c0194i);
                } else {
                    imageView.setImageDrawable(m3313e);
                }
            }
            imageView2.setOnClickListener(new b(view));
            if (HomeBrowserController.this.f750l.getState() == 10) {
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                }
            } else if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            if (rd.m2851M().f2841p) {
                Drawable drawable = imageView.getDrawable();
                if (drawable != null) {
                    drawable.setColorFilter(-1608111570, PorterDuff.Mode.DARKEN);
                    return;
                }
                return;
            }
            Drawable drawable2 = imageView.getDrawable();
            if (drawable2 != null) {
                drawable2.clearColorFilter();
            }
        }

        /* renamed from: b */
        public void m845b() {
            HomeBrowserController.this.f751m.clear();
            try {
                Cursor query = uh.s0().getReadableDatabase().query("quick_access", th.f3090e, "status>=?", new String[]{"0"}, null, null, "item_order DESC");
                if (query != null) {
                    if (query.moveToFirst()) {
                        do {
                            C0194i c0194i = new C0194i(HomeBrowserController.this);
                            c0194i.f773b = query.getString(query.getColumnIndex("title"));
                            c0194i.f772a = query.getString(query.getColumnIndex("url"));
                            c0194i.f775d = query.getInt(query.getColumnIndex("item_order"));
                            HomeBrowserController.this.f751m.add(c0194i);
                        } while (query.moveToNext());
                    }
                    query.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return (HomeBrowserController.this.f750l.getState() != 10 || zh.m3761K().m3790d()) ? HomeBrowserController.this.f751m.size() - 1 : HomeBrowserController.this.f751m.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return HomeBrowserController.this.f751m.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View m3798l = zh.m3761K().m3798l();
            m844a(i, m3798l);
            return m3798l;
        }
    }

    /* renamed from: com.mmbox.xbrowser.controllers.HomeBrowserController$i */
    public class C0194i {

        /* renamed from: a */
        public String f772a = null;

        /* renamed from: b */
        public String f773b = null;

        /* renamed from: c */
        public int f774c = 0;

        /* renamed from: d */
        public int f775d;

        public C0194i(HomeBrowserController homeBrowserController) {
        }
    }

    public HomeBrowserController(BrowserActivity browserActivity, BrowserControllerListener browserControllerListener) {
        super(browserActivity, browserControllerListener);
        this.f748j = null;
        this.f749k = null;
        this.f750l = null;
        this.f751m = null;
        this.f752n = false;
        this.f753o = new C0194i(this);
        this.f754p = 0;
        this.f756r = null;
        this.f757s = false;
        this.f758t = -1.0f;
        this.f748j = new C0193h(browserActivity);
        this.f749k = new FrameLayout(this.f738a);
        m835T();
        m834S();
        this.f754p = rd.m2851M().m2878S("home_load_times", 0);
        rd m2851M = rd.m2851M();
        int i = this.f754p + 1;
        this.f754p = i;
        m2851M.x0("home_load_times", i);
    }

    /* renamed from: Q */
    public static Bitmap m829Q(String str, String str2) {
        float f = 64;
        return ic.m1611d().m1613b(str.charAt(0) + "", 32.0f, f, f, f747u[str2.length() > f747u.length ? str2.length() % f747u.length : str2.length() - 1], -1, 0.0f, rd.m2851M().f2823X);
    }

    @Override // p000.kd.InterfaceC0422b
    /* renamed from: A */
    public boolean mo830A(kd kdVar, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        kdVar.m1877d(this.f738a.getResources().getString(R.string.context_menu_remve_qa), R.string.context_menu_remve_qa);
        kdVar.m1877d(this.f738a.getResources().getString(R.string.context_menu_send_to_destop), R.string.context_menu_send_to_destop);
        return true;
    }

    @Override // p000.ob.InterfaceC0493a
    /* renamed from: D */
    public void mo406D(ob obVar, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (obVar.mo2502p() == R.string.context_menu_remve_qa) {
            C0194i c0194i = this.f753o;
        } else if (obVar.mo2502p() == R.string.context_menu_send_to_destop) {
            Toast.makeText(this.f738a, String.format(this.f738a.getString(R.string.toast_install_shortcut), this.f753o.f773b), 0).show();
        }
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController
    /* renamed from: I */
    public void mo805I(String str) {
    }

    /* renamed from: O */
    public final void m831O(View view) {
        Resources resources;
        int i;
        if (zh.m3761K().m3764A().mo1360r()) {
            float f = 0.0f;
            View findViewById = view.findViewById(R.id.home_header_container);
            if (findViewById != null) {
                view = findViewById;
            }
            if (this.f738a.getResources().getConfiguration().orientation != 2) {
                if (this.f738a.getResources().getConfiguration().orientation == 1) {
                    resources = this.f738a.getResources();
                    i = R.dimen.portrait_home_padding_top;
                }
                view.setPadding(view.getPaddingLeft(), (int) f, view.getPaddingRight(), view.getPaddingBottom());
            }
            resources = this.f738a.getResources();
            i = R.dimen.landscape_home_padding_top;
            f = resources.getDimension(i);
            view.setPadding(view.getPaddingLeft(), (int) f, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    /* renamed from: P */
    public final ArrayList<C0194i> m832P() {
        ArrayList<C0194i> arrayList = new ArrayList<>(7);
        Iterator<C0194i> it = this.f751m.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* renamed from: R */
    public final void m833R() {
        if (this.f757s) {
            this.f755q.removeView(this.f756r);
            this.f757s = false;
        }
    }

    /* renamed from: S */
    public final void m834S() {
        this.f755q = (WindowManager) this.f738a.getSystemService("window");
        this.f756r = View.inflate(this.f738a, R.layout.home_view_darg_area, null);
    }

    /* renamed from: T */
    public final void m835T() {
        View m3797k = zh.m3761K().m3797k();
        m831O(m3797k);
        this.f749k.removeAllViews();
        this.f749k.addView(m3797k);
        m3797k.setOnTouchListener(new ViewOnTouchListenerC0186a());
        ImageView imageView = (ImageView) m3797k.findViewById(R.id.slogan);
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC0187b());
        }
        DragableGridView dragableGridView = (DragableGridView) m3797k.findViewById(R.id.gridview);
        this.f750l = dragableGridView;
        dragableGridView.setOverScrollMode(0);
        if (m3797k.findViewById(R.id.fake_search_bar) != null) {
            View findViewById = this.f749k.findViewById(R.id.fake_search_bar);
            findViewById.setOnLongClickListener(new ViewOnLongClickListenerC0188c());
            findViewById.setClickable(true);
            findViewById.setOnClickListener(new ViewOnClickListenerC0189d());
            ImageView imageView2 = (ImageView) findViewById.findViewById(R.id.fake_search_icon);
            if (!nc.m2298A().m2323h().equals("huawei") || oe.m2550g().m2561l("com.x.addon.qrscan")) {
                imageView2.setVisibility(0);
                imageView2.setOnClickListener(new ViewOnClickListenerC0190e(this));
            }
        }
        this.f750l.setAdapter((ListAdapter) this.f748j);
        this.f750l.setGridViewSateListener(this);
        this.f750l.setOnItemClickListener(this);
        this.f750l.setOnItemLongClickListener(new C0191f());
    }

    /* renamed from: U */
    public final void m836U(ImageView imageView, C0194i c0194i) {
        imageView.setImageBitmap(m829Q(c0194i.f773b, c0194i.f772a));
    }

    /* renamed from: V */
    public final void m837V() {
        View findViewById = this.f738a.findViewById(R.id.top_content);
        int m2300C = nc.m2298A().m2300C("status_bar_height");
        int height = findViewById.getHeight();
        if (!zh.m3761K().m3766C().equals("0") && !zh.m3761K().m3766C().equals("1")) {
            if (zh.m3761K().m3766C().equals("2")) {
                findViewById.getHeight();
                return;
            }
            if (!zh.m3761K().m3766C().equals("3")) {
                m2300C = 0;
                zh.m3761K().m3766C().equals("1");
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.gravity = 51;
                layoutParams.width = -1;
                layoutParams.height = height;
                layoutParams.x = 0;
                layoutParams.y = m2300C;
                layoutParams.flags = 408;
                layoutParams.format = -3;
                layoutParams.windowAnimations = 0;
                this.f755q.addView(this.f756r, layoutParams);
                this.f757s = true;
            }
        }
        height = findViewById.getHeight();
        zh.m3761K().m3766C().equals("1");
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
        layoutParams2.gravity = 51;
        layoutParams2.width = -1;
        layoutParams2.height = height;
        layoutParams2.x = 0;
        layoutParams2.y = m2300C;
        layoutParams2.flags = 408;
        layoutParams2.format = -3;
        layoutParams2.windowAnimations = 0;
        this.f755q.addView(this.f756r, layoutParams2);
        this.f757s = true;
    }

    /* renamed from: W */
    public final void m838W(ArrayList<C0194i> arrayList) {
        ContentValues contentValues;
        SQLiteDatabase writableDatabase = uh.s0().getWritableDatabase();
        try {
            try {
                writableDatabase.beginTransaction();
                for (int i = 0; i < arrayList.size(); i++) {
                    C0194i c0194i = arrayList.get(i);
                    String[] strArr = {c0194i.f772a};
                    if (c0194i.f773b.equals("{tag#delete}")) {
                        Log.i("drag-view", "remove this index");
                        contentValues = new ContentValues();
                        contentValues.put("status", (Integer) (-1));
                    } else if (!c0194i.f772a.equals("x:add-qa")) {
                        contentValues = new ContentValues();
                        contentValues.put("item_order", Integer.valueOf(2147482647 - i));
                    }
                    writableDatabase.update("quick_access", contentValues, "url = ?", strArr);
                }
                writableDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            writableDatabase.endTransaction();
            zi.m3821k().m3825m("syncable_quick_access").m2133p();
        }
    }

    /* renamed from: X */
    public final void m839X() {
        String str;
        nh m1333f;
        vh m732z = this.f738a.k0().m732z();
        String string = this.f738a.getString(R.string.search_box_hit);
        if (!ge.m1328e().m1345r() || rd.m2851M().f2800A || (m1333f = ge.m1328e().m1333f()) == null) {
            str = "";
        } else {
            str = this.f738a.getString(R.string.search_preffix) + m1333f.f2392a;
        }
        if (!this.f738a.f538e) {
            m732z.m3340Z(str);
            if (!str.equals(string)) {
                m732z.m3339Y(str);
            }
        }
        int i = 0;
        m732z.m3337W(mo826y(0));
        this.f738a.f538e = false;
        View findViewById = this.f749k.findViewById(R.id.incognito_indicator);
        if (findViewById != null) {
            if (!rd.m2851M().f2844s && this.f745h != 8) {
                i = 4;
            }
            findViewById.setVisibility(i);
        }
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: a */
    public String mo809a() {
        return m806J().getResources().getString(R.string.home_controller_title);
    }

    @Override // p000.nb
    /* renamed from: d */
    public View mo840d() {
        return this.f749k;
    }

    @Override // p000.mb
    /* renamed from: e */
    public boolean mo841e(String str, SharedPreferences sharedPreferences) {
        return true;
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.ld
    /* renamed from: g */
    public void mo813g() {
        this.f748j.notifyDataSetChanged();
    }

    @Override // com.mmbox.widget.DragableGridView.InterfaceC0099c
    /* renamed from: i */
    public void mo574i(ArrayList<Integer> arrayList) {
        int indexOf;
        Log.i("drag-view", ">>>> onItemOderChange");
        ArrayList<C0194i> m832P = m832P();
        for (int i = 0; i < this.f750l.getChildCount(); i++) {
            View childAt = this.f750l.getChildAt(i);
            if (i < arrayList.size()) {
                int intValue = arrayList.get(i).intValue();
                C0194i c0194i = (C0194i) childAt.getTag();
                if (intValue != -1) {
                    if (intValue == -2) {
                        indexOf = m832P.indexOf(c0194i);
                        c0194i.f773b = "{tag#delete}";
                    } else {
                        Log.i("drag-view", "Move item from :" + i + " to: " + intValue);
                        View childAt2 = this.f750l.getChildAt(intValue);
                        if (childAt2 != null) {
                            indexOf = this.f751m.indexOf((C0194i) childAt2.getTag());
                        }
                    }
                    m832P.set(indexOf, c0194i);
                }
            }
        }
        Iterator<C0194i> it = m832P.iterator();
        while (it.hasNext()) {
            C0194i next = it.next();
            Log.i("drag-view", next.f773b + " order: " + next.f775d);
        }
        m838W(m832P);
        this.f748j.m845b();
        this.f748j.notifyDataSetChanged();
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: j */
    public void mo815j() {
        super.mo815j();
        m833R();
        this.f750l.m562e(10);
    }

    @Override // p000.ld
    /* renamed from: m */
    public void mo842m() {
        m835T();
        zh.m3761K().n0(this.f749k);
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: n */
    public void mo818n() {
        super.mo818n();
        this.f750l.requestFocus();
        this.f738a.m677w();
        m839X();
        this.f738a.r0().postDelayed(new RunnableC0192g(), 200L);
        if (this.f752n) {
            this.f748j.m845b();
            this.f748j.notifyDataSetChanged();
        }
        int i = this.f745h;
        if (i == 16 || i == 4 || i == 2 || i == 64 || i == 1) {
            return;
        }
        this.f738a.m675u();
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.ld
    public void onConfigurationChanged(Configuration configuration) {
        int i = configuration.orientation;
        m831O(this.f749k.findViewById(R.id.home_view_container));
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        Log.i("test-case", "Call Grid view onItemClick");
        if (this.f750l.getState() == 10) {
            C0194i c0194i = this.f751m.get(i);
            if (TextUtils.isEmpty(c0194i.f772a)) {
                return;
            }
            String m1474a = he.m1471k().m1474a(c0194i.f772a);
            int i2 = c0194i.f774c;
            if (i2 == 0) {
                i2 = this.f745h;
            }
            if (c0194i.f772a.indexOf("x:add-qa") >= 0) {
                this.f752n = true;
            }
            if ((m1474a.indexOf("m.baidu.com") >= 0 || m1474a.indexOf("3g.baidu.com") >= 0 || m1474a.indexOf("wap.baidu.com") >= 0) && m1474a.indexOf("word=") < 0 && m1474a.indexOf("#") < 0 && m1474a.indexOf("from") > 0) {
                m1474a = rd.m2851M().m2865D(m1474a);
            }
            this.f738a.g1(m1474a, null, i2, true);
            hb.m1460g().mo1463c("quick_access_click", "title", c0194i.f773b);
        }
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.ld
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || this.f750l.getState() == 10) {
            return false;
        }
        this.f750l.m562e(10);
        return true;
    }

    @Override // p000.mb
    /* renamed from: p */
    public void mo843p(String str, SharedPreferences.Editor editor) {
    }

    @Override // com.mmbox.widget.DragableGridView.InterfaceC0099c
    /* renamed from: q */
    public void mo575q(int i, int i2) {
        Log.i("drag-view", "onStateChange: last:" + i + " new:" + i2);
        if (i == 10 || i2 == 10) {
            m833R();
        }
        if (i2 != 10) {
            this.f738a.v0().m769O(true);
        } else if (rd.m2851M().m2866E() != 4096) {
            this.f738a.v0().m769O(false);
            ContentValues contentValues = new ContentValues();
            contentValues.put("item_order", (Integer) (-1));
            this.f738a.getContentResolver().update(BrowserProvider.f888g, contentValues, "item_type = ?", new String[]{"3"});
        }
        this.f748j.notifyDataSetChanged();
        this.f750l.m567j();
    }

    @Override // com.mmbox.xbrowser.controllers.AbsBrowserController, p000.mb
    /* renamed from: u */
    public void mo823u() {
        super.mo823u();
        m833R();
    }

    @Override // com.mmbox.widget.DragableGridView.InterfaceC0099c
    /* renamed from: v */
    public void mo576v(View view) {
        C0194i c0194i;
        if (view != null) {
            float f = this.f758t;
            if (f != -1.0f && f < this.f756r.getHeight() && (c0194i = (C0194i) view.getTag()) != null) {
                this.f738a.L0(c0194i.f772a, c0194i.f773b, c0194i.f774c);
            }
        }
        this.f758t = -1.0f;
    }

    @Override // com.mmbox.widget.DragableGridView.InterfaceC0099c
    /* renamed from: z */
    public void mo577z(float f, float f2) {
        this.f758t = f2;
    }
}
