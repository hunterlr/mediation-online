import request from '@/utils/request'

// 查询调查笔录列表
export function listInvestrecord(query) {
    return request({
        url: '/biz/investrecord/list',
        method: 'get',
        params: query
    })
}

// 查询调查笔录详细
export function getInvestrecord(id) {
    return request({
        url: '/biz/investrecord/' + id,
        method: 'get'
    })
}

// 新增调查笔录
export function addInvestrecord(data) {
    return request({
        url: '/biz/investrecord',
        method: 'post',
        data: data
    })
}

// 修改调查笔录
export function updateInvestrecord(data) {
    return request({
        url: '/biz/investrecord',
        method: 'put',
        data: data
    })
}

// 删除调查笔录
export function delInvestrecord(id) {
    return request({
        url: '/biz/investrecord/' + id,
        method: 'delete'
    })
}

// 查询调查笔录签名集合
export function getSignList(id) {
    return request({
        url: '/biz/investrecord/sign/list/' + id,
        method: 'get'
    })
}