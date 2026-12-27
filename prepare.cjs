const fs=require('fs'); const path=require('path');
const src=path.join(__dirname,'node_modules','three'); const dst=path.join(__dirname,'game','vendor','three');
fs.mkdirSync(path.join(dst,'build'),{recursive:true});
fs.copyFileSync(path.join(src,'build','three.module.js'),path.join(dst,'build','three.module.js'));
fs.cpSync(path.join(src,'examples','jsm'),path.join(dst,'examples','jsm'),{recursive:true});
fs.copyFileSync(path.join(src,'LICENSE'),path.join(dst,'LICENSE'));
