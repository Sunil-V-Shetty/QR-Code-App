package com.sunilvshetty.qrcodeapp.presentation.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.data.local.HistoryEntryEntity;
import com.sunilvshetty.qrcodeapp.databinding.SingleHistoryItemBinding;
import com.sunilvshetty.qrcodeapp.domain.model.Code;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {
    private List<HistoryEntryEntity> entries = Collections.emptyList();

    public void submitList(List<HistoryEntryEntity> newEntries) {
        List<HistoryEntryEntity> updatedEntries = newEntries == null
                ? Collections.emptyList()
                : new ArrayList<>(newEntries);
        DiffUtil.DiffResult diff = DiffUtil.calculateDiff(new DiffUtil.Callback() {
            @Override
            public int getOldListSize() {
                return entries.size();
            }

            @Override
            public int getNewListSize() {
                return updatedEntries.size();
            }

            @Override
            public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                return entries.get(oldItemPosition).getId()
                        == updatedEntries.get(newItemPosition).getId();
            }

            @Override
            public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                HistoryEntryEntity oldEntry = entries.get(oldItemPosition);
                HistoryEntryEntity newEntry = updatedEntries.get(newItemPosition);
                return oldEntry.getFormat() == newEntry.getFormat()
                        && oldEntry.getDataType() == newEntry.getDataType()
                        && Objects.equals(oldEntry.getDate(), newEntry.getDate())
                        && Objects.equals(oldEntry.getDisplayData(), newEntry.getDisplayData());
            }
        });
        entries = updatedEntries;
        diff.dispatchUpdatesTo(this);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.single_history_item, parent, false);
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HistoryEntryEntity entry = entries.get(position);
        SingleHistoryItemBinding binding = SingleHistoryItemBinding.bind(holder.itemView);
        binding.historyItemDate.setText(DateFormat.getDateTimeInstance().format(entry.getDate()));
        binding.historyItemSummary.setText(entry.getDisplayData());
        binding.historyItemType.setText(entry.getDataType().getTypeName());
        holder.itemView.setOnClickListener(view -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                HistoryEntryEntity selected = entries.get(currentPosition);
                new ResultDisplayDialog(view.getContext(), Code.fromHistoryEntry(selected)).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return entries.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
