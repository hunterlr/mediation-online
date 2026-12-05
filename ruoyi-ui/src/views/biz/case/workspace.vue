<template>
    <el-container class="app-container">
        <el-aside width="800px" class="app-aside">
            <div class="ws-vedio">
                <!-- <iframe :src=url  width="100%" height="100%" scrolling="auto" frameborder="0" allow="microphone;camera;midi;encrypted-media;display-capture;"></iframe> -->

                <openvidu :roomid="roomid" :username="username" v-if="showflag"></openvidu>
            </div>
            <div class="ws-file">
                <el-tabs value="first" type="card">
                    <el-tab-pane label="案件材料区" name="first">
                        <wsf :caseid="caseid" ></wsf>
                    </el-tab-pane>
                  </el-tabs>
            </div>
        </el-aside>
        <el-main class="app-main">
            <document :caseid="caseid"></document>
        </el-main>
    </el-container>
    <!-- <div class="app-container">
        <el-row :gutter="24">
            <el-col :span="12" >
                <el-row :gutter="20">
                    <el-col :span="24" >
                        <div class="ws-video">
                          <iframe :src=url  width="100%" height="800px" scrolling="auto"  frameborder="no" allow="microphone;camera;midi;encrypted-media;display-capture;"></iframe>
                        </div>
                    </el-col>
                    <el-col :span="24" >
                        <div class="ws-file">
                                <wsf :caseid="caseid"></wsf>
                        </div>
                    </el-col>
                </el-row>
            </el-col>
            <el-col :span="12" >
                <div class="ws-document">
                    <document :caseid="caseid"></document>
                </div>
            </el-col>
        </el-row>
    </div> -->
</template>

<script>
    import { getUserProfile } from "@/api/system/user";
    import { getCase } from "@/api/biz/case";
    import WSF from './workspace-files.vue';
    import DOCUMENT from './document';
    import OPENVIDU from '@/components/biz/openvidu.vue' ;

    export default {
        components: {
            'document': DOCUMENT,
            'wsf': WSF,
            'openvidu': OPENVIDU
        },
        data() {
            return {
                caseid: "",
                fitem: {},
                user: {},
                video: "",
                url:"",
                roomid:"",
                username:"",
                showflag:false
            };
        },
        mounted () {
            
        },
        methods: {
            async get(caseid) {
                await getCase(caseid).then(response => {
                    if (response.code == 200) {
                        this.fitem = response.data;                           
                    }
                });
            },
            async getUser() {
                await getUserProfile().then(response => {
                    this.user = response.data;       
                });
            },
            async getAll(){
                const caseid = this.$route.params && this.$route.params.caseid;
                if(caseid){
                    await this.get(caseid);
                }
                await this.getUser();

                
            }
        },
        created() {
            this.caseid = this.$route.params && this.$route.params.caseid;
            this.getAll().then(()=>{
                this.roomid = this.fitem.cno;
                this.username = this.user.userName;
                this.showflag = true;
            });
        }
    };
</script>


<style scoped>
    /* .ws-video,.ws-file,.ws-document{
        border: 1px solid;
        border-style:inset;
    } */

    .app-container {
        padding: 0px !important;
        min-height: calc(100vh - 50px);
    }

    .app-aside {
        background: none !important;
        padding: 0px !important;
        margin: 0px !important;
    }

    .ws-vedio {
        height: 500px;
    }

    .ws-file {
        padding: 10px;
    }

    >>>.el-tabs__content {
        padding: 0px 10px !important;
    }

    >>>.file-item {
        margin: 0px !important;
    }

    >>>.file-name {
        margin-top: 0px !important;
        line-height: 18px !important;
    }
</style>