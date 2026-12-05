<template>
    <openvidu :roomid="roomid" :username="username" v-if="showflag"></openvidu>
</template>
<script>
    import OPENVIDU from '@/components/biz/openvidu.vue';
    export default {
        components: {
            'openvidu': OPENVIDU
        },
        data() {
            return {
                roomid:"",
                username:"",
                showflag:false
            };
        },
        mounted () {
            const searchParams = new URLSearchParams(window.location.search);
            this.roomid = searchParams.get('roomid');
            this.username = searchParams.get('username');
            this.showflag = true;
        },
    }
</script>