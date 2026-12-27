const {app,BrowserWindow,protocol,net}=require('electron');
const path=require('path'); const {pathToFileURL}=require('url');
protocol.registerSchemesAsPrivileged([{scheme:'lucky',privileges:{standard:true,secure:true,supportFetchAPI:true,corsEnabled:true}}]);
app.whenReady().then(()=>{
 protocol.handle('lucky',req=>{const u=new URL(req.url); let p=decodeURIComponent(u.pathname); if(p==='/')p='/index.html'; const base=path.join(__dirname,'game'); const file=path.resolve(base,'.'+p); if(!file.startsWith(base+path.sep))return new Response('Forbidden',{status:403}); return net.fetch(pathToFileURL(file).toString());});
 const w=new BrowserWindow({width:1280,height:800,webPreferences:{contextIsolation:true,nodeIntegration:false}}); w.loadURL('lucky://game/index.html');
});
app.on('window-all-closed',()=>app.quit());
