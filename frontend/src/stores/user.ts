import { defineStore } from 'pinia'
import type { LoginVO } from '../service/loginService'

export const useUserStore = defineStore('user', {
    state: () => ({
        token: '',
        name: '',
        id: -1,
        authority: '',
        avatar: '',
    }),
    getters: {
        getName: (state) => state.name,
        getId: (state) => state.id,
        getAuthority: (state) => state.authority,
        getAvatar: (state) => state.avatar,
        getToken: (state) => state.token
    },
    actions: {
        async loginUpdate(data: LoginVO) {
            this.token = data.token
            this.id = data.id
            this.name = data.name
            this.authority = data.authority
            this.avatar = data.avatar
        },
        logoutUpdate() {
            this.token = ''
            this.name = ''
            this.authority = ''
            this.id = -1
            this.avatar = ''
        }
    }
})