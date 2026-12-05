import request from '@/utils/request'

// 查询调解笔录列表
export function listMediaterecord(query) {
    return request({
        url: '/biz/mediaterecord/list',
        method: 'get',
        params: query
    })
}

// 查询调解笔录详细
export function getMediaterecord(id) {
    return request({
        url: '/biz/mediaterecord/' + id,
        method: 'get'
    })
}

// 新增调解笔录
export function addMediaterecord(data) {
    return request({
        url: '/biz/mediaterecord',
        method: 'post',
        data: data
    })
}

// 修改调解笔录
export function updateMediaterecord(data) {
    return request({
        url: '/biz/mediaterecord',
        method: 'put',
        data: data
    })
}

// 删除调解笔录
export function delMediaterecord(id) {
    return request({
        url: '/biz/mediaterecord/' + id,
        method: 'delete'
    })
}

// 查询调解笔录当事人签名集合
export function getSignList(id) {
    return request({
        url: '/biz/mediaterecord/sign/list/' + id,
        method: 'get'
    })
}
