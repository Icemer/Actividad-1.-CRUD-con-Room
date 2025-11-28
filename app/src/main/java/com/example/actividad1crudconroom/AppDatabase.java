package com.example.actividad1crudconroom;
import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Task.class}, version = 2)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instancia;

    public abstract TaskDao taskDao();

    public static AppDatabase getInstance(Context ctx) {
        if (instancia == null) {
            instancia = Room.databaseBuilder(
                    ctx.getApplicationContext(),
                    AppDatabase.class,
                    "bd_actividad1"
            )
            .allowMainThreadQueries().build();
        }
        return instancia;
    }
}
