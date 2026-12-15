package com.example.xiaomi13tgamingbooster

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  window.statusBarColor = android.graphics.Color.rgb(10,15,13)
  window.navigationBarColor = android.graphics.Color.rgb(10,15,13)
  val web = WebView(this)
  web.settings.javaScriptEnabled = true
  web.webViewClient = WebViewClient()
  web.loadDataWithBaseURL(null, page, "text/html", "UTF-8", null)
  setContentView(web)
 }
 private val page = """
<!doctype html><html lang="id"><head><meta name="viewport" content="width=device-width,initial-scale=1,maximum-scale=1,user-scalable=no"><meta charset="utf-8"><style>
*{box-sizing:border-box}body{margin:0;background:#0b0f0e;color:#f2f5f3;font-family:Arial,sans-serif}header{height:62px;display:flex;align-items:center;padding:0 18px;border-bottom:1px solid #222a27}header b{font-size:19px;color:#58dba2}header span{color:#53d6a0;font-size:12px;margin-left:auto}.wrap{padding:22px 18px 100px;max-width:720px;margin:auto}.hero{margin:34px 0 26px}.mark{width:54px;height:54px;border:1px solid #315d4b;border-radius:18px;display:grid;place-items:center;color:#5be0a8;font-size:28px;background:#12221b}.hero h1{font-size:28px;margin:20px 0 8px}.muted{color:#9ba7a1;line-height:1.5}.suggest{display:grid;grid-template-columns:1fr 1fr;gap:10px;margin-top:25px}.chip{border:1px solid #28332e;background:#151c19;border-radius:16px;padding:14px;color:#dce7e1;text-align:left;font-size:13px;min-height:68px}.chat{display:flex;flex-direction:column;gap:12px;margin-top:20px}.msg{padding:14px 16px;border-radius:18px;line-height:1.5;font-size:14px;max-width:88%}.bot{background:#17211c;border:1px solid #28382f;align-self:flex-start}.user{background:#1e5b43;align-self:flex-end}.inputbar{position:fixed;bottom:0;left:0;right:0;padding:12px 14px;background:#0b0f0e}.entry{max-width:720px;margin:auto;display:flex;gap:8px;background:#1a211e;border:1px solid #344139;border-radius:24px;padding:7px 8px 7px 16px}.entry input{flex:1;min-width:0;background:transparent;border:0;outline:0;color:white;font-size:15px}.entry button{width:42px;height:42px;border:0;border-radius:50%;background:#54d69d;color:#082016;font-size:20px}.foot{text-align:center;color:#65716b;font-size:11px;margin-top:24px}
</style></head><body><header><b>✳ XUI</b><span>PREVIEW 0.1</span></header><main class="wrap"><section class="hero"><div class="mark">✳</div><h1>Halo! Selamat datang.</h1><div class="muted">Ruang digital yang sederhana, nyaman, dan fokus.</div><div class="suggest"><button class="chip" onclick="ask('Bantu aku belajar membuat aplikasi Android')">Belajar bikin aplikasi</button><button class="chip" onclick="ask('Berikan tips untuk Xiaomi 13T')">Tips Xiaomi 13T</button><button class="chip" onclick="ask('Buatkan ide proyek sederhana')">Ide proyek baru</button><button class="chip" onclick="ask('Apa saja yang bisa dilakukan XUI?')">Jelajahi XUI</button></div></section><section id="chat" class="chat"></section><div class="foot">XUI DEMO • Belum terhubung ke layanan AI</div></main><div class="inputbar"><div class="entry"><input id="prompt" placeholder="Ketik pesan..." autocomplete="off"><button onclick="send()">➤</button></div></div><script>function add(t,c){let d=document.createElement('div');d.className='msg '+c;d.textContent=t;document.getElementById('chat').appendChild(d)}function send(){let e=document.getElementById('prompt'),t=e.value.trim();if(!t)return;add(t,'user');e.value='';setTimeout(()=>add('Pesanmu tampil di demo XUI. Berikutnya kita bisa belajar menghubungkannya ke backend milikmu.','bot'),250)}function ask(t){document.getElementById('prompt').value=t;send()}document.getElementById('prompt').addEventListener('keydown',e=>{if(e.key==='Enter')send()});</script></body></html>
"""
}