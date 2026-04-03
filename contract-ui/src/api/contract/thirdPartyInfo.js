import request from '@/utils/request'

// 查询第三方信息列表
export function listThirdPartyInfo(query) {
  return request({
    url: '/contract/thirdPartyInfo/list',
    method: 'get',
    params: query
  })
}

// 查询第三方信息详细
export function getThirdPartyInfo(id) {
  return request({
    url: '/contract/thirdPartyInfo/' + id,
    method: 'get'
  })
}

// 新增第三方信息
export function addThirdPartyInfo(data) {
  return request({
    url: '/contract/thirdPartyInfo',
    method: 'post',
    data: data
  })
}

// 修改第三方信息
export function updateThirdPartyInfo(data) {
  return request({
    url: '/contract/thirdPartyInfo',
    method: 'put',
    data: data
  })
}

// 删除第三方信息
export function delThirdPartyInfo(id) {
  return request({
    url: '/contract/thirdPartyInfo/' + id,
    method: 'delete'
  })
}
