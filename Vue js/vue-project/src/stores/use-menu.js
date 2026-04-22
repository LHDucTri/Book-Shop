import { defineStore } from 'pinia'

export const useMenu = defineStore('menuId', {
  state: () => ({
      selectedKeys: [],
      openKeys: [],
  }),

  actions: {
    onSelectedKeys(data){
        this.selectedKeys = Array.isArray(data) ? data  : [data];
    },

    onOpenKeys(data){
        this.openKeys= Array.isArray(data) ? data : [data];
    }
  }
})