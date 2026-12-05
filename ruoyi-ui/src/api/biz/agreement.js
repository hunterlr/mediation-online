import request from '@/utils/request'

// 查询人民调解协议书列表
export function listAgreement(query) {
  return request({
    url: '/biz/agreement/list',
    method: 'get',
    params: query
  })
}

// 查询人民调解协议书详细
export function getAgreement(id) {
  return request({
    url: '/biz/agreement/' + id,
    method: 'get'
  })
}

// 新增人民调解协议书
export function addAgreement(data) {
  return request({
    url: '/biz/agreement',
    method: 'post',
    data: data
  })
}

// 修改人民调解协议书
export function updateAgreement(data) {
  return request({
    url: '/biz/agreement',
    method: 'put',
    data: data
  })
}

// 删除人民调解协议书
export function delAgreement(id) {
  return request({
    url: '/biz/agreement/' + id,
    method: 'delete'
  })
}

// 查询人民调解协议书签名集合
export function getSignList(id) {
    return request({
        url: '/biz/agreement/sign/list/' + id,
        method: 'get'
    })
}
