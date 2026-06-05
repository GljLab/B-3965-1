import request from '@/utils/request'

/**
 * 分页查询用户列表
 * @param {Object} params 查询参数
 */
export function getUserList(params) {
    return request.get('/users', { params })
}

/**
 * 获取用户详情
 * @param {Number} id 用户 ID
 */
export function getUserDetail(id) {
    return request.get(`/users/${id}`)
}

/**
 * 更新用户信息
 * @param {Number} id 用户 ID
 * @param {Object} data 用户数据
 */
export function updateUser(id, data) {
    return request.put(`/users/${id}`, data)
}

/**
 * 冻结用户
 * @param {Number} id 用户 ID
 */
export function freezeUser(id) {
    return request.put(`/users/${id}/freeze`)
}

/**
 * 解冻用户
 * @param {Number} id 用户 ID
 */
export function unfreezeUser(id) {
    return request.put(`/users/${id}/unfreeze`)
}

/**
 * 解绑卡
 * @param {Number} id 用户 ID
 */
export function unbindCard(id) {
    return request.put(`/users/${id}/unbind-card`)
}
