import request from '@/utils/request'

// 查询合同信息列表
export function listContractInfo(query) {
    return request({
        url: '/contract/contractInfo/list',
        method: 'get',
        params: query
    })
}

// 查询合同信息详细
export function getContractInfo(id) {
    return request({
        url: '/contract/contractInfo/' + id,
        method: 'get'
    })
}

// 新增合同信息
export function addContractInfo(data) {
    return request({
        url: '/contract/contractInfo',
        method: 'post',
        data: data
    })
}

// 修改合同信息
export function updateContractInfo(data) {
    return request({
        url: '/contract/contractInfo',
        method: 'put',
        data: data
    })
}

//审核合同信息
export function auditContractInfo(data) {
    return request({
        url: '/contract/contractInfo/audit',
        method: 'put',
        data: data
    })
}

// 签署合同
export function signContractInfo(data) {
    return request({
        url: '/contract/contractInfo/sign',
        method: 'put',
        data: data
    })
}

// 删除合同信息
export function delContractInfo(id) {
    return request({
        url: '/contract/contractInfo/' + id,
        method: 'delete'
    })
}
