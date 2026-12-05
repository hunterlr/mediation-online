import request from '@/utils/request'

// 查询模板管理列表
export function listTemplate(query) {
  return request({
    url: '/biz/template/list',
    method: 'get',
    params: query
  })
}

// 查询模板管理详细
export function getTemplate(templateId) {
  return request({
    url: '/biz/template/' + templateId,
    method: 'get'
  })
}

// 新增模板管理
export function addTemplate(data) {
  return request({
    url: '/biz/template',
    method: 'post',
    data: data
  })
}

// 模板状态修改
export function changeTemplateStatus(templateId, templateType, status) {
  const data = {
    templateId,
    templateType,
    status
  }
  return request({
    url: '/biz/template/changeStatus',
    method: 'put',
    params: data
  })
}

// 修改模板管理
export function updateTemplate(data) {
  return request({
    url: '/biz/template',
    method: 'put',
    data: data
  })
}

// 删除模板管理
export function delTemplate(templateId) {
  return request({
    url: '/biz/template/' + templateId,
    method: 'delete'
  })
}
