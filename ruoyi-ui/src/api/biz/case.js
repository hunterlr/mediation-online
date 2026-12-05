import request from '@/utils/request'

// 查询案件信息列表
export function listCase(query) {
  return request({
    url: '/biz/case/list',
    method: 'get',
    params: query
  })
}

// 查询案件信息详细
export function getCase(ID) {
  return request({
    url: '/biz/case/' + ID,
    method: 'get'
  })
}

// 新增案件信息
export function addCase(data) {
  return request({
    url: '/biz/case',
    method: 'post',
    data: data
  })
}

// 修改案件信息
export function updateCase(data) {
  return request({
    url: '/biz/case',
    method: 'put',
    data: data
  })
}

// 删除案件信息
export function delCase(ID) {
  return request({
    url: '/biz/case/' + ID,
    method: 'delete'
  })
}
