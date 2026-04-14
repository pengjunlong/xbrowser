package com.mmbox.xbrowser.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.util.Log;
import p000.de;
import p000.th;
import p000.uh;

/* loaded from: classes.dex */
public class BrowserProvider extends ContentProvider {

    /* renamed from: b */
    public static String f883b;

    /* renamed from: c */
    public static Uri f884c;

    /* renamed from: d */
    public static Uri f885d;

    /* renamed from: e */
    public static Uri f886e;

    /* renamed from: f */
    public static Uri f887f;

    /* renamed from: g */
    public static Uri f888g;

    /* renamed from: h */
    public static Uri f889h;

    /* renamed from: i */
    public static Uri f890i;

    /* renamed from: j */
    public static Uri f891j;

    /* renamed from: k */
    public static Uri f892k;

    /* renamed from: l */
    public static UriMatcher f893l;

    /* renamed from: a */
    public SQLiteOpenHelper f894a;

    /* renamed from: a */
    public final long m875a(String str, int i, SQLiteDatabase sQLiteDatabase) {
        Cursor query = sQLiteDatabase.query("host_list", th.f3093h, "host= ? AND host_type= ?", new String[]{str, i + ""}, null, null, null);
        if (query == null) {
            return -1L;
        }
        try {
            if (query.moveToFirst()) {
                return query.getLong(query.getColumnIndexOrThrow("_id"));
            }
            return -1L;
        } finally {
            query.close();
        }
    }

    /* renamed from: b */
    public final void m876b() {
        f883b = getContext().getPackageName();
        f884c = Uri.parse("content://" + f883b + "/history");
        f885d = Uri.parse("content://" + f883b + "/bookmark");
        f886e = Uri.parse("content://" + f883b + "/download");
        f887f = Uri.parse("content://" + f883b + "/readlater");
        f888g = Uri.parse("content://" + f883b + "/quick_access");
        f889h = Uri.parse("content://" + f883b + "/lanucher");
        f890i = Uri.parse("content://" + f883b + "/ad_block_rule");
        f891j = Uri.parse("content://" + f883b + "/host_list");
        StringBuilder sb = new StringBuilder();
        sb.append("content://");
        sb.append(f883b);
        sb.append("/history_host_group");
        f892k = Uri.parse(sb.toString());
        Uri.parse("content://" + f883b + "/ad_block_group");
        UriMatcher uriMatcher = new UriMatcher(-1);
        f893l = uriMatcher;
        uriMatcher.addURI(f883b, "history", 0);
        f893l.addURI(f883b, "history_host_group", 5);
        f893l.addURI(f883b, "bookmark", 1);
        f893l.addURI(f883b, "download", 2);
        f893l.addURI(f883b, "readlater", 3);
        f893l.addURI(f883b, "quick_access", 4);
        f893l.addURI(f883b, "lanucher", 6);
        f893l.addURI(f883b, "ad_block_rule", 7);
        f893l.addURI(f883b, "host_list", 8);
        f893l.addURI(f883b, "ad_block_group", 9);
    }

    /* renamed from: c */
    public final long m877c(String str, SQLiteDatabase sQLiteDatabase) {
        Cursor query = sQLiteDatabase.query("lanucher", th.f3091f, "package_name= ?", new String[]{str}, null, null, null);
        if (query == null) {
            return -1L;
        }
        try {
            if (query.moveToFirst()) {
                return query.getLong(query.getColumnIndexOrThrow("_id"));
            }
            return -1L;
        } finally {
            query.close();
        }
    }

    /* renamed from: d */
    public final long m878d(String str, SQLiteDatabase sQLiteDatabase) {
        Cursor query = sQLiteDatabase.query("ad_block_rule", th.f3092g, "rule_hash= ?", new String[]{str}, null, null, null);
        if (query == null) {
            return -1L;
        }
        try {
            if (!query.moveToFirst()) {
                return -1L;
            }
            long j = query.getLong(query.getColumnIndexOrThrow("_id"));
            ContentValues contentValues = new ContentValues();
            contentValues.put("hit_times", Integer.valueOf(query.getInt(query.getColumnIndexOrThrow("hit_times")) + 1));
            sQLiteDatabase.update("ad_block_rule", contentValues, "_id=" + j, null);
            return j;
        } finally {
            query.close();
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        String str2;
        SQLiteDatabase writableDatabase = this.f894a.getWritableDatabase();
        switch (f893l.match(uri)) {
            case 0:
                str2 = "history";
                break;
            case 1:
                str2 = "bookmark";
                break;
            case 2:
                str2 = "download";
                break;
            case 3:
                str2 = "readlater";
                break;
            case 4:
                str2 = "quick_access";
                break;
            case 5:
            default:
                throw new IllegalArgumentException("Unsupported URI: " + uri);
            case de.LinePageIndicator_unselectedColor /* 6 */:
                str2 = "lanucher";
                break;
            case 7:
                str2 = "ad_block_rule";
                break;
            case 8:
                str2 = "host_list";
                break;
        }
        return writableDatabase.delete(str2, str, strArr);
    }

    /* renamed from: e */
    public final long m879e(String str, String str2, String str3, SQLiteDatabase sQLiteDatabase) {
        Cursor query = sQLiteDatabase.query("bookmark", th.f3087b, "url= ?", new String[]{str2}, null, null, null);
        if (query == null) {
            return -1L;
        }
        try {
            if (!query.moveToFirst()) {
                return -1L;
            }
            long j = query.getLong(query.getColumnIndexOrThrow("_id"));
            ContentValues contentValues = new ContentValues();
            contentValues.put("visits", Integer.valueOf(query.getInt(query.getColumnIndexOrThrow("visits")) + 1));
            contentValues.put("last_visit", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("title", str);
            contentValues.put("parent", str3);
            sQLiteDatabase.update("bookmark", contentValues, "_id=" + j, null);
            return j;
        } finally {
            query.close();
        }
    }

    /* renamed from: f */
    public final long m880f(String str, SQLiteDatabase sQLiteDatabase) {
        Cursor query = sQLiteDatabase.query("history", th.f3086a, "url= ?", new String[]{str}, null, null, null);
        if (query == null) {
            return -1L;
        }
        try {
            if (!query.moveToFirst()) {
                return -1L;
            }
            long j = query.getLong(query.getColumnIndexOrThrow("_id"));
            ContentValues contentValues = new ContentValues();
            contentValues.put("visits", Integer.valueOf(query.getInt(query.getColumnIndexOrThrow("visits")) + 1));
            contentValues.put("last_visit", Long.valueOf(System.currentTimeMillis()));
            sQLiteDatabase.update("history", contentValues, "_id=" + j, null);
            return j;
        } finally {
            query.close();
        }
    }

    /* renamed from: g */
    public final long m881g(String str, SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
        Cursor query = sQLiteDatabase.query("quick_access", th.f3090e, "url= ?", new String[]{str}, null, null, null);
        if (query == null) {
            return -1L;
        }
        try {
            if (!query.moveToFirst()) {
                return -1L;
            }
            long j = query.getLong(query.getColumnIndexOrThrow("_id"));
            sQLiteDatabase.update("quick_access", contentValues, "_id=" + j, null);
            return j;
        } finally {
            query.close();
        }
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        throw new IllegalArgumentException("getType method not implements yet");
    }

    /* renamed from: h */
    public final long m882h(String str, SQLiteDatabase sQLiteDatabase) {
        Cursor query = sQLiteDatabase.query("readlater", th.f3089d, "url= ?", new String[]{str}, null, null, null);
        if (query == null) {
            return -1L;
        }
        try {
            if (!query.moveToFirst()) {
                return -1L;
            }
            long j = query.getLong(query.getColumnIndexOrThrow("_id"));
            ContentValues contentValues = new ContentValues();
            contentValues.put("create_at", Long.valueOf(System.currentTimeMillis()));
            sQLiteDatabase.update("readlater", contentValues, "_id=" + j, null);
            return j;
        } finally {
            query.close();
        }
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        long m880f;
        StringBuilder sb;
        Uri uri2;
        String str;
        long m877c;
        Uri uri3;
        SQLiteDatabase writableDatabase = this.f894a.getWritableDatabase();
        switch (f893l.match(uri)) {
            case 0:
                m880f = m880f(contentValues.getAsString("url"), writableDatabase);
                if (m880f < 0) {
                    m880f = writableDatabase.insert("history", null, contentValues);
                    getContext().getContentResolver().notifyChange(uri, null);
                }
                sb = new StringBuilder();
                uri2 = f884c;
                sb.append(uri2);
                sb.append("/");
                sb.append(m880f);
                str = sb.toString();
                return Uri.parse(str);
            case 1:
                m880f = m879e(contentValues.getAsString("title"), contentValues.getAsString("url"), contentValues.getAsString("parent"), writableDatabase);
                if (m880f < 0) {
                    m880f = writableDatabase.insert("bookmark", null, contentValues);
                    getContext().getContentResolver().notifyChange(uri, null);
                }
                sb = new StringBuilder();
                uri2 = f885d;
                sb.append(uri2);
                sb.append("/");
                sb.append(m880f);
                str = sb.toString();
                return Uri.parse(str);
            case 2:
                str = f886e + "/" + writableDatabase.insert("download", null, contentValues);
                return Uri.parse(str);
            case 3:
                m880f = m882h(contentValues.getAsString("url"), writableDatabase);
                if (m880f < 0) {
                    m880f = writableDatabase.insert("readlater", null, contentValues);
                }
                sb = new StringBuilder();
                uri2 = f887f;
                sb.append(uri2);
                sb.append("/");
                sb.append(m880f);
                str = sb.toString();
                return Uri.parse(str);
            case 4:
                m880f = m881g(contentValues.getAsString("url"), writableDatabase, contentValues);
                if (m880f < 0) {
                    m880f = writableDatabase.insert("quick_access", null, contentValues);
                }
                sb = new StringBuilder();
                uri2 = f888g;
                sb.append(uri2);
                sb.append("/");
                sb.append(m880f);
                str = sb.toString();
                return Uri.parse(str);
            case 5:
            default:
                throw new IllegalArgumentException("Unsupported URI: " + uri);
            case de.LinePageIndicator_unselectedColor /* 6 */:
                m877c = m877c(contentValues.getAsString("package_name"), writableDatabase);
                if (m877c == -1) {
                    m877c = writableDatabase.insert("lanucher", null, contentValues);
                }
                sb = new StringBuilder();
                uri3 = f889h;
                sb.append(uri3);
                sb.append("/");
                sb.append(m877c);
                str = sb.toString();
                return Uri.parse(str);
            case 7:
                m877c = m878d(contentValues.getAsString("rule_hash"), writableDatabase);
                if (m877c == -1) {
                    m877c = writableDatabase.insert("ad_block_rule", null, contentValues);
                }
                sb = new StringBuilder();
                uri3 = f890i;
                sb.append(uri3);
                sb.append("/");
                sb.append(m877c);
                str = sb.toString();
                return Uri.parse(str);
            case 8:
                m877c = m875a(contentValues.getAsString("host"), contentValues.getAsInteger("host_type").intValue(), writableDatabase);
                if (m877c == -1) {
                    m877c = writableDatabase.insert("host_list", null, contentValues);
                }
                sb = new StringBuilder();
                uri3 = f891j;
                sb.append(uri3);
                sb.append("/");
                sb.append(m877c);
                str = sb.toString();
                return Uri.parse(str);
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        m876b();
        this.f894a = new uh(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String str3;
        String str4;
        String str5;
        String str6;
        SQLiteDatabase writableDatabase = this.f894a.getWritableDatabase();
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        str3 = "5";
        switch (f893l.match(uri)) {
            case 0:
                str4 = "history";
                sQLiteQueryBuilder.setTables(str4);
                str5 = str3;
                Cursor query = sQLiteQueryBuilder.query(writableDatabase, strArr, str, strArr2, null, null, str2, str5);
                Log.i("database", ">> do exctue query:" + str);
                return query;
            case 1:
                str3 = (str2 == null || str2.indexOf("last_visit") < 0) ? "2000" : "5";
                str4 = "bookmark";
                sQLiteQueryBuilder.setTables(str4);
                str5 = str3;
                Cursor query2 = sQLiteQueryBuilder.query(writableDatabase, strArr, str, strArr2, null, null, str2, str5);
                Log.i("database", ">> do exctue query:" + str);
                return query2;
            case 2:
                str6 = "download";
                sQLiteQueryBuilder.setTables(str6);
                str5 = "2000";
                Cursor query22 = sQLiteQueryBuilder.query(writableDatabase, strArr, str, strArr2, null, null, str2, str5);
                Log.i("database", ">> do exctue query:" + str);
                return query22;
            case 3:
                str6 = "readlater";
                sQLiteQueryBuilder.setTables(str6);
                str5 = "2000";
                Cursor query222 = sQLiteQueryBuilder.query(writableDatabase, strArr, str, strArr2, null, null, str2, str5);
                Log.i("database", ">> do exctue query:" + str);
                return query222;
            case 4:
                str6 = "quick_access";
                sQLiteQueryBuilder.setTables(str6);
                str5 = "2000";
                Cursor query2222 = sQLiteQueryBuilder.query(writableDatabase, strArr, str, strArr2, null, null, str2, str5);
                Log.i("database", ">> do exctue query:" + str);
                return query2222;
            case 5:
                return writableDatabase.rawQuery("SELECT COUNT(host) as maxhost,host FROM  history GROUP BY host ORDER BY maxhost DESC", null);
            case de.LinePageIndicator_unselectedColor /* 6 */:
                str6 = "lanucher";
                sQLiteQueryBuilder.setTables(str6);
                str5 = "2000";
                Cursor query22222 = sQLiteQueryBuilder.query(writableDatabase, strArr, str, strArr2, null, null, str2, str5);
                Log.i("database", ">> do exctue query:" + str);
                return query22222;
            case 7:
                str6 = "ad_block_rule";
                sQLiteQueryBuilder.setTables(str6);
                str5 = "2000";
                Cursor query222222 = sQLiteQueryBuilder.query(writableDatabase, strArr, str, strArr2, null, null, str2, str5);
                Log.i("database", ">> do exctue query:" + str);
                return query222222;
            case 8:
                str6 = "host_list";
                sQLiteQueryBuilder.setTables(str6);
                str5 = "2000";
                Cursor query2222222 = sQLiteQueryBuilder.query(writableDatabase, strArr, str, strArr2, null, null, str2, str5);
                Log.i("database", ">> do exctue query:" + str);
                return query2222222;
            case 9:
                return writableDatabase.rawQuery("SELECT SUM(hit_times) as hit_count ,rule_type FROM  ad_block_rule GROUP BY rule_type", null);
            default:
                throw new IllegalArgumentException("Unsupported URI: " + uri);
        }
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        String str2;
        SQLiteDatabase writableDatabase = this.f894a.getWritableDatabase();
        switch (f893l.match(uri)) {
            case 0:
            case 1:
                return 0;
            case 2:
                str2 = "download";
                break;
            case 3:
                str2 = "readlater";
                break;
            case 4:
                str2 = "quick_access";
                break;
            case 5:
            default:
                throw new IllegalArgumentException("Unsupported URI: " + uri);
            case de.LinePageIndicator_unselectedColor /* 6 */:
                str2 = "lanucher";
                break;
            case 7:
                str2 = "ad_block_rule";
                break;
            case 8:
                str2 = "host_list";
                break;
        }
        return writableDatabase.update(str2, contentValues, str, strArr);
    }
}
