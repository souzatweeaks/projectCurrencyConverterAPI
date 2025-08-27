package com.example.projectcurrencyconverterapi;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
public interface ExchangeRateService {
    /**
     * Metodo para obter taxas de câmbio recentes
     * **/
}
@GET("/v6{apiKey}/latest/{baseCurrency}")
    Call<ExchangeRatesResponse> getExchangeRates(
            @Path("apiKey")String apiKey
            //substitui {apiKey} na URL com valor fornecido na usagens
            @Path("baseCurrency") String baseCurrency
            //Substitui {baseCurrency} na URL pelo valor fornecido
    )