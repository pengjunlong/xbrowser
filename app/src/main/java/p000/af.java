package p000;

import android.os.Bundle;
import android.provider.Settings;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.SeekBar;
import android.widget.TextView;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class af extends ye {

    /* renamed from: a */
    public BrowserActivity f59a;

    /* renamed from: b */
    public TextView f60b;

    /* renamed from: c */
    public int f61c;

    /* renamed from: d */
    public int f62d;

    /* renamed from: af$a */
    public class C0013a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ SeekBar f63a;

        public C0013a(SeekBar seekBar) {
            this.f63a = seekBar;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            boolean z2;
            SeekBar seekBar;
            int i;
            if (z) {
                z2 = false;
                rd.m2851M().w0("support_adjust_brightness", false);
                rd.m2851M().z0 = false;
                af.this.f59a.m642B(-1);
            } else {
                z2 = true;
                rd.m2851M().z0 = true;
                rd.m2851M().w0("support_adjust_brightness", true);
                if (rd.m2851M().f2841p) {
                    af.this.f59a.m642B(rd.m2851M().B0);
                    seekBar = this.f63a;
                    i = rd.m2851M().B0;
                } else {
                    af.this.f59a.m642B(rd.m2851M().A0);
                    seekBar = this.f63a;
                    i = rd.m2851M().A0;
                }
                seekBar.setProgress(i);
            }
            this.f63a.setEnabled(z2);
        }
    }

    /* renamed from: af$b */
    public class C0014b implements SeekBar.OnSeekBarChangeListener {
        public C0014b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (rd.m2851M().z0) {
                af.this.f59a.m642B(i);
                if (rd.m2851M().f2841p) {
                    rd.m2851M().x0("night_brightness", i);
                    rd.m2851M().B0 = i;
                } else {
                    rd.m2851M().x0("default_brightness", i);
                    rd.m2851M().A0 = i;
                }
                af afVar = af.this;
                afVar.f61c = i;
                afVar.f60b.setText(((int) ((af.this.f61c / 255.0f) * 100.0f)) + "%");
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public af(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f59a = null;
        this.f60b = null;
        this.f59a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        int i;
        setContentView(R.layout.dlg_brightness_seek_bar);
        m88b();
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekbar);
        CheckBox checkBox = (CheckBox) findViewById(R.id.cb_auto);
        if (rd.m2851M().z0) {
            checkBox.setChecked(false);
        } else {
            checkBox.setChecked(true);
            seekBar.setEnabled(false);
        }
        checkBox.setOnCheckedChangeListener(new C0013a(seekBar));
        this.f60b = (TextView) findViewById(R.id.text_progress);
        seekBar.setMax(255);
        try {
            this.f62d = Settings.System.getInt(this.f59a.getContentResolver(), "screen_brightness");
            seekBar.setProgress(this.f61c);
        } catch (Settings.SettingNotFoundException e) {
            this.f62d = 110;
            e.printStackTrace();
        }
        if (rd.m2851M().f2841p) {
            this.f61c = rd.m2851M().B0;
            if (!rd.m2851M().z0) {
                this.f61c = -1;
            } else if (this.f61c == -1) {
                i = 50;
                this.f61c = i;
            }
        } else {
            this.f61c = rd.m2851M().A0;
            if (rd.m2851M().z0 && this.f61c == -1) {
                i = this.f62d;
                this.f61c = i;
            }
        }
        seekBar.setOnSeekBarChangeListener(new C0014b());
        seekBar.setProgress(this.f61c);
        this.f60b.setText(((int) ((this.f61c / 255.0f) * 100.0f)) + "%");
    }

    /* renamed from: b */
    public void m88b() {
        TextView textView = (TextView) findViewById(R.id.text_progress);
        CheckBox checkBox = (CheckBox) findViewById(R.id.cb_auto);
        int i = rd.m2851M().f2841p ? -7829368 : -16777216;
        textView.setTextColor(i);
        checkBox.setTextColor(i);
    }
}
