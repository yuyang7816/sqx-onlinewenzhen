const gulp = require('gulp');
const $ = require('gulp-load-plugins')();
const path = require('path');
const del = require('del');
const { exec } = require('child_process');

const distPath = path.resolve('./dist');
let version = ''; // 版本号
let versionPath = ''; // 版本号路径
let env = ''; // 运行环境

// 创建版本号(年月日时分)
(function () {
  const d = new Date();
  const yy = d.getFullYear().toString().slice(2);
  const MM = d.getMonth() + 1 >= 10 ? (d.getMonth() + 1) : '0' + (d.getMonth() + 1);
  const DD = d.getDate() >= 10 ? d.getDate() : '0' + d.getDate();
  const h = d.getHours() >= 10 ? d.getHours() : '0' + d.getHours();
  const mm = d.getMinutes() >= 10 ? d.getMinutes() : '0' + d.getMinutes();
  version = yy + MM + DD + h + mm;
  versionPath = distPath + '/' + version;
})();

// 编译
function buildTask(cb) {
  exec('node build/build.js', {
    env: Object.assign({}, process.env, {
      NODE_OPTIONS: '--openssl-legacy-provider'
    }),
    maxBuffer: 1024 * 1024 * 20
  }, (err, stdout, stderr) => {
    if (stdout) process.stdout.write(stdout)
    if (stderr) process.stderr.write(stderr)
    cb(err || null)
  })
}

// 创建版本号目录
function createVersionCatalog() {
  return gulp.src(`${distPath}/static/**/*`)
    .pipe(gulp.dest(`${versionPath}/static/`));
}

// 替换${versionPath}/static/js/manifest.js window.SITE_CONFIG.cdnUrl占位变量
function replaceCdnUrl() {
  return gulp.src(`${versionPath}/static/js/manifest.js`)
    .pipe($.replace(new RegExp(`"${require('./config').build.assetsPublicPath}"`, 'g'), 'window.SITE_CONFIG.cdnUrl + "/"'))
    .pipe(gulp.dest(`${versionPath}/static/js/`));
}

// 修正打包后 CSS 内静态资源相对路径
// webpack 以 assetsPublicPath:'./' 产出 url(static/fonts/...) 这类相对引用,
// 但 CSS 实际被 init.js 从 {version}/static/css/app.css 加载,
// 浏览器会相对 css 目录解析 -> {version}/static/css/static/fonts/... 404.
// 这里把 url(static/ 改写为 url(../, 使其回退到 {version}/static/ 下正确命中 fonts/img 等资源.
function fixCssAssetUrls() {
  return gulp.src(`${versionPath}/static/css/*.css`)
    .pipe($.replace(/url\((['"]?)static\//g, 'url($1../'))
    .pipe(gulp.dest(`${versionPath}/static/css/`));
}

// 替换${versionPath}/static/config/index-${env}.js window.SITE_CONFIG['version']配置变量
function replaceVersion() {
  return gulp.src(`${versionPath}/static/config/index-${env}.js`)
    .pipe($.replace(/window.SITE_CONFIG\['version'\] = '.*'/g, `window.SITE_CONFIG['version'] = '${version}'`))
    .pipe(gulp.dest(`${versionPath}/static/config/`));
}

// 合并${versionPath}/static/config/[index-${env}, init].js 至 ${distPath}/config/index.js
function concatConfig() {
  return gulp.src([`${versionPath}/static/config/index-${env}.js`, `${versionPath}/static/config/init.js`])
    .pipe($.concat('index.js'))
    .pipe(gulp.dest(`${distPath}/config/`));
}

// 清空版本目录
function clean() {
  return del([versionPath]);
}

// 设置环境变量
function setEnv(cb) {
  env = process.env.npm_config_qa ? 'qa' : process.env.npm_config_uat ? 'uat' : 'prod';
  cb();
}

// 最终清理
function cleanFinal() {
  return del([`${distPath}/static`, `${versionPath}/static/config`]);
}

// 默认任务
gulp.task('default', gulp.series(
  clean,
  setEnv,
  buildTask,
  createVersionCatalog,
  gulp.parallel(replaceCdnUrl, replaceVersion, fixCssAssetUrls),
  concatConfig,
  cleanFinal
));
