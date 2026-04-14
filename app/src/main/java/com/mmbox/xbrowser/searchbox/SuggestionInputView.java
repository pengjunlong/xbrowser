package com.mmbox.xbrowser.searchbox;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;
import com.mmbox.widget.BrowserMainContainer;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import p000.ke;
import p000.pb;
import p000.rd;
import p000.wh;
import p000.zh;

/* loaded from: classes.dex */
public class SuggestionInputView extends AutoCompleteTextView implements TextView.OnEditorActionListener, AdapterView.OnItemClickListener, wh.InterfaceC0682j {

    /* renamed from: a */
    public InputMethodManager f895a;

    /* renamed from: b */
    public wh f896b;

    /* renamed from: c */
    public InterfaceC0218d f897c;

    /* renamed from: d */
    public Paint f898d;

    /* renamed from: e */
    public Rect f899e;

    /* renamed from: f */
    public String f900f;

    /* renamed from: g */
    public int f901g;

    /* renamed from: h */
    public String f902h;

    /* renamed from: i */
    public String f903i;

    /* renamed from: j */
    public String f904j;

    /* renamed from: k */
    public int f905k;

    /* renamed from: l */
    public int f906l;

    /* renamed from: m */
    public int f907m;

    /* renamed from: n */
    public int f908n;

    /* renamed from: o */
    public boolean f909o;

    /* renamed from: p */
    public boolean f910p;

    /* renamed from: com.mmbox.xbrowser.searchbox.SuggestionInputView$a */
    public class C0215a implements AutoCompleteTextView.OnDismissListener {
        public C0215a() {
        }

        @Override // android.widget.AutoCompleteTextView.OnDismissListener
        public void onDismiss() {
            BrowserMainContainer browserMainContainer = (BrowserMainContainer) BrowserActivity.M0().findViewById(R.id.main_content);
            if (browserMainContainer != null) {
                browserMainContainer.m556a(false);
            }
            SuggestionInputView.this.f910p = false;
            if (zh.m3761K().m3777O()) {
                zh.m3761K().a0();
            }
        }
    }

    /* renamed from: com.mmbox.xbrowser.searchbox.SuggestionInputView$b */
    public class ViewOnKeyListenerC0216b implements View.OnKeyListener {
        public ViewOnKeyListenerC0216b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (TextUtils.isEmpty(SuggestionInputView.this.f904j) || keyEvent.getKeyCode() != 67) {
                return false;
            }
            SuggestionInputView suggestionInputView = SuggestionInputView.this;
            suggestionInputView.f904j = "";
            suggestionInputView.invalidate();
            return true;
        }
    }

    /* renamed from: com.mmbox.xbrowser.searchbox.SuggestionInputView$c */
    public class C0217c implements TextWatcher {
        public C0217c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SuggestionInputView suggestionInputView = SuggestionInputView.this;
            suggestionInputView.f904j = "";
            SuggestionInputView.m884e(suggestionInputView, -9);
            if (SuggestionInputView.this.getHandler() != null && !SuggestionInputView.this.m892j() && SuggestionInputView.this.isFocused()) {
                SuggestionInputView.this.m893k();
            }
            if (SuggestionInputView.this.f897c != null) {
                SuggestionInputView.this.f897c.afterTextChanged(editable);
            }
            SuggestionInputView.m884e(SuggestionInputView.this, -5);
            SuggestionInputView.this.f903i = editable.toString().trim();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Log.i("mysuggest", "call beforeTextChanged char " + ((Object) charSequence) + " count:" + i2 + "start:" + i + "after:" + i3);
            StringBuilder sb = new StringBuilder();
            sb.append("getSelectionStart()");
            sb.append(SuggestionInputView.this.getSelectionStart());
            sb.append("getSelectionEnd() ");
            sb.append(SuggestionInputView.this.getSelectionEnd());
            Log.i("mysuggest", sb.toString());
            if (SuggestionInputView.this.f897c != null) {
                SuggestionInputView.this.f897c.beforeTextChanged(charSequence, i, i2, i3);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Log.i("mysuggest", "call onTextChanged char " + ((Object) charSequence) + " count:" + i3 + "start:" + i + "before:" + i2);
            SuggestionInputView.m885f(SuggestionInputView.this, 1);
            if (i3 == 0) {
                SuggestionInputView.m885f(SuggestionInputView.this, 4);
            }
            if (SuggestionInputView.this.f897c != null) {
                SuggestionInputView.this.f897c.onTextChanged(charSequence, i, i2, i3);
            }
            InputMethodManager unused = SuggestionInputView.this.f895a;
        }
    }

    /* renamed from: com.mmbox.xbrowser.searchbox.SuggestionInputView$d */
    public interface InterfaceC0218d {
        void afterTextChanged(Editable editable);

        void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3);

        /* renamed from: i */
        void mo897i();

        void onTextChanged(CharSequence charSequence, int i, int i2, int i3);

        /* renamed from: q */
        void mo898q(boolean z);

        /* renamed from: v */
        void mo899v(String str);

        /* renamed from: z */
        void mo900z();
    }

    public SuggestionInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f897c = null;
        this.f899e = new Rect();
        this.f900f = "";
        this.f901g = 0;
        this.f902h = null;
        this.f903i = null;
        this.f904j = null;
        this.f905k = 1614001637;
        this.f909o = true;
        this.f910p = false;
        this.f907m = (int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics());
        this.f908n = (int) TypedValue.applyDimension(1, 3.0f, getResources().getDisplayMetrics());
        m895m(context);
    }

    /* renamed from: e */
    public static /* synthetic */ int m884e(SuggestionInputView suggestionInputView, int i) {
        int i2 = i & suggestionInputView.f901g;
        suggestionInputView.f901g = i2;
        return i2;
    }

    /* renamed from: f */
    public static /* synthetic */ int m885f(SuggestionInputView suggestionInputView, int i) {
        int i2 = i | suggestionInputView.f901g;
        suggestionInputView.f901g = i2;
        return i2;
    }

    @Override // p000.wh.InterfaceC0682j
    /* renamed from: a */
    public void mo889a(String str, int i) {
        dismissDropDown();
        if (i != 12) {
            if (this.f897c == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f897c.mo899v(str);
            return;
        }
        m894l();
        View.OnClickListener k0 = BrowserActivity.M0().k0();
        if (k0 instanceof pb) {
            ((pb) k0).mo793d(str);
            BrowserActivity.M0().v0().requestFocus();
        }
    }

    @Override // p000.wh.InterfaceC0682j
    /* renamed from: b */
    public void mo890b(String str) {
        if (!this.f900f.equals(str) && !m892j()) {
            this.f900f = str;
            if (str.startsWith(getText().toString().trim())) {
                m893k();
            }
        }
        Log.i("mysuggest", "found match section:" + str);
    }

    @Override // p000.wh.InterfaceC0682j
    /* renamed from: c */
    public void mo891c(wh.C0683k c0683k) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (isFocused()) {
            super.draw(canvas);
            if (TextUtils.isEmpty(this.f904j)) {
                setCursorVisible(true);
                return;
            }
            setCursorVisible(false);
            Rect clipBounds = canvas.getClipBounds();
            this.f898d.setTextSize(getTextSize());
            float measureText = this.f898d.measureText(this.f903i);
            canvas.save();
            canvas.clipRect(clipBounds);
            Paint paint = this.f898d;
            String str = this.f904j;
            paint.getTextBounds(str, 0, str.length(), this.f899e);
            Rect rect = this.f899e;
            float f = rect.left + measureText;
            Paint paint2 = this.f898d;
            String str2 = this.f900f;
            paint2.getTextBounds(str2, 0, str2.length(), this.f899e);
            Rect rect2 = this.f899e;
            rect2.left = (int) f;
            rect2.right = (int) (rect.right + measureText);
            rect2.top += getBaseline() - this.f908n;
            this.f899e.bottom += getBaseline() + this.f908n;
            this.f898d.setColor(this.f905k);
            canvas.drawRect(this.f899e, this.f898d);
            this.f898d.setColor(getCurrentTextColor());
            canvas.drawText(this.f904j, measureText, getBaseline(), this.f898d);
        } else {
            if (TextUtils.isEmpty(this.f902h)) {
                super.draw(canvas);
                return;
            }
            this.f898d.setTextSize(getTextSize());
            Paint paint3 = this.f898d;
            int i = this.f906l;
            if (i == 0) {
                i = getCurrentTextColor();
            }
            paint3.setColor(i);
            Rect clipBounds2 = canvas.getClipBounds();
            clipBounds2.right -= this.f907m;
            canvas.save();
            canvas.clipRect(clipBounds2);
            canvas.drawText(this.f902h, 0.0f, getBaseline(), this.f898d);
        }
        canvas.restore();
    }

    @Override // android.widget.AutoCompleteTextView
    public wh getAdapter() {
        return this.f896b;
    }

    public String getFinalText() {
        if (TextUtils.isEmpty(this.f904j)) {
            return getText().toString().trim();
        }
        return getText().toString().trim() + this.f904j;
    }

    public String getTitleText() {
        return this.f902h;
    }

    /* renamed from: j */
    public final boolean m892j() {
        return (this.f901g & 4) == 4;
    }

    /* renamed from: k */
    public final void m893k() {
        String trim = getText().toString().trim();
        int length = trim.length();
        int length2 = this.f900f.length();
        if (!this.f900f.startsWith(trim) || length <= 0 || length2 <= length) {
            this.f904j = "";
            return;
        }
        this.f904j = this.f900f.substring(length);
        InterfaceC0218d interfaceC0218d = this.f897c;
        if (interfaceC0218d != null) {
            interfaceC0218d.mo900z();
        }
    }

    /* renamed from: l */
    public void m894l() {
        this.f895a.hideSoftInputFromWindow(BrowserActivity.M0().getWindow().getDecorView().getWindowToken(), 0);
    }

    /* renamed from: m */
    public final void m895m(Context context) {
        this.f895a = (InputMethodManager) context.getSystemService("input_method");
        setOnEditorActionListener(this);
        wh whVar = new wh(context, this);
        this.f896b = whVar;
        setAdapter(whVar);
        setFocusable(true);
        setSelectAllOnFocus(true);
        onConfigurationChanged(context.getResources().getConfiguration());
        setThreshold(1);
        setOnItemClickListener(this);
        if (Build.VERSION.SDK_INT >= 17) {
            setOnDismissListener(new C0215a());
        }
        setOnKeyListener(new ViewOnKeyListenerC0216b());
        setInputType(524289);
        addTextChangedListener(new C0217c());
        Paint paint = new Paint();
        this.f898d = paint;
        paint.setColor(-256);
        this.f898d.setAntiAlias(true);
        this.f898d.setStrokeWidth(3.0f);
    }

    /* renamed from: n */
    public void m896n(CharSequence charSequence) {
        this.f909o = false;
        setText(charSequence);
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6 && i != 2 && i != 4) {
            return false;
        }
        mo889a(getFinalText(), 0);
        return true;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        InterfaceC0218d interfaceC0218d = this.f897c;
        if (interfaceC0218d != null) {
            interfaceC0218d.mo898q(z);
        }
        if (z) {
            this.f895a.showSoftInput(this, 0);
            this.f909o = true;
            if (getEditableText() == null || getEditableText().length() <= 0) {
                this.f896b.m3437H();
            } else {
                setSelection(0, getEditableText().length());
                performFiltering("", 0);
            }
            showDropDown();
        } else {
            setSelection(0, 0);
            setTitleText(this.f902h);
            getAdapter().m3453w();
            this.f904j = null;
            m894l();
        }
        Log.i("test", "edit on focus change:" + z);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        wh.C0681i item = this.f896b.getItem(i);
        if (item.f3395c == 6) {
            ke.m1913h().m1919j(item.f3393a);
            return;
        }
        String m3421G = wh.m3421G(item);
        if (m3421G != null) {
            mo889a(m3421G, item.f3395c);
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0 || i != 66) {
            return super.onKeyDown(i, keyEvent);
        }
        mo889a(getFinalText(), 0);
        return true;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 1 && this.f897c != null) {
            this.f895a.hideSoftInputFromWindow(getWindowToken(), 0);
            this.f897c.mo897i();
        }
        return super.onKeyPreIme(i, keyEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && isFocused() && !TextUtils.isEmpty(this.f904j)) {
            setText(getFinalText());
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.AutoCompleteTextView
    public void performFiltering(CharSequence charSequence, int i) {
        if (i == 67) {
            this.f901g |= 4;
        }
        if ((this.f901g & 8) != 8 && isFocused() && this.f909o) {
            Log.i("mysuggest", "###  do perform......");
            super.performFiltering(charSequence, i);
        }
    }

    public void setListener(InterfaceC0218d interfaceC0218d) {
        this.f897c = interfaceC0218d;
    }

    public void setSuggestTextColor(int i) {
        this.f905k = i;
    }

    public void setTitleText(String str) {
        this.f902h = str;
        invalidate();
    }

    public void setTitleTextColor(int i) {
        this.f906l = i;
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                BrowserMainContainer browserMainContainer = (BrowserMainContainer) BrowserActivity.M0().findViewById(R.id.main_content);
                if (browserMainContainer != null) {
                    if (rd.m2851M().f2841p) {
                        browserMainContainer.m557b(true, -16777216);
                    } else {
                        browserMainContainer.m557b(true, -1);
                    }
                }
                if (zh.m3761K().m3777O() && !this.f910p) {
                    this.f910p = true;
                    zh.m3761K().a0();
                }
            }
            super.showDropDown();
        } catch (Exception unused) {
        }
    }
}
