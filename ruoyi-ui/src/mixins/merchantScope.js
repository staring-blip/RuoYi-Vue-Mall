import { mapGetters } from "vuex"

/**
 * Merchant-scoped mall pages: hide merchant filters and auto-fill merchantId.
 */
export default {
  computed: {
    ...mapGetters(["isMerchant", "merchantId", "merchantName"])
  },
  methods: {
    applyMerchantFormDefaults(form) {
      if (this.isMerchant && this.merchantId) {
        form.merchantId = this.merchantId
      }
      return form
    },
    clearMerchantQueryParams(queryParams) {
      if (this.isMerchant && queryParams) {
        queryParams.merchantId = undefined
      }
      return queryParams
    }
  }
}
