package ao.co.isptec.aplm.notepaddemo;


import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ListNotesActivity extends AppCompatActivity {

    private static final int REQ_NEW_NOTE = 1;

    private final ArrayList<Note> notes = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private ListView listView;
    private Button btnNew;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_notes);

        listView = findViewById(R.id.listViewNotes);
        btnNew = findViewById(R.id.btnNewNote);

        // Adapter mostra só os títulos
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, getTitles());
        listView.setAdapter(adapter);

        btnNew.setOnClickListener(v -> {
            Intent i = new Intent(ListNotesActivity.this, CreateNoteActivity.class);
            startActivityForResult(i, REQ_NEW_NOTE);
        });

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Note note = notes.get(position);
            Intent i = new Intent(ListNotesActivity.this, ReadNoteActivity.class);
            i.putExtra("note", note);
            startActivity(i);
        });
    }

    private ArrayList<String> getTitles() {
        ArrayList<String> titles = new ArrayList<>();
        for (Note n : notes) titles.add(n.getTitle());
        return titles;
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQ_NEW_NOTE && resultCode == RESULT_OK && data != null) {
            Note newNote = (Note) data.getSerializableExtra("note");
            if (newNote != null) {
                notes.add(newNote);
                adapter.clear();
                adapter.addAll(getTitles());
                adapter.notifyDataSetChanged();
            }
        }
    }
}