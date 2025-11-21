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
import com.streamingpim.android.models.Conteudo;
import java.util.List;

public class ConteudoAdapter extends RecyclerView.Adapter<ConteudoAdapter.ViewHolder> {
    private List<Conteudo> conteudos;
    private Context context;
    private OnConteudoClickListener listener;

    public interface OnConteudoClickListener {
        void onConteudoClick(Conteudo conteudo);
    }

    public ConteudoAdapter(List<Conteudo> conteudos, Context context) {
        this.conteudos = conteudos;
        this.context = context;
    }

    public void setOnConteudoClickListener(OnConteudoClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_conteudo, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Conteudo conteudo = conteudos.get(position);
        holder.textTitulo.setText(conteudo.getTitulo());
        holder.textTipo.setText(conteudo.getTipo());
        
        if (conteudo.getCriador() != null && conteudo.getCriador().getNome() != null) {
            holder.textCriador.setText(conteudo.getCriador().getNome());
        } else {
            holder.textCriador.setText("N/A");
        }
        
        holder.cardView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onConteudoClick(conteudo);
            }
        });
    }

    @Override
    public int getItemCount() {
        return conteudos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textTitulo;
        TextView textTipo;
        TextView textCriador;
        CardView cardView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textTitulo = itemView.findViewById(R.id.text_titulo);
            textTipo = itemView.findViewById(R.id.text_tipo);
            textCriador = itemView.findViewById(R.id.text_criador);
            cardView = itemView.findViewById(R.id.card_view_conteudo);
        }
    }
}

