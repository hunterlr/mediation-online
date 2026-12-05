import request from '@/utils/request'

// 查询回访记录列表
export function listVisitrecord(query) {
  return request({
    url: '/biz/visitrecord/list',
    method: 'get',
    params: query
  })
}

// 查询回访记录详细
export function getVisitrecord(id) {
  return request({
    url: '/biz/visitrecord/' + id,
    method: 'get'
  })
}

// 新增回访记录
export function addVisitrecord(data) {
  return request({
    url: '/biz/visitrecord',
    method: 'post',
    data: data
  })
}

// 修改回访记录
export function updateVisitrecord(data) {
  return request({
    url: '/biz/visitrecord',
    method: 'put',
    data: data
  })
}

// 删除回访记录
export function delVisitrecord(id) {
  return request({
    url: '/biz/visitrecord/' + id,
    method: 'delete'
  })
}
