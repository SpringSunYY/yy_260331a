import request from '@/utils/request'

// 查询合同模板信息列表
export function listContractTemplateInfo(query) {
  return request({
    url: '/contract/contractTemplateInfo/list',
    method: 'get',
    params: query
  })
}

// 查询合同模板信息详细
export function getContractTemplateInfo(id) {
  return request({
    url: '/contract/contractTemplateInfo/' + id,
    method: 'get'
  })
}

// 新增合同模板信息
export function addContractTemplateInfo(data) {
  return request({
    url: '/contract/contractTemplateInfo',
    method: 'post',
    data: data
  })
}

// 修改合同模板信息
export function updateContractTemplateInfo(data) {
  return request({
    url: '/contract/contractTemplateInfo',
    method: 'put',
    data: data
  })
}

// 删除合同模板信息
export function delContractTemplateInfo(id) {
  return request({
    url: '/contract/contractTemplateInfo/' + id,
    method: 'delete'
  })
}
