import request from '@/utils/request'

// 查询案件材料列表
export function listFiles(query) {
  return request({
    url: '/biz/files/list',
    method: 'get',
    params: query
  })
}

// 查询案件材料详细
export function getFiles(id) {
  return request({
    url: '/biz/files/' + id,
    method: 'get'
  })
}

// 新增案件材料
export function addFiles(data) {
  return request({
    url: '/biz/files',
    method: 'post',
    data: data
  })
}

// 修改案件材料
export function updateFiles(data) {
  return request({
    url: '/biz/files',
    method: 'put',
    data: data
  })
}

// 删除案件材料
export function delFiles(id) {
  return request({
    url: '/biz/files/' + id,
    method: 'delete'
  })
}

export function filelist(bizCase) {
  const data = bizCase
  return request({url: '/app/file/list', method: 'get',params: data})
}
