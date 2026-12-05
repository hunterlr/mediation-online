import request from '@/utils/request'

// 查询调解申请书列表
export function listMediatebook(query) {
  return request({
    url: '/biz/mediatebook/list',
    method: 'get',
    params: query
  })
}

// 查询调解申请书详细
export function getMediatebook(id) {
  return request({
    url: '/biz/mediatebook/' + id,
    method: 'get'
  })
}

// 新增调解申请书
export function addMediatebook(data) {
  return request({
    url: '/biz/mediatebook',
    method: 'post',
    data: data
  })
}

// 修改调解申请书
export function updateMediatebook(data) {
  return request({
    url: '/biz/mediatebook',
    method: 'put',
    data: data
  })
}

// 删除调解申请书
export function delMediatebook(id) {
  return request({
    url: '/biz/mediatebook/' + id,
    method: 'delete'
  })
}

// 下载调解申请书
export function downMediatebook(data) {
  return request({
    url: '/biz/mediatebook/download',
    method: 'post',
    data: data
  })
}
