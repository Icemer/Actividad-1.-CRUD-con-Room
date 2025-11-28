package com.example.actividad1crudconroom.model;
import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Task.class}, version = 2)
public abstract class TaskDatabase extends RoomDatabase {

    private static TaskDatabase instancia;

    public abstract TaskDao taskDao();

    public static TaskDatabase getInstance(Context ctx) {
        if (instancia == null) {
            instancia = Room.databaseBuilder(
                    ctx.getApplicationContext(),
                    TaskDatabase.class,
                    "bd_actividad1"
            )
            .allowMainThreadQueries().build();
        }
        return instancia;
    }
}
