package com.example.musicinfoactivity_latihan_4;

import static android.widget.Toast.LENGTH_SHORT;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FragmentMusic extends Fragment {
    RecyclerView recyclerView;

    DeezerApiService deezerApiService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_music, container, false);
        recyclerView = view.findViewById(R.id.recycler_track);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        fetch();
        return view;
    }

    private void fetch() {
        deezerApiService = RetrofitClient.getClient().create(DeezerApiService.class);
        deezerApiService.searchMusic("eminem").enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if(response.isSuccessful() && response.body() != null) {
                    List<Track> trackList = response.body().getTrackList();
                    TrackAdapter trackAdapter = new TrackAdapter(trackList, getContext());
                    recyclerView.setAdapter(trackAdapter);
                } else {
                    Toast.makeText(getContext(), "Error", LENGTH_SHORT);
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                Toast.makeText(getContext(), "Error", LENGTH_SHORT);
            }
        });
    }
}
