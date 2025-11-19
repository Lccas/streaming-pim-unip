package com.streamingpim.android.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.streamingpim.android.R;
import com.streamingpim.android.api.ApiClient;
import com.streamingpim.android.api.ApiService;
import com.streamingpim.android.models.Conteudo;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetalhesConteudoFragment extends Fragment {
    private static final String ARG_CONTEUDO_ID = "conteudo_id";
    
    private TextView textTitulo;
    private TextView textTipo;
    private TextView textCriador;
    private TextView textId;
    private Button btnAdicionarPlaylist;
    private Button btnAssistir;
    private Button btnVoltar;
    private Button btnPlay;
    private Button btnPause;
    private Button btnStop;
    private View cardVideo;
    private LinearLayout controlsLayout;
    private VideoView videoView;
    private ApiService apiService;
    private Conteudo conteudo;
    private int conteudoId;

    public static DetalhesConteudoFragment newInstance(int conteudoId) {
        DetalhesConteudoFragment fragment = new DetalhesConteudoFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_CONTEUDO_ID, conteudoId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_detalhes_conteudo, container, false);
        
        if (getContext() == null || getArguments() == null) {
            return root;
        }
        
        conteudoId = getArguments().getInt(ARG_CONTEUDO_ID, 0);
        
        textTitulo = root.findViewById(R.id.text_detalhe_titulo);
        textTipo = root.findViewById(R.id.text_detalhe_tipo);
        textCriador = root.findViewById(R.id.text_detalhe_criador);
        textId = root.findViewById(R.id.text_detalhe_id);
        btnAdicionarPlaylist = root.findViewById(R.id.btn_adicionar_playlist);
        btnAssistir = root.findViewById(R.id.btn_assistir);
        btnVoltar = root.findViewById(R.id.btn_voltar);
        cardVideo = root.findViewById(R.id.card_video);
        videoView = root.findViewById(R.id.video_view);
        controlsLayout = root.findViewById(R.id.controls_layout);
        btnPlay = root.findViewById(R.id.btn_play);
        btnPause = root.findViewById(R.id.btn_pause);
        btnStop = root.findViewById(R.id.btn_stop);
        
        if (btnAssistir != null) {
            btnAssistir.setOnClickListener(v -> {
                mostrarPlayer();
            });
        }
        
        if (btnPlay != null) {
            btnPlay.setOnClickListener(v -> {
                if (videoView != null) {
                    videoView.start();
                }
            });
        }
        
        if (btnPause != null) {
            btnPause.setOnClickListener(v -> {
                if (videoView != null && videoView.isPlaying()) {
                    videoView.pause();
                }
            });
        }
        
        if (btnStop != null) {
            btnStop.setOnClickListener(v -> {
                if (videoView != null) {
                    videoView.stopPlayback();
                    esconderPlayer();
                }
            });
        }
        
        if (btnVoltar != null) {
            btnVoltar.setOnClickListener(v -> {
                if (getActivity() != null && getActivity().getSupportFragmentManager() != null) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            });
        }
        
        if (btnAdicionarPlaylist != null) {
            btnAdicionarPlaylist.setOnClickListener(v -> {
                if (conteudo != null) {
                    abrirDialogoAdicionarPlaylist();
                }
            });
        }
        
        apiService = ApiClient.getApiService();
        carregarDetalhes();
        
        return root;
    }

    private void carregarDetalhes() {
        if (getContext() == null || apiService == null || conteudoId == 0) {
            return;
        }
        
        apiService.getConteudoById(conteudoId).enqueue(new Callback<Conteudo>() {
            @Override
            public void onResponse(Call<Conteudo> call, Response<Conteudo> response) {
                if (getContext() == null) return;
                
                if (response.isSuccessful() && response.body() != null) {
                    conteudo = response.body();
                    exibirDetalhes();
                } else {
                    Toast.makeText(getContext(), "Erro ao carregar detalhes", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Conteudo> call, Throwable t) {
                if (getContext() != null) {
                    String errorMsg = t.getMessage();
                    if (errorMsg == null) errorMsg = "Erro desconhecido";
                    Toast.makeText(getContext(), "Erro de conexão: " + errorMsg, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void exibirDetalhes() {
        if (conteudo == null || textTitulo == null) return;
        
        textTitulo.setText(conteudo.getTitulo());
        textTipo.setText("Tipo: " + conteudo.getTipo());
        
        if (textId != null) {
            textId.setText("ID: " + conteudo.getId());
        }
        
        if (conteudo.getCriador() != null && textCriador != null) {
            textCriador.setText("Criador: " + conteudo.getCriador().getNome());
        } else if (textCriador != null) {
            if (conteudo.getCriadorId() > 0) {
                textCriador.setText("Criador ID: " + conteudo.getCriadorId());
            } else {
                textCriador.setText("Criador: N/A");
            }
        }
        
    }
    
    private void mostrarPlayer() {
        if (cardVideo == null || videoView == null || btnAssistir == null) {
            return;
        }
        
        cardVideo.setVisibility(View.VISIBLE);
        btnAssistir.setVisibility(View.GONE);
        
        videoView.setBackgroundColor(0xFF000000);
    }
    
    private void esconderPlayer() {
        if (cardVideo == null || btnAssistir == null) {
            return;
        }
        
        cardVideo.setVisibility(View.GONE);
        btnAssistir.setVisibility(View.VISIBLE);
    }
    
    @Override
    public void onPause() {
        super.onPause();
        if (videoView != null && videoView.isPlaying()) {
            videoView.pause();
        }
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (videoView != null) {
            videoView.stopPlayback();
        }
    }
    
    private void abrirDialogoAdicionarPlaylist() {
        if (getParentFragmentManager() != null && conteudo != null) {
            AdicionarConteudoPlaylistDialog dialog = AdicionarConteudoPlaylistDialog.newInstance(conteudo.getId());
            dialog.show(getParentFragmentManager(), "AdicionarConteudoPlaylist");
        }
    }
}

