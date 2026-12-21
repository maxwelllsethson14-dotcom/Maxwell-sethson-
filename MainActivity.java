package com.maxwellsethson.shop;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.webkit.*;
public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle b) { super.onCreate(b); web = new WebView(this); setContentView(web); web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true); web.getSettings().setAllowFileAccess(false); web.getSettings().setAllowContentAccess(false); web.setWebViewClient(new WebViewClient(){ @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) { Uri u=r.getUrl(); if ("file".equals(u.getScheme()) && "/android_asset/index.html".equals(u.getPath())) return false; if (r.isForMainFrame()) { String s=u.getScheme(); if ("https".equals(s)||"tel".equals(s)) { try { startActivity(new Intent(Intent.ACTION_VIEW,u)); } catch(Exception ignored) {} } return true; } return false; } }); web.loadUrl("file:///android_asset/index.html"); }
 @Override public void onBackPressed() { if(web.canGoBack()) web.goBack(); else super.onBackPressed(); }
}
