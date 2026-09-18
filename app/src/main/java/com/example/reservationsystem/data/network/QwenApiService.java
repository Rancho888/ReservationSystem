package com.example.reservationsystem.data.network;

import com.example.reservationsystem.data.model.QwenRequest;
import com.example.reservationsystem.data.model.QwenResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface QwenApiService {

    @Headers("Content-Type: application/json")
    @POST("chat/completions")
    Call<QwenResponse> chat(@Body QwenRequest request);
}
