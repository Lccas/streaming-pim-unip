package com.streamingpim.android.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.streamingpim.android.R;
import com.streamingpim.android.models.Criador;
import java.util.List;

public class CriadorAdapter extends RecyclerView.Adapter<CriadorAdapter.ViewHolder> {
    private List<Criador> criadores;
    private Context context;

    public CriadorAdapter(List<Criador> criadores, Context context) {
        this.criadores = criadores;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_criador, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Criador criador = criadores.get(position);
        holder.textNome.setText(criador.getNome());
        
        int conteudoCount = criador.getConteudos() != null ? criador.getConteudos().size() : 0;
        holder.textConteudoCount.setText(conteudoCount + " conteúdos");
    }

    @Override
    public int getItemCount() {
        return criadores.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textNome;
        TextView textConteudoCount;
        CardView cardView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textNome = itemView.findViewById(R.id.text_nome_criador);
            textConteudoCount = itemView.findViewById(R.id.text_conteudo_count);
            cardView = itemView.findViewById(R.id.card_view_criador);
        }
    }
}

