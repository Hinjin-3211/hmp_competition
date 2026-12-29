import { MessagePlugin } from "tdesign-vue-next"

export const errorMessage = (mes: string): void => {
    MessagePlugin.error(mes)
}