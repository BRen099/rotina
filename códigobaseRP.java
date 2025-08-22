package com.example.rotinapro;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.rotinapro.databinding.ActivityMainBinding;
import com.example.rotinapro.ui.focus.FocusFragment;
import com.example.rotinapro.ui.goals.GoalsFragment;
import com.example.rotinapro.ui.today.TodayFragment;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding b;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        b.bottomNav.setOnItemSelectedListener(item -> {
            Fragment f;
            if (item.getItemId() == R.id.nav_today) f = new TodayFragment();
            else if (item.getItemId() == R.id.nav_goals) f = new GoalsFragment();
            else f = new FocusFragment();
            getSupportFragmentManager().beginTransaction()
                .replace(R.id.container, f)
                .commit();
            return true;
        });

        b.bottomNav.setSelectedItemId(R.id.nav_today);
    }
}

package com.example.meuapprotina;

public class Tarefa {
    private String titulo;
    private String horario;

    public Tarefa(String titulo, String horario) {
        this.titulo = titulo;
        this.horario = horario;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getHorario() {
        return horario;
    }
}

package com.example.meuapprotina;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class TarefaAdapter extends RecyclerView.Adapter<TarefaAdapter.ViewHolder> {
    private ArrayList<Tarefa> lista;

    public TarefaAdapter(ArrayList<Tarefa> lista) {
        this.lista = lista;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tarefa, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Tarefa tarefa = lista.get(position);
        holder.titulo.setText(tarefa.getTitulo());
        holder.horario.setText(tarefa.getHorario());
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView titulo, horario;
        public ViewHolder(View itemView) {
            super(itemView);
            titulo = itemView.findViewById(R.id.txtTitulo);
            horario = itemView.findViewById(R.id.txtHorario);
        }
    }
}

package com.example.meuapprotina;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

public class AlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String titulo = intent.getStringExtra("titulo");

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "canal_tarefas")
                .setSmallIcon(R.drawable.ic_alarm)
                .setContentTitle("Hora da Tarefa!")
                .setContentText(titulo)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setColor(context.getResources().getColor(android.R.color.holo_green_light))
                .setAutoCancel(true);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
        notificationManager.notify((int) System.currentTimeMillis(), builder.build());
    }
}

<RelativeLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:background="@android:color/black"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <androidx.recyclerview.widget.RecyclerView
        android:id="@+id/recyclerView"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:padding="10dp"/>

    <com.google.android.material.floatingactionbutton.FloatingActionButton
        android:id="@+id/fabAdd"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_alignParentBottom="true"
        android:layout_alignParentEnd="true"
        android:layout_margin="16dp"
        android:src="@android:drawable/ic_input_add"
        android:tint="@android:color/holo_green_light"
        android:backgroundTint="@android:color/holo_pink"/>

</RelativeLayout>

<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:orientation="vertical"
    android:padding="12dp"
    android:background="@android:color/black"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">

    <TextView
        android:id="@+id/txtTitulo"
        android:textColor="@android:color/holo_green_light"
        android:textSize="18sp"
        android:textStyle="bold"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"/>

    <TextView
        android:id="@+id/txtHorario"
        android:textColor="@android:color/holo_pink"
        android:textSize="14sp"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"/>
</LinearLayout>

<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:orientation="vertical"
    android:padding="16dp"
    android:background="@android:color/black"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">

    <EditText
        android:id="@+id/edtTitulo"
        android:hint="Título da tarefa"
        android:textColor="@android:color/holo_green_light"
        android:textColorHint="@android:color/holo_pink"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"/>

    <TimePicker
        android:id="@+id/timePicker"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:timePickerMode="spinner"/>
</LinearLayout>

<resources>
    <style name="Theme.App.Dark" parent="Theme.AppCompat.DayNight.DarkActionBar">
        <item name="android:colorBackground">@android:color/black</item>
        <item name="colorPrimary">@android:color/holo_green_light</item>
        <item name="colorAccent">@android:color/holo_pink</item>
    </style>

    <style name="DialogDark" parent="ThemeOverlay.AppCompat.Dialog.Alert">
        <item name="android:background">@android:color/black</item>
        <item name="android:textColor">@android:color/holo_green_light</item>
    </style>
</resources>

<uses-permission android:name="android.permission.SCHEDULE_EXACT_ALARM"/>
<uses-permission android:name="android.permission.POST_NOTIFICATIONS"/>

<application
    android:theme="@style/Theme.App.Dark">
    <activity android:name=".MainActivity">
        <intent-filter>
            <action android:name="android.intent.action.MAIN"/>
            <category android:name="android.intent.category.LAUNCHER"/>
        </intent-filter>
    </activity>

    <receiver android:name=".AlarmReceiver"/>
</application>