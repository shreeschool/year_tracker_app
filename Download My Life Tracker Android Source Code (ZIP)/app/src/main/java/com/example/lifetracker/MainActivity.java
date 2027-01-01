package com.example.lifetracker;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.ClipData;
import android.net.Uri;
import android.util.Base64;
import android.webkit.*;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Locale;
import androidx.webkit.WebViewAssetLoader;
import androidx.webkit.WebViewClientCompat;

public class MainActivity extends Activity {
  private WebView web;
  private ValueCallback<Uri[]> chooser;
  private byte[] pending;
  protected void onCreate(Bundle state) {
    super.onCreate(state);
    web = new WebView(this); setContentView(web);
    WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
    s.setAllowFileAccess(false); s.setAllowContentAccess(true);
    WebViewAssetLoader loader = new WebViewAssetLoader.Builder().addPathHandler("/assets/",new WebViewAssetLoader.AssetsPathHandler(this)).build();
    web.setWebViewClient(new WebViewClientCompat(){
      @Override public WebResourceResponse shouldInterceptRequest(WebView w, WebResourceRequest r){return loader.shouldInterceptRequest(r.getUrl());}
      @Override public boolean shouldOverrideUrlLoading(WebView w,WebResourceRequest r){return !"appassets.androidplatform.net".equals(r.getUrl().getHost());}
    });
    web.setWebChromeClient(new WebChromeClient(){
      @Override public boolean onShowFileChooser(WebView w,ValueCallback<Uri[]> value,FileChooserParams params){
        if(chooser!=null)chooser.onReceiveValue(null);chooser=value;
        ArrayList<String> mimeTypes=new ArrayList<>();boolean restore=false;
        for(String accepted:params.getAcceptTypes()){
          if(accepted==null)continue;
          for(String type:accepted.split(",")){
            type=type.trim().toLowerCase(Locale.ROOT);
            if(type.startsWith("."))continue;
            if(type.equals("application/json"))restore=true;
            if(type.startsWith("image/")||type.startsWith("audio/")||type.startsWith("video/")||type.equals("application/json"))mimeTypes.add(type);
          }
        }
        Intent i=new Intent(Intent.ACTION_GET_CONTENT);i.setType(restore?"application/json":"*/*");i.addCategory(Intent.CATEGORY_OPENABLE);
        if(!mimeTypes.isEmpty())i.putExtra(Intent.EXTRA_MIME_TYPES,mimeTypes.toArray(new String[0]));
        i.putExtra(Intent.EXTRA_ALLOW_MULTIPLE,params.getMode()==FileChooserParams.MODE_OPEN_MULTIPLE);
        startActivityForResult(Intent.createChooser(i,restore?"Restore a tracker backup":"Select activity media"),11);return true;
      }
    });
    web.addJavascriptInterface(new Object(){
      @JavascriptInterface public void saveFile(String filename,String mime,String content){
        try{byte[] bytes=Base64.decode(content,Base64.DEFAULT);runOnUiThread(()->{
          pending=bytes; Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);
          i.setType(mime);i.putExtra(Intent.EXTRA_TITLE,filename.replace('/','_'));startActivityForResult(i,12);
        });}catch(Exception e){runOnUiThread(()->Toast.makeText(MainActivity.this,"Export error",Toast.LENGTH_SHORT).show());}
      }
    },"AndroidBridge");
    web.loadUrl("https://appassets.androidplatform.net/assets/index.html");
  }
  @Override protected void onActivityResult(int code,int result,Intent data){
    super.onActivityResult(code,result,data);
    if(code==11){if(chooser!=null){
      Uri[] selected=null;
      if(result==RESULT_OK&&data!=null){
        ClipData clips=data.getClipData();
        if(clips!=null){selected=new Uri[clips.getItemCount()];for(int index=0;index<clips.getItemCount();index++)selected[index]=clips.getItemAt(index).getUri();}
        else if(data.getData()!=null)selected=new Uri[]{data.getData()};
      }
      chooser.onReceiveValue(selected);chooser=null;
    }}
    if(code==12){if(result==RESULT_OK&&data!=null&&data.getData()!=null&&pending!=null){
      try(java.io.OutputStream o=getContentResolver().openOutputStream(data.getData())){if(o!=null)o.write(pending);}
      catch(Exception e){Toast.makeText(this,"File save failed",Toast.LENGTH_SHORT).show();}}
      pending=null;
    }
  }
  @Override protected void onDestroy(){web.destroy();super.onDestroy();}
}
