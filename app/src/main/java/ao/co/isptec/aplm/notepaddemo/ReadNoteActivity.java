package ao.co.isptec.aplm.notepaddemo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class ReadNoteActivity extends AppCompatActivity {

    private TextView txtTitle, txtContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_read_note);

        txtTitle = findViewById(R.id.txtTitle);
        txtContent = findViewById(R.id.txtContent);

        Note note = (Note) getIntent().getSerializableExtra("note");
        if (note != null) {
            txtTitle.setText(note.getTitle());
            txtContent.setText(note.getContent());
        }
    }
}
