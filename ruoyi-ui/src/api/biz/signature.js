import request from '@/utils/request'

// 查询文档签名列表
export function listSignature(query) {
  return request({
    url: '/biz/signature/list',
    method: 'get',
    params: query
  })
}

// 查询文档签名详细
export function getSignature(id) {
  return request({
    url: '/biz/signature/' + id,
    method: 'get'
  })
}

// 新增文档签名
export function addSignature(data) {
  return request({
    url: '/biz/signature',
    method: 'post',
    data: data
  })
}

// 修改文档签名
export function updateSignature(data) {
  return request({
    url: '/biz/signature',
    method: 'put',
    data: data
  })
}

// 删除文档签名
export function delSignature(id) {
  return request({
    url: '/biz/signature/' + id,
    method: 'delete'
  })
}
