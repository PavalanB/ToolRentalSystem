package com.example.toolrentalsystem.dashboard;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.toolrentalsystem.R;
import com.example.toolrentalsystem.auth.LoginActivity;
import com.example.toolrentalsystem.database.DatabaseHelper;
import com.example.toolrentalsystem.database.UserModel;

import java.util.ArrayList;

public class AdminDashboardActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private ListView userListView;
    private UserAdapter adapter;
    private ArrayList<UserModel> userList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        db = new DatabaseHelper(this);
        userListView = findViewById(R.id.userListView);
        Button logoutBtn = findViewById(R.id.adminLogoutBtn);

        loadUsers();

        logoutBtn.setOnClickListener(v -> {
            startActivity(new Intent(AdminDashboardActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void loadUsers() {
        userList = new ArrayList<>();
        Cursor cursor = db.getAllUsers();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String email = cursor.getString(1);
                String password = cursor.getString(2);
                userList.add(new UserModel(id, email, password));
            } while (cursor.moveToNext());
        }
        if (cursor != null) {
            cursor.close();
        }

        adapter = new UserAdapter(this, userList);
        userListView.setAdapter(adapter);
    }

    // Custom Adapter for ListView
    class UserAdapter extends BaseAdapter {
        private Context context;
        private ArrayList<UserModel> users;

        UserAdapter(Context context, ArrayList<UserModel> users) {
            this.context = context;
            this.users = users;
        }

        @Override
        public int getCount() { return users.size(); }

        @Override
        public Object getItem(int position) { return users.get(position); }

        @Override
        public long getItemId(int position) { return users.get(position).getId(); }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(context).inflate(R.layout.user_item, parent, false);
            }

            UserModel user = users.get(position);

            TextView emailTxt = convertView.findViewById(R.id.userEmail);
            TextView passTxt = convertView.findViewById(R.id.userPassword);
            Button deleteBtn = convertView.findViewById(R.id.deleteUserBtn);

            emailTxt.setText("Email: " + user.getEmail());
            passTxt.setText("Pass: " + user.getPassword());

            deleteBtn.setOnClickListener(v -> {
                if (db.deleteUser(user.getId())) {
                    Toast.makeText(context, "User Removed", Toast.LENGTH_SHORT).show();
                    loadUsers(); // Refresh list
                } else {
                    Toast.makeText(context, "Failed to remove user", Toast.LENGTH_SHORT).show();
                }
            });

            return convertView;
        }
    }
}
