package com.example.clock;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AlarmAdapter extends RecyclerView.Adapter<AlarmAdapter.ViewHolder> {

    private List<AlarmModel> alarmList;
    private OnAlarmDeleteListener listener;

    public AlarmAdapter(List<AlarmModel> alarmList, OnAlarmDeleteListener listener) {
        this.alarmList = alarmList;
        this.listener = listener;
    }

    public interface OnAlarmDeleteListener {
        void onDelete(AlarmModel alarmModel);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView alarmTimeText;
        Button deleteAlarmButton;

        public ViewHolder(View itemView) {
            super(itemView);
            alarmTimeText = itemView.findViewById(R.id.timeTextView);
            deleteAlarmButton = itemView.findViewById(R.id.deleteAlarmBtn);
        }
    }

    @NonNull
    @Override
    public AlarmAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_alarm, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull AlarmAdapter.ViewHolder holder, int position) {
        AlarmModel alarm = alarmList.get(position);
        String time = String.format("%02d:%02d", alarm.getHour(), alarm.getMinute());
        holder.alarmTimeText.setText(time);

        holder.deleteAlarmButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(alarm);
            }
        });
    }

    @Override
    public int getItemCount() {
        return alarmList.size();
    }
}
