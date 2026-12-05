import request from '@/utils/request'

// 查询司法调解列表
export function listJudicial(query) {
  return request({
    url: '/biz/judicial/list',
    method: 'get',
    params: query
  })
}

// 查询司法调解详细
export function getJudicial(judicialId) {
  return request({
    url: '/biz/judicial/' + judicialId,
    method: 'get'
  })
}

// 新增司法调解
export function addJudicial(data) {
  return request({
    url: '/biz/judicial',
    method: 'post',
    data: data
  })
}

// 修改司法调解
export function updateJudicial(data) {
  return request({
    url: '/biz/judicial',
    method: 'put',
    data: data
  })
}

// 删除司法调解
export function delJudicial(judicialId) {
  return request({
    url: '/biz/judicial/' + judicialId,
    method: 'delete'
  })
}
