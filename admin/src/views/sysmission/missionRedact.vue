<template>
  <div class="nf-page nf-missionredact-page">
    <div class="nf-page-hero">
      <span class="nf-page-hero__badge">服务 / 修改</span>
      <h2 class="nf-page-hero__title">修改服务</h2>
      <p class="nf-page-hero__desc">编辑服务标题、分类、幸运值、标题图片与服务内容，保存后将在服务列表生效</p>
    </div>

    <div class="nf-filter-card nf-missionredact-toolbar-card">
      <div class="nf-filter-card__head">
        <i class="el-icon-back"></i>页面操作
      </div>
      <div class="nf-missionredact-toolbar">
        <a href="#" class="nf-missionredact-back" @click.prevent="prev">
          <icon-svg name="jiantou" class="nf-missionredact-back__icon"></icon-svg>
          返回列表
        </a>
        <span class="nf-missionredact-toolbar__tip">修改完成后请点击底部保存按钮提交</span>
      </div>
    </div>

    <div class="nf-filter-card nf-missionredact-section">
      <div class="nf-filter-card__head">
        <i class="el-icon-s-order"></i>基础信息
      </div>
      <div class="nf-missionredact-form">
        <div class="nf-missionredact-field">
          <span class="nf-missionredact-field__label">服务标题：</span>
          <el-input v-model="title" class="nf-missionredact-field__input" placeholder="请输入服务标题" autosize></el-input>
        </div>
        <div class="nf-missionredact-field">
          <span class="nf-missionredact-field__label">服务分类：</span>
          <el-select v-model="classifyId" placeholder="请选择服务分类" class="nf-missionredact-field__input">
            <el-option v-for="(item,index) in artiCletypes" :key="item.index" :label="item.classifyName" :value="item.id">
            </el-option>
          </el-select>
        </div>
        <div class="nf-missionredact-field">
          <span class="nf-missionredact-field__label">幸运值：</span>
          <el-input v-model="luckyValue" class="nf-missionredact-field__input" placeholder="请输入幸运值" type="number" autosize></el-input>
        </div>
        <div class="nf-missionredact-field nf-missionredact-field--block">
          <span class="nf-missionredact-field__label">标题图片：</span>
          <div class="nf-missionredact-upload">
            <el-upload
              v-model="titlePicture"
              :class="{hide:hideUpload}"
              :action="$http.adornUrl('alioss/upload')"
              :limit="1"
              :on-success="handleUploadSuccess"
              list-type="picture-card"
              :on-remove="handleRemove"
              :on-change="handleChange"
            >
              <img v-if="titlePicture" :src="titlePicture" class="nf-missionredact-cover-img"/>
              <i v-else class="el-icon-plus"></i>
            </el-upload>
          </div>
        </div>
      </div>
    </div>

    <div class="nf-filter-card nf-missionredact-section">
      <div class="nf-filter-card__head">
        <i class="el-icon-edit-outline"></i>服务内容
      </div>
      <div class="nf-missionredact-editor">
        <textarea id="tinymceId" :value="content" class="tinymce-textarea"/>
      </div>
    </div>

    <div class="nf-filter-card nf-missionredact-footer">
      <el-button size="small" type="primary" icon="el-icon-back" @click="prev">取 消</el-button>
      <el-button size="small" type="primary" icon="el-icon-check" @click="artiReleass">保存修改</el-button>
    </div>
  </div>
</template>

<script>
    import load from './tinymce-components/dynamicLoadScript'
    import toolbar from './tinymce-components/toolbar'
    import plugins from './tinymce-components/plugins'

    const tinymceCDN = 'https://cdn.jsdelivr.net/npm/tinymce-all-in-one@4.9.3/tinymce.min.js'

    export default {
        name: 'Tinymce',
        data() {
            return {
                classifyId: '',
                title: '',
                luckyValue: '',
				titlePicture:'',
				isShow: false,
				hideUpload: false,
				limit:1,
				userId:'',
				id:'',
                hasChange: false,
                hasInit: false,
                tinymceId: 'tinymceId',
                height: 400,
                toolbar: [],
                menubar: 'file edit insert view format table',
                languageTypeList: {
                    'en': 'en',
                    'zh': 'zh_CN'
                },
				artiCletypes: [],
                content: ''
            }
        },
        watch: {
            content(val) {
                if (!this.hasChange && this.hasInit) {
                    this.$nextTick(() => window.tinymce.get(this.tinymceId).setContent(val || ''))
                }
            }
        },
        methods: {
			prev() {
				this.$router.push({ path: '/missionsye' })
			},
			handleChange(file, fileList){
				this.hideUpload = fileList.length >= this.limit;
			},
			handleRemove(file, fileList) {
				this.hideUpload = fileList.length >= this.limit;
			},
			handleUploadSuccess(file,fileList) {
			  this.titlePicture= file.data
			},
			artiReleass(){
				if (this.title == '') {
				    this.$notify({
				        title: '提示',
				        duration: 1800,
				        message: '请输入服务标题',
				        type: 'warning'
				    });
				    return
				}
				if (this.classifyId == '') {
				    this.$notify({
				        title: '提示',
				        duration: 1800,
				        message: '请选择服务分类',
				        type: 'warning'
				    });
				    return
				}
				if (this.luckyValue == '') {
				    this.$notify({
				        title: '提示',
				        duration: 1800,
				        message: '请选择服务幸运值',
				        type: 'warning'
				    });
				    return
				}
				if (this.content == '') {
				    this.$notify({
				        title: '提示',
				        duration: 1800,
				        message: '请选择服务内容',
				        type: 'warning'
				    });
				    return
				}
				let id = this.$route.query.id
				this.$http({
				  url: this.$http.adornUrl('helpTaskPlatform/updateHelpTaskPlatform'),
				  method: 'post',
				  data: this.$http.adornData({
					 'id':id,
				    'title':this.title,
					'state':this.state,
				    'classifyId':this.classifyId,
				    'content':this.content,
				    'luckyValue':this.luckyValue,
				    'titlePicture':this.titlePicture,
					'createTime' : this.createTime
				  })
				}).then(({data}) => {
					this.dialogFormVisible = false
				    this.$message({
				      message: '修改成功',
				      type: 'success',
				      duration: 1500,
				      onClose: () => {
				        this.$router.push({path: '/missionsye'});
				      }
				    })
				})
			},
            init() {
                load(tinymceCDN, (err) => {
                    if (err) {
                        this.$message.error(err.message)
                        return
                    }
                    this.initTinymce()
                })
				let id = this.$route.query.id
				this.$http({
					url: this.$http.adornUrl('helpTaskPlatform/selectHelpTaskPlatformById'),
					method: 'get',
					params: this.$http.adornParams({
						'id':id
					})
				}).then(({data}) => {
					let returnData = data.data;
					this.title = returnData.title
					this.classifyId = returnData.classifyId
					this.title = returnData.title
					this.state = returnData.state
					this.content = returnData.content
					this.titlePicture = returnData.titlePicture
					this.luckyValue = returnData.luckyValue
					this.createTime = returnData.createTime
					if (this.titlePicture) {
						this.hideUpload = true
					}
				})
            },

            initTinymce() {
                const _this = this
                window.tinymce.init({
                    selector: `#${this.tinymceId}`,
                    images_upload_handler: function (blobInfo, success, failure) {
                        var xhr, formData;

                        xhr = new XMLHttpRequest();
                        xhr.withCredentials = false; 
                        xhr.open('POST', $http.adornUrl('alioss/upload'));
                        xhr.onload = function () {
                            var json;

                            if (xhr.status != 200) {
                                failure('HTTP Error: ' + xhr.status);
                                return;
                            }
                            json = xhr.responseText;
                            if (json == "" || json == null) {
                                failure('Invalid JSON: ' + xhr.responseText);
                                return;
                            }
                            success(json);
                        };
                        formData = new FormData();
                        formData.append('file', blobInfo.blob(), blobInfo.filename());
                        xhr.send(formData);
                    },
                    language: this.languageTypeList['zh'],
                    height: this.height,
                    body_class: 'panel-body ',
                    object_resizing: false,
                    toolbar: this.toolbar.length > 0 ? this.toolbar : toolbar,
                    plugins,
                    menubar: this.menubar,
                    end_container_on_empty_block: true,
                    powerpaste_word_import: 'clean',
                    code_dialog_height: 450,
                    code_dialog_width: 1000,
                    advlist_bullet_styles: 'square',
                    advlist_number_styles: 'default',
                    imagetools_cors_hosts: ['www.tinymce.com', 'codepen.io'],
                    default_link_target: '_blank',
                    link_title: false,
                    imagetools_toolbar: 'rotateleft rotateright | flipv fliph | editimage imageoptions',
                    nonbreaking_force_tab: true,
                    init_instance_callback: editor => {
                        if (_this.content) {
                            editor.setContent(_this.content)
                        }
                        _this.hasInit = true
                        editor.on('NodeChange Change KeyUp SetContent', () => {
                            this.hasChange = true
                            this.content = editor.getContent()
                        })
                    },
                    setup(editor) {
                        editor.on('FullscreenStateChanged', (e) => {
                            _this.fullscreen = e.state
                        })
                    }
                })
            },
            destroyTinymce() {
                const tinymce = window.tinymce.get(this.tinymceId)
                if (this.fullscreen) {
                    tinymce.execCommand('mceFullScreen')
                }
                if (tinymce) {
                    tinymce.destroy()
                }
            },
			classifySelect () {
			  this.tableDataLoading = true
			  this.$http({
				url: this.$http.adornUrl('platformClassify/selectClassifyList'),
				method: 'get',
				params: this.$http.adornParams({
				})
			  }).then(({data}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.artiCletypes = returnData
			  })
			},
        },
        mounted() {
            this.init()
			this.classifySelect()
        },
        beforeDestroy() {
            this.destroyTinymce()
        },
        activated() {
            if (window.tinymce) {
                this.initTinymce()
            }
        },
        deactivated() {
            this.destroyTinymce()
        }
    }
</script>

<style scoped>
.nf-missionredact-page {
  overflow-x: hidden;
}

.nf-missionredact-toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 12px;
  padding: 12px 16px;
}

.nf-missionredact-back {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  font-size: 14px;
  color: #01c3c5;
  text-decoration: none;
}

.nf-missionredact-back:hover {
  color: #019192;
}

.nf-missionredact-back__icon {
  width: 1.2em;
  height: 1.2em;
}

.nf-missionredact-toolbar__tip {
  font-size: 13px;
  color: #909399;
}

.nf-missionredact-form {
  padding: 12px 16px 16px;
}

.nf-missionredact-field {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px;
  margin-bottom: 12px;
}

.nf-missionredact-field:last-child {
  margin-bottom: 0;
}

.nf-missionredact-field--block {
  align-items: flex-start;
}

.nf-missionredact-field__label {
  flex-shrink: 0;
  width: 100px;
  font-size: 13px;
  color: #606266;
  text-align: right;
}

.nf-missionredact-field--block .nf-missionredact-field__label {
  padding-top: 8px;
}

.nf-missionredact-field__input {
  flex: 1;
  min-width: 200px;
  max-width: 480px;
}

.nf-missionredact-upload {
  flex: 1;
}

.nf-missionredact-cover-img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  border-radius: 4px;
}

.nf-missionredact-editor {
  padding: 12px 16px 16px;
}

.nf-missionredact-footer {
  display: flex;
  justify-content: center;
  gap: 16px;
  padding: 12px 16px;
}

.tinymce-textarea {
  visibility: hidden;
  z-index: -1;
}

.hide >>> .el-upload--picture-card {
  display: none;
}
</style>
