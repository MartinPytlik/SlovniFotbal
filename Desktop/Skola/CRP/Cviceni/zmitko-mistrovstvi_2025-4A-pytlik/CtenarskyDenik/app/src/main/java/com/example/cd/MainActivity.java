package com.example.cd;

import android.app.ListActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends ListActivity {

    Intent intent;
    TextView knihaIdTV;
    DataModel dm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dm = new DataModel(this);

        ArrayList<HashMap<String, String>> knihyHM = dm.dajZaznamy();

        if (knihyHM.size() != 0) {

            ListView lw = getListView();

            // klik na položku seznamu
            lw.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> parent, View view,
                                        int position, long id) {

                    knihaIdTV = view.findViewById(R.id.knihaId);
                    String sKnihaId = knihaIdTV.getText().toString();

                    Intent theIntent = new Intent(getApplicationContext(), EditujZaznam.class);
                    theIntent.putExtra("knihaId", sKnihaId);

                    startActivity(theIntent);
                }
            });

            // adapter pro seznam
            ListAdapter adapter = new SimpleAdapter(
                    MainActivity.this,
                    knihyHM,
                    R.layout.polozka,
                    new String[]{"_id", "autor", "kniha"},
                    new int[]{R.id.knihaId, R.id.knihaAutor, R.id.knihaNazov}
            );

            setListAdapter(adapter);
        }
    }

    public void pridejKnihu(View view) {
        Intent theIntent = new Intent(getApplicationContext(), PridejZaznam.class);
        startActivity(theIntent);
    }
}
