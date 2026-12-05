//dialog.js
import Vue from 'vue'

function makeDialog(option) {
    var id =  'dlg_' + new Date().getTime()
    var dom = document.createElement('div')
    document.getElementsByTagName('body')[0].appendChild(dom)
    let tpl =
        '<el-dialog id= '+id+' \
            :close-on-click-modal="false" \
            :custom-class="customClass" \
            :title="title" \
            :visible.sync="show" \
            :before-close="handleClose" \
            @close="close"> \
                <dialogContent @close="closeDialog" v-model="dialogData" v-on:callback="callback"></dialogContent> \
        </el-dialog>'
    return new Vue({
        el: dom,
        data: function () {
            return {
                show: true,
                title: option.title,
                size: option.size || 'medium',
                dialogData: option.data || {}
            };
        },
        template: tpl,
        computed: {
            customClass(){
                return `el-dialog-width-${option.size || "medium"}`
            }
        },
        methods: {
            handleClose(done){
                if (option.beforeClose) {
                    option.beforeClose(done)
                } else {
                    done()
                }
            },
            close(result) {
                let dlg = document.getElementById(id)
                if(dlg){
                    document.body.removeChild(dlg)
                }
            },
            callback(result){
                this.show = false
                option.callback && option.callback(result)
            },
            closeDialog(){
                this.show = false
            }
        },
        components: {
            dialogContent: option.component
        }
    })
}

export default {
    open(options){
        return makeDialog(options)
    }
}
