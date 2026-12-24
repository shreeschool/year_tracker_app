import { copyFile, mkdir, readFile, writeFile } from 'node:fs/promises';
import { dirname, resolve } from 'node:path';
import { fileURLToPath } from 'node:url';

const repoRoot = resolve(dirname(fileURLToPath(import.meta.url)), '..');
const sourceFile = resolve(
	repoRoot,
	'Download My Life Tracker Android Source Code (ZIP)',
	'app',
	'src',
	'main',
	'assets',
	'index.html',
);
const supportDir = resolve(repoRoot, 'pages-support');
const outputDir = resolve(repoRoot, 'site');
const mobileStyles = `
@media (max-width: 640px) {
	main { width: 100%; padding: 10px; }
	.two { grid-template-columns: minmax(0, 1fr); gap: 0; }
	.card { padding: 12px; margin: 10px 0; border-radius: 10px; }
	button, input, textarea, select { min-height: 44px; }
	.day { height: 44px; }
	.flexform input { min-width: 0; }
	#newProject { display: grid; grid-template-columns: minmax(0, 1fr); }
	#newProject input, #newProject button { width: 100%; }
}`;

await mkdir(outputDir, { recursive: true });
let html = await readFile(sourceFile, 'utf8');
if (!html.includes('</style>') || !html.includes('</head>') || !html.includes('</body>')) {
	throw new Error(`Unexpected tracker HTML structure: ${sourceFile}`);
}
html = html.replace('</style>', `${mobileStyles}</style>`);
html = html.replace(
	'</head>',
	'<meta name="theme-color" content="#176b4d"><meta name="apple-mobile-web-app-capable" content="yes"><meta name="apple-mobile-web-app-title" content="Life Tracker"><link rel="manifest" href="./manifest.webmanifest"></head>',
);
html = html.replace(
	'</body>',
	'<script>if("serviceWorker" in navigator){window.addEventListener("load",()=>navigator.serviceWorker.register("./sw.js").catch(()=>{}))}</script></body>',
);
await writeFile(resolve(outputDir, 'index.html'), html);
for (const file of ['manifest.webmanifest', 'sw.js', 'icon.svg']) {
	await copyFile(resolve(supportDir, file), resolve(outputDir, file));
}