<template>
  <div class="site-wrapper site-page--login nf-login-page">
    <div class="nf-login-bg" aria-hidden="true">
      <div class="nf-login-bg__wash"></div>
      <div class="nf-login-bg__mesh"></div>
      <div class="nf-login-bg__orb nf-login-bg__orb--a"></div>
      <div class="nf-login-bg__orb nf-login-bg__orb--b"></div>
      <div class="nf-login-bg__orb nf-login-bg__orb--c"></div>
      <div class="nf-login-bg__grid"></div>
    </div>
    <div class="nf-login-shell">
      <div class="nf-login-card">
        <div class="nf-login-brand">
          <div class="nf-login-brand__inner">
            <img class="nf-login-brand__logo" src="~@/assets/img/avatar.png" alt="logo">
            <h1 class="nf-login-brand__title">{{ entryName }}</h1>
            <p class="nf-login-brand__desc">安全、高效的管理平台<br>助力业务数字化运营</p>
            <ul class="nf-login-brand__features">
              <li><i class="el-icon-circle-check"></i>数据安全加密</li>
              <li><i class="el-icon-circle-check"></i>权限精细管控</li>
              <li><i class="el-icon-circle-check"></i>实时业务监控</li>
            </ul>
          </div>
        </div>
        <div class="nf-login-form-wrap">
          <div class="login-main">
            <div class="login-header">
              <h3 class="login-title">账号登录</h3>
              <p class="login-subtitle">欢迎回来，请登录您的管理账号</p>
              <span class="login-header__accent"></span>
            </div>
            <el-form :model="dataForm" :rules="dataRule" ref="dataForm" @keyup.enter.native="dataFormSubmit()" status-icon>
              <el-form-item prop="userName">
                <el-input v-model="dataForm.userName" placeholder="帐号" prefix-icon="el-icon-user"></el-input>
              </el-form-item>
              <el-form-item prop="password">
                <el-input v-model="dataForm.password" type="password" placeholder="密码" prefix-icon="el-icon-lock"></el-input>
              </el-form-item>
              <el-form-item prop="captcha">
                <el-row :gutter="12">
                  <el-col :span="14">
                    <el-input v-model="dataForm.captcha" placeholder="验证码" prefix-icon="el-icon-picture-outline"></el-input>
                  </el-col>
                  <el-col :span="10" class="login-captcha">
                    <img :src="captchaPath" @click="getCaptcha()" alt="验证码">
                  </el-col>
                </el-row>
              </el-form-item>
              <el-form-item>
                <el-button class="login-btn-submit nf-login-submit" type="primary" @click="dataFormSubmit()">登 录</el-button>
              </el-form-item>
            </el-form>
          </div>
        </div>
      </div>
      <p class="nf-login-footer">© {{ entryName }} · 管理系统</p>
    </div>
  </div>
</template>

<script>
  import { getUUID } from '@/utils'
  import { entryName } from '@/utils/httpRequest'
  export default {
    data () {
      return {
        dataForm: {
          userName: '',
          password: '',
          uuid: '',
          captcha: ''
        },
        dataRule: {
          userName: [
            { required: true, message: '帐号不能为空', trigger: 'blur' }
          ],
          password: [
            { required: true, message: '密码不能为空', trigger: 'blur' }
          ],
          captcha: [
            { required: true, message: '验证码不能为空', trigger: 'blur' }
          ]
        },
        captchaPath: '',
        entryName:'',
      }
    },
    created () {
      this.entryName = entryName
      this.getCaptcha()
    },
    methods: {
      dataFormSubmit () {
        this.$refs['dataForm'].validate((valid) => {
          if (valid) {
            this.$http({
              url: this.$http.adornUrl('sys/login'),
              method: 'post',
              data: this.$http.adornData({
                'username': this.dataForm.userName,
                'password': this.dataForm.password,
                'uuid': this.dataForm.uuid,
                'captcha': this.dataForm.captcha
              })
            }).then(({data}) => {
              if (data && data.code === 0) {
                this.$cookie.set('token', data.token)
                this.$router.replace({ name: 'home' })
              } else {
                this.getCaptcha()
                this.$message.error(data.msg)
              }
            })
          }
        })
      },
      getCaptcha () {
        this.dataForm.uuid = getUUID()
        this.captchaPath = this.$http.adornUrl(`captcha.jpg?uuid=${this.dataForm.uuid}`)
      }
    }
  }
</script>

<style lang="scss">
  .site-wrapper.site-page--login.nf-login-page {
    position: absolute;
    top: 0;
    right: 0;
    bottom: 0;
    left: 0;
    overflow: auto;
    background: #0d4a4c;

    .nf-login-bg {
      position: fixed;
      inset: 0;
      z-index: 0;
      overflow: hidden;
      pointer-events: none;
    }

    .nf-login-bg__wash {
      position: absolute;
      inset: 0;
      background:
        radial-gradient(120% 90% at 12% 18%, rgba(1, 195, 197, 0.55) 0%, transparent 52%),
        radial-gradient(90% 80% at 88% 12%, rgba(56, 189, 168, 0.35) 0%, transparent 48%),
        radial-gradient(100% 100% at 70% 88%, rgba(8, 70, 74, 0.95) 0%, transparent 55%),
        linear-gradient(145deg, #083538 0%, #0f5c5e 46%, #0a4a4c 100%);
      animation: nf-login-wash 18s ease-in-out infinite alternate;
    }

    .nf-login-bg__mesh {
      position: absolute;
      inset: -20%;
      background:
        radial-gradient(circle at 20% 30%, rgba(255, 255, 255, 0.12) 0%, transparent 28%),
        radial-gradient(circle at 78% 22%, rgba(1, 195, 197, 0.28) 0%, transparent 32%),
        radial-gradient(circle at 62% 72%, rgba(180, 245, 240, 0.14) 0%, transparent 36%);
      filter: blur(8px);
      animation: nf-login-mesh 22s ease-in-out infinite alternate;
    }

    .nf-login-bg__orb {
      position: absolute;
      border-radius: 50%;
      filter: blur(2px);
      opacity: 0.55;
    }

    .nf-login-bg__orb--a {
      top: 12%;
      left: 8%;
      width: 280px;
      height: 280px;
      background: radial-gradient(circle, rgba(214, 248, 247, 0.45) 0%, rgba(1, 195, 197, 0.1) 55%, transparent 72%);
      animation: nf-login-float-a 14s ease-in-out infinite;
    }

    .nf-login-bg__orb--b {
      right: 6%;
      bottom: 16%;
      width: 360px;
      height: 360px;
      background: radial-gradient(circle, rgba(1, 195, 197, 0.4) 0%, rgba(1, 121, 124, 0.12) 50%, transparent 70%);
      animation: nf-login-float-b 17s ease-in-out infinite;
    }

    .nf-login-bg__orb--c {
      top: 38%;
      left: 42%;
      width: 180px;
      height: 180px;
      background: radial-gradient(circle, rgba(255, 255, 255, 0.2) 0%, transparent 68%);
      animation: nf-login-float-c 12s ease-in-out infinite;
    }

    .nf-login-bg__grid {
      position: absolute;
      inset: 0;
      background-image:
        linear-gradient(rgba(255, 255, 255, 0.045) 1px, transparent 1px),
        linear-gradient(90deg, rgba(255, 255, 255, 0.045) 1px, transparent 1px);
      background-size: 56px 56px;
      mask-image: radial-gradient(ellipse 75% 65% at 50% 45%, #000 20%, transparent 78%);
      opacity: 0.55;
    }

    .nf-login-shell {
      position: relative;
      z-index: 1;
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      min-height: 100vh;
      padding: 24px 16px;
      box-sizing: border-box;
    }

    .nf-login-card {
      display: flex;
      width: 100%;
      max-width: 920px;
      min-height: 520px;
      border-radius: 14px;
      overflow: hidden;
      background: rgba(255, 255, 255, 0.96);
      border: 1px solid rgba(255, 255, 255, 0.35);
      box-shadow:
        0 24px 64px rgba(4, 40, 42, 0.35),
        0 2px 0 rgba(255, 255, 255, 0.2) inset;
      animation: nf-login-rise 0.7s ease-out both;
    }

    .nf-login-brand {
      flex: 1;
      display: flex;
      align-items: center;
      justify-content: center;
      background: linear-gradient(155deg, #01c3c5 0%, #019192 55%, #0a6e70 100%);
      padding: 48px 40px;
      position: relative;
      overflow: hidden;

      &::before {
        content: '';
        position: absolute;
        top: -100px;
        right: -100px;
        width: 360px;
        height: 360px;
        border-radius: 50%;
        background: rgba(255, 255, 255, 0.1);
        animation: nf-login-brand-pulse 10s ease-in-out infinite;
      }

      &::after {
        content: '';
        position: absolute;
        bottom: -80px;
        left: -80px;
        width: 280px;
        height: 280px;
        border-radius: 50%;
        background: rgba(255, 255, 255, 0.07);
      }

      &__inner {
        position: relative;
        z-index: 1;
        text-align: center;
        color: #fff;
        max-width: 320px;
      }

      &__logo {
        width: 72px;
        height: 72px;
        border-radius: 50%;
        margin-bottom: 20px;
        border: 3px solid rgba(255, 255, 255, 0.4);
        object-fit: cover;
        box-shadow: 0 8px 24px rgba(0, 0, 0, 0.18);
      }

      &__title {
        font-size: 26px;
        font-weight: 600;
        margin: 0 0 12px;
        letter-spacing: 0.5px;
        line-height: 1.3;
      }

      &__desc {
        font-size: 14px;
        line-height: 1.8;
        opacity: 0.9;
        margin: 0 0 28px;
      }

      &__features {
        list-style: none;
        margin: 0;
        padding: 0;
        text-align: left;

        li {
          display: flex;
          align-items: center;
          gap: 8px;
          font-size: 13px;
          line-height: 1;
          margin-bottom: 12px;
          opacity: 0.94;

          &:last-child {
            margin-bottom: 0;
          }

          i {
            font-size: 16px;
            color: rgba(255, 255, 255, 0.95);
          }
        }
      }
    }

    .nf-login-form-wrap {
      width: 420px;
      flex-shrink: 0;
      display: flex;
      align-items: center;
      justify-content: center;
      padding: 40px 36px;
      background: linear-gradient(180deg, #ffffff 0%, #f7fbfb 100%);
    }

    .login-main {
      width: 100%;
      max-width: 340px;
      position: static;
      margin: 0;
      padding: 0;
      border-radius: 0;
      background: transparent;
    }

    .login-header {
      margin-bottom: 28px;
    }

    .login-title {
      font-size: 22px;
      font-weight: 600;
      color: var(--nf-text-primary, #1a2433);
      text-align: left;
      margin: 0 0 6px;
    }

    .login-subtitle {
      font-size: 13px;
      color: var(--nf-text-secondary, #909399);
      margin: 0 0 12px;
    }

    .login-header__accent {
      display: block;
      width: 40px;
      height: 3px;
      border-radius: 2px;
      background: var(--nf-brand, #01c3c5);
    }

    .el-form-item {
      margin-bottom: 18px;
    }

    .el-input__inner {
      height: 44px;
      line-height: 44px;
      border-radius: 8px;
      border-color: var(--nf-border, #e8eaed);
      transition: border-color 0.2s, box-shadow 0.2s;

      &:focus {
        border-color: var(--nf-brand, #01c3c5);
        box-shadow: 0 0 0 2px rgba(1, 195, 197, 0.12);
      }
    }

    .el-input__prefix {
      left: 12px;
    }

    .el-input--prefix .el-input__inner {
      padding-left: 38px;
    }

    .login-captcha {
      overflow: hidden;
      height: 44px;

      > img {
        width: 100%;
        height: 44px;
        object-fit: cover;
        border-radius: 8px;
        cursor: pointer;
        border: 1px solid var(--nf-border, #e8eaed);
        transition: border-color 0.2s;

        &:hover {
          border-color: var(--nf-brand, #01c3c5);
        }
      }
    }

    .login-btn-submit {
      width: 100%;
      height: 44px;
      margin-top: 4px;
      font-size: 15px;
      border-radius: 8px;
      letter-spacing: 4px;
      font-weight: 500;
    }

    .nf-login-footer {
      margin: 20px 0 0;
      font-size: 12px;
      color: rgba(214, 248, 247, 0.72);
      text-align: center;
      text-shadow: 0 1px 2px rgba(0, 0, 0, 0.18);
    }
  }

  @keyframes nf-login-wash {
    0% { transform: scale(1) translate(0, 0); }
    100% { transform: scale(1.06) translate(-1.5%, 1%); }
  }

  @keyframes nf-login-mesh {
    0% { transform: translate(0, 0) rotate(0deg); }
    100% { transform: translate(2%, -1.5%) rotate(2deg); }
  }

  @keyframes nf-login-float-a {
    0%, 100% { transform: translate(0, 0); }
    50% { transform: translate(18px, 24px); }
  }

  @keyframes nf-login-float-b {
    0%, 100% { transform: translate(0, 0); }
    50% { transform: translate(-22px, -16px); }
  }

  @keyframes nf-login-float-c {
    0%, 100% { transform: translate(0, 0) scale(1); opacity: 0.45; }
    50% { transform: translate(16px, -20px) scale(1.12); opacity: 0.7; }
  }

  @keyframes nf-login-brand-pulse {
    0%, 100% { transform: scale(1); opacity: 1; }
    50% { transform: scale(1.08); opacity: 0.85; }
  }

  @keyframes nf-login-rise {
    from {
      opacity: 0;
      transform: translateY(18px);
    }
    to {
      opacity: 1;
      transform: translateY(0);
    }
  }

  @media (prefers-reduced-motion: reduce) {
    .site-wrapper.site-page--login.nf-login-page {
      .nf-login-bg__wash,
      .nf-login-bg__mesh,
      .nf-login-bg__orb,
      .nf-login-brand::before,
      .nf-login-card {
        animation: none !important;
      }
    }
  }

  @media (max-width: 768px) {
    .site-wrapper.site-page--login.nf-login-page {
      .nf-login-shell {
        padding: 16px 12px;
        justify-content: flex-start;
        padding-top: 32px;
      }

      .nf-login-card {
        flex-direction: column;
        min-height: auto;
        max-width: 420px;
      }

      .nf-login-brand {
        flex: none;
        padding: 32px 24px;

        &__title {
          font-size: 22px;
        }

        &__features {
          display: none;
        }
      }

      .nf-login-form-wrap {
        width: 100%;
        padding: 28px 24px 32px;
      }

      .nf-login-bg__orb--a,
      .nf-login-bg__orb--c {
        opacity: 0.35;
      }
    }
  }
</style>
