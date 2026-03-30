package com.example.week11;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.function.Consumer;

/**
 * A generic RecyclerView adapter that can handle any object extending SoccerEntity.
 * This reduces code duplication for Teams, Players, and Matches.
 */
public class SoccerAdapter<T extends SoccerEntity> extends RecyclerView.Adapter<SoccerAdapter.ViewHolder> {
    //data source: a list of generic items
    private List<T> items;
    //listener that executes when an item is clicked
    private Consumer<T> onItemClickListener;

    /**
     * Constructor to initialize the adapter with data and a click callback.
     */
    public SoccerAdapter(List<T> items, Consumer<T> listener) {
        this.items = items;
        this.onItemClickListener = listener;
    }

    /**
     * Updates the list and refreshes the UI.
     * @param newItems The new filtered or sorted list.
     */
    public void updateItems(List<T> newItems) {
        this.items = newItems;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // single row
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Get the data item for the current position
        T item = items.get(position);
        
        // Use the interface method getName()
        holder.titleText.setText(item.getName());
        
        // Determine what to show in the subtitle based on the actual object type
        String subtitle = "";
        if (item instanceof Team) {
            Team t = (Team) item;
            subtitle = t.getCountry() + " | " + t.getLeague() + " | " + t.getStadium();
        } else if (item instanceof Player) {
            Player p = (Player) item;
            subtitle = p.getPosition() + " (#" + p.getNumber() + ") @ " + p.getTeamName();
        } else if (item instanceof Match) {
            Match m = (Match) item;
            subtitle = m.getScore() + " (" + m.getLeague() + ") - " + m.getDate();
        }
        holder.subtitleText.setText(subtitle);

        //Handle clicks using a lambda expression
        holder.itemView.setOnClickListener(v -> {
            if (onItemClickListener != null) {
                onItemClickListener.accept(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        //total number of items in the list
        return items.size();
    }

    /**
     * ViewHolder class to hold references to the views for each row.
     */
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView titleText, subtitleText;

        ViewHolder(View view) {
            super(view);
            // Link the UI components from the XML to Java variables
            titleText = view.findViewById(R.id.titleText);
            subtitleText = view.findViewById(R.id.subtitleText);
        }
    }
}
