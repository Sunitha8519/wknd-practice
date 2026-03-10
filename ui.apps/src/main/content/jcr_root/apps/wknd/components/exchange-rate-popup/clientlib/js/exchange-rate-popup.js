/*
 * ExchangeRatePopup class
 */

export default class ExchangeRatePopup {
  constructor(el) {
    this.el = el;
    this.exchangePopupContainer = this.el?.querySelector('.exchange-rate-popup-container');
    this.endpoint = this.exchangePopupContainer?.getAttribute('data-endpoint');
    this.exchangeRateContentWrapper = this.exchangePopupContainer?.querySelector(
      '.exchange-rate-popup-content-wrapper'
    );
    this.exchangeRateStaticFallback = this.exchangePopupContainer?.querySelector(
      '.exchange-rate-popup-content-wrapper.static-fallback'
    );
    this.closeIcon = this.el?.querySelector('.exchange-rate-popup-close');
    this.exchangeRateValue = this.el?.querySelector('#exchange-rate-value');
    this.countryCode = this.exchangePopupContainer?.getAttribute('data-countryCode');
    this.errorText = this.el?.querySelector('.exchange-rate-error-text');
    this.initializeExchangeRate();
  }

  initializeExchangeRate() {
    this.attachHandlers();
    this.populatePopupRate();
    this.delayPopup();
  }

  attachHandlers() {
    this.closeIcon.addEventListener('click', () => {
      this.exchangePopupContainer?.classList.remove('show-popup');
    });
  }

  delayPopup() {
    setTimeout(() => {
      this.exchangePopupContainer?.classList.add('show-popup');
    }, 2000);
  }

  async populatePopupRate() {
    const url = this.endpoint;
    const data = {
      CountryCode: this.countryCode,
    };
    try {
      let response = await fetch(url, { ...data });
      console.log(response.status);
      if (response.ok) {
        response = response.json();
        if (!response || Object.keys(response).length === 0) {
          // If status code is 200-299 but object is null, undefined or empty
          this.renderFallback();
          return;
        }
        const rate = response && response?.Rates?.length > 0 ? response?.Rates?.[0]?.Rate : '';
        if (rate && rate > 0) {
          this.exchangeRateValue.innerText = rate;
        } else {
          // If rate is not present inside the valid response
          this.renderFallback();
        }
      } else {
        // If response is not Okay
        this.renderFallback();
      }
    } catch (error) {
      console.error('API Call failed', error);
      this.renderFallback();
    }
  }

  renderFallback() {
    this.exchangeRateContentWrapper.style.display = 'none';
    if (this.exchangeRateStaticFallback) {
      this.exchangeRateStaticFallback.style.display = 'block';
    } else {
      this.errorText.innerText = 'Please refresh page to fetch exchange rates.';
    }
  }

  static init(el) {
    return new ExchangeRatePopup(el);
  }
}