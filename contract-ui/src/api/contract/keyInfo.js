import request from '@/utils/request'

// 查询密钥信息列表
export function listKeyInfo(query) {
  return request({
    url: '/contract/keyInfo/list',
    method: 'get',
    params: query
  })
}

// 查询密钥信息详细
export function getKeyInfo(id) {
  return request({
    url: '/contract/keyInfo/' + id,
    method: 'get'
  })
}

// 新增密钥信息
export function addKeyInfo(data) {
  return request({
    url: '/contract/keyInfo',
    method: 'post',
    data: data
  })
}

// 生成密钥信息
export function generateKeyInfo(data) {
  return request({
    url: '/contract/keyInfo/generate',
    method: 'put',
    data: data
  })
}

// 修改密钥信息
export function updateKeyInfo(data) {
  return request({
    url: '/contract/keyInfo',
    method: 'put',
    data: data
  })
}

// 删除密钥信息
export function delKeyInfo(id) {
  return request({
    url: '/contract/keyInfo/' + id,
    method: 'delete'
  })
}
