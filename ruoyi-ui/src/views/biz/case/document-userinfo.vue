<template>
    <div>
        <div v-if="fitem.party1Type != '法人'">
            <div>
                <span style="font-weight: bold;">申请人：</span> {{fitem.party1Name}}，{{fitem.party1Sex}}，{{fitem.party1Birthday}}生，{{fitem.party1Nature}}，{{fitem.party1Edution}}文化，{{fitem.party1Native}}人
            </div>
            <div>
                住{{fitem.party1Address}}，职业：{{fitem.party1Job}}，身份证号码：{{fitem.party1Ctno}}，电话：{{fitem.party1Phone}}。
            </div>
        </div>
        <div v-else>
            <div>
                <span style="font-weight: bold;">申请人：</span>{{fitem.party1Name}}，住所地：{{fitem.party1Address}}，统一社会信用代码：{{fitem.party1Ctno}}。
            </div>
            <div>
                <span style="font-weight: bold;">法定代表人：</span>{{fitem.party1Legal}}。
            </div>
            <div>
                <span style="font-weight: bold;">委托代理人：</span>{{fitem.party1ProxyName}}，{{fitem.party1ProxySex}}，{{fitem.party1ProxyUnit}}公司职工，电话：{{fitem.party1ProxyPhone}}。
            </div>
        </div>
            
        <div v-if="fitem.party2Type != '法人'">
            <div>
                <span style="font-weight: bold;">被申请人：</span>{{fitem.party2Name}}，{{fitem.party2Sex}}，{{fitem.party2Birthday}}生，{{fitem.party2Nature}}，{{fitem.party2Edution}}文化，{{fitem.party2Native}}人
            </div>
            <div>
                住{{fitem.party2Address}}，职业：{{fitem.party2Job}}，身份证号码：{{fitem.party2Ctno}}，电话：{{fitem.party2Phone}}。
            </div>
        </div>
        <div v-else>
            <div>
                <span style="font-weight: bold;">申请人：</span>{{fitem.party2Name}}，住所地：{{fitem.party2Address}}，统一社会信用代码：{{fitem.party2Ctno}}。
            </div>
            <div>
                <span style="font-weight: bold;">法定代表人：</span>{{fitem.party2Legal}}。
            </div>
            <div>
                <span style="font-weight: bold;">委托代理人：</span>{{fitem.party2ProxyName}}，{{fitem.party2ProxySex}}，{{fitem.party2ProxyUnit}}公司职工，电话：{{fitem.party2ProxyPhone}}。
            </div>
        </div>
    </div>
</template>

<script>

    import { getCase } from "@/api/biz/case";

    export default {
        props: ['caseid'],
        data() {
            return {
                fitem: {}
            };
        },
        methods: {
            get(id) {
                getCase(id).then(response => {
                    if (response.code == 200) {
                        this.fitem = response.data
                    }
                });
            },
        },
        created() {
            if(this.caseid) {
                this.get(this.caseid)
            }
        }
    };
</script>