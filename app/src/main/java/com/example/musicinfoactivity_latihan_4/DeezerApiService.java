package com.example.musicinfoactivity_latihan_4;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface DeezerApiService {
    @GET("search")
    Call<ApiResponse> searchMusic(@Query("q") String query);
}
