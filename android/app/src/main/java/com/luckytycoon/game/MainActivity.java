package com.luckytycoon.game;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import java.io.*;
public class MainActivity extends Activity {
 WebView web;
 @Override public void onCreate(Bundle b){super.onCreate(b);
 web=new WebView(this); setContentView(web);
 WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(false); s.setAllowContentAccess(false);
 web.setWebChromeClient(new WebChromeClient());
 web.setWebViewClient(new WebViewClient(){
 @Override public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest r){
 if(!"https".equals(r.getUrl().getScheme())||!"game.local".equals(r.getUrl().getHost()))return null;
 String p=r.getUrl().getPath(); if(p==null||p.equals("/"))p="/index.html";
 if(p.contains(".."))return new WebResourceResponse("text/plain","UTF-8",null);
 try {String mime=p.endsWith(".js")?"application/javascript":p.endsWith(".html")?"text/html":p.endsWith(".css")?"text/css":"application/octet-stream";
 return new WebResourceResponse(mime,"UTF-8",getAssets().open(p.substring(1)));
 }catch(IOException e){return new WebResourceResponse("text/plain","UTF-8",null);}
 }
 @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return !"game.local".equals(r.getUrl().getHost());}
 });
 web.loadUrl("https://game.local/index.html");
 }
 @Override protected void onPause(){super.onPause();web.onPause();}
 @Override protected void onResume(){super.onResume();if(web!=null)web.onResume();}
}
