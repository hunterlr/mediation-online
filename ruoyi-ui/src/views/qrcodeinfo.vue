<template>
  <div>
    <div v-if="datalist.length > 0">
      <ul v-for="(item,i) in datalist" :key="item.id">
        <li>
          <span >{{i+1}}、</span><span @click="downLoadFile(item)">{{item.name}}.{{item.type}}</span>
        </li>
      </ul>
    </div>
    <div v-else align="center" style="margin-top: 200px" >
         <span >暂无数据</span>
    </div>
  </div>
</template>

<script>
  import { filelist} from '@/api/biz/files'
export default {
  name: "qrcodeinfo",
  data() {
    return {
      datalist:[],
      imgUrl:[],
      usertype:'',
      imgArr: [],
      timer:null,
      id:'',
      baseUrl:''
    }
  },
  created() {
    this.id = this.$route.query.id
    this.baseUrl = this.$route.query.baseUrl
    this.queryfilelist()
    this.timer = setInterval(() => {
      console.log('启动定时器7')
      this.queryfilelist()
    },60000)
  },
  beforeDestroy(){
    console.log('注销定时器7')
    clearInterval(this.timer);
    this.timer = null;
  },
  methods: {
    queryfilelist(){
      const _this = this
      // const fjbaseUrl = "https:/115.182.202.150:1443/prod-api"
      // const fjbaseUrl = "http://192.168.0.100:8080"
      let bizFiles = {}
      if(_this.id){
        bizFiles.caseid = _this.id
        filelist(bizFiles).then(res =>{
          let list = res.data
          list.forEach(function(it,index){
            it.fileurl = _this.baseUrl+it.fileurl
            if(it.type == 'jpg' || it.type == 'png'){
              _this.imgUrl.push(it.fileurl)
            }
          })
          _this.datalist = list
        })
      }
    },
    downLoadFile(file) {
      window.open(file.fileurl)
    },
  }
};
</script>

<style rel="stylesheet/scss" lang="scss">
</style>
