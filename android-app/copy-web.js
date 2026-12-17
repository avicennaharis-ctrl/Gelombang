// Copies the web app from the repository root into www/ and adds Capacitor's runtime.
const fs = require('fs'), path = require('path');
const root = path.join(__dirname, '..'), www = path.join(__dirname, 'www');
fs.mkdirSync(www, { recursive: true });
for (const f of ['icon-192.png', 'icon-512.png', 'manifest.json']) fs.copyFileSync(path.join(root, f), path.join(www, f));
fs.copyFileSync(require.resolve('@capacitor/core/dist/capacitor.js'), path.join(www, 'capacitor.js'));
let html = fs.readFileSync(path.join(root, 'index.html'), 'utf8');
html = html.replace('</head>', '<script src="capacitor.js"></script>\n</head>');
fs.writeFileSync(path.join(www, 'index.html'), html);
console.log('www siap');
