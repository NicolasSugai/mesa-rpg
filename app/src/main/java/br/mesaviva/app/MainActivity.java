package br.mesaviva.app;
import android.app.Activity;import android.os.Bundle;import android.view.*;
import android.webkit.*;
public class MainActivity extends Activity{
 WebView w;
 public void onCreate(Bundle b){super.onCreate(b);
  getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
  w=new WebView(this);WebSettings s=w.getSettings();
  s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setMediaPlaybackRequiresUserGesture(false);
  s.setAllowFileAccess(true);w.setWebViewClient(new WebViewClient());
  w.setWebChromeClient(new WebChromeClient());
  setContentView(w);w.loadUrl("file:///android_asset/index.html?mode=projector");}
 public void onBackPressed(){if(w.canGoBack())w.goBack();else super.onBackPressed();}
}
