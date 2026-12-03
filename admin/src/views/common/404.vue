<template>
  <div class="site-wrapper site-page--not-found nf-404-page">
    <div class="nf-404-shell">
      <div class="nf-404-card">
        <div class="nf-404-visual">
          <span class="nf-404-code">404</span>
          <i class="el-icon-warning-outline nf-404-icon"></i>
        </div>
        <div class="nf-404-body">
          <span class="nf-404-badge">404 未找到</span>
          <h2 class="nf-404-title">页面不存在</h2>
          <p class="nf-404-desc">抱歉！您访问的页面<em>失联</em>啦 ...</p>
          <span class="nf-404-accent"></span>
          <div class="nf-404-actions">
            <el-button @click="$router.go(-1)">返回上一页</el-button>
            <el-button type="primary" class="nf-404-btn-home" @click="$router.push({ name: 'home' })">进入首页</el-button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
  export default {
  }
</script>

<style lang="scss">
  .site-wrapper.site-page--not-found.nf-404-page {
    position: absolute;
    top: 0;
    right: 0;
    bottom: 0;
    left: 0;
    overflow: auto;
    background: var(--nf-page-bg, #f4f6fa);

    .nf-404-shell {
      display: flex;
      align-items: center;
      justify-content: center;
      min-height: 100vh;
      padding: 24px 16px;
      box-sizing: border-box;
    }

    .nf-404-card {
      width: 100%;
      max-width: 480px;
      border-radius: 10px;
      overflow: hidden;
      background: #fff;
      box-shadow: 0 8px 32px rgba(0, 0, 0, 0.08);
      text-align: center;
    }

    .nf-404-visual {
      position: relative;
      padding: 40px 24px 32px;
      background: linear-gradient(145deg, #01c3c5 0%, #019192 100%);
      overflow: hidden;

      &::before {
        content: '';
        position: absolute;
        top: -60px;
        right: -60px;
        width: 200px;
        height: 200px;
        border-radius: 50%;
        background: rgba(255, 255, 255, 0.08);
      }

      &::after {
        content: '';
        position: absolute;
        bottom: -50px;
        left: -50px;
        width: 160px;
        height: 160px;
        border-radius: 50%;
        background: rgba(255, 255, 255, 0.06);
      }
    }

    .nf-404-code {
      position: relative;
      z-index: 1;
      display: block;
      font-size: 96px;
      font-weight: 700;
      line-height: 1;
      letter-spacing: 4px;
      color: #fff;
      text-shadow: 0 4px 16px rgba(0, 0, 0, 0.12);
    }

    .nf-404-icon {
      position: relative;
      z-index: 1;
      display: block;
      margin-top: 12px;
      font-size: 32px;
      color: rgba(255, 255, 255, 0.85);
    }

    .nf-404-body {
      padding: 28px 32px 36px;
    }

    .nf-404-badge {
      display: inline-block;
      padding: 2px 10px;
      font-size: 12px;
      color: var(--nf-brand, #01c3c5);
      background: var(--nf-brand-lite, #e1f8f8);
      border-radius: 6px;
      margin-bottom: 12px;
    }

    .nf-404-title {
      font-size: 20px;
      font-weight: 600;
      color: var(--nf-text-primary, #1a2433);
      margin: 0 0 8px;
      line-height: 1.3;
    }

    .nf-404-desc {
      font-size: 14px;
      line-height: 1.6;
      color: var(--nf-text-secondary, #909399);
      margin: 0 0 16px;

      > em {
        font-style: normal;
        color: var(--nf-brand, #01c3c5);
        font-weight: 500;
      }
    }

    .nf-404-accent {
      display: block;
      width: 40px;
      height: 3px;
      border-radius: 2px;
      background: var(--nf-brand, #01c3c5);
      margin: 0 auto 24px;
    }

    .nf-404-actions {
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 12px;
      flex-wrap: wrap;

      .el-button {
        min-width: 120px;
        height: 40px;
        padding: 0 20px;
        border-radius: 8px;
        font-size: 14px;
      }

      .el-button:not(.el-button--primary) {
        border-color: var(--nf-border, #e8eaed);
        color: var(--nf-text-regular, #303133);

        &:hover,
        &:focus {
          border-color: var(--nf-brand, #01c3c5);
          color: var(--nf-brand, #01c3c5);
          background: var(--nf-brand-lite, #e1f8f8);
        }
      }
    }

    .nf-404-btn-home.el-button--primary {
      background-color: var(--nf-brand, #01c3c5) !important;
      border-color: var(--nf-brand, #01c3c5) !important;
      color: #fff !important;

      &:hover,
      &:focus {
        background-color: var(--nf-brand-deep, #019192) !important;
        border-color: var(--nf-brand-deep, #019192) !important;
        color: #fff !important;
      }
    }
  }

  @media (max-width: 768px) {
    .site-wrapper.site-page--not-found.nf-404-page {
      .nf-404-shell {
        padding: 16px 12px;
      }

      .nf-404-card {
        max-width: 100%;
      }

      .nf-404-visual {
        padding: 32px 20px 24px;
      }

      .nf-404-code {
        font-size: 72px;
      }

      .nf-404-body {
        padding: 24px 20px 28px;
      }

      .nf-404-actions {
        flex-direction: column;

        .el-button {
          width: 100%;
        }
      }
    }
  }
</style>
