import request from '@/utils/request'

// 查询民间纠纷受理登记列表
export function listRegistform(query) {
  return request({
    url: '/biz/registform/list',
    method: 'get',
    params: query
  })
}

// 查询民间纠纷受理登记详细
export function getRegistform(id) {
  return request({
    url: '/biz/registform/' + id,
    method: 'get'
  })
}

// 新增民间纠纷受理登记
export function addRegistform(data) {
  return request({
    url: '/biz/registform',
    method: 'post',
    data: data
  })
}

// 修改民间纠纷受理登记
export function updateRegistform(data) {
  return request({
    url: '/biz/registform',
    method: 'put',
    data: data
  })
}

// 删除民间纠纷受理登记
export function delRegistform(id) {
  return request({
    url: '/biz/registform/' + id,
    method: 'delete'
  })
}
