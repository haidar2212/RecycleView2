package com.example.recycleview.Adapters; // Ensure this matches your actual package name

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.provider.MediaStore;
import android.widget.Button;
import android.net.Uri;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.recycleview.Models.FoodModels;
import com.example.recycleview.R;
import java.util.ArrayList;
import java.io.OutputStream;
import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

// Extend the class with RecyclerView.Adapter and use the viewHolder class [cite: 84]
public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.viewHolder> {

    ArrayList<FoodModels> arrlist; // ArrayList using the custom model [cite: 91, 95]
    Context context;

    // Constructor [cite: 97]
    public FoodAdapter(ArrayList<FoodModels> arrlist, Context context) {
        this.arrlist = arrlist;
        this.context = context;
    }

    // Used to simply inflate the layout [cite: 101]
    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.sample_recyclerview, parent, false);
        return new viewHolder(view);
    }

    // Used to set the values of data items [cite: 103]
    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        FoodModels model = arrlist.get(position);

        holder.imageView.setImageResource(model.getImages1());
        holder.textView.setText(model.getText());
        // --- NEW: Add Click Listener for the Save Button ---
        // --- UPDATED: Click Listener with Permission Check ---
        holder.btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Check if the phone is running Android 9 (Pie) or older
                if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.P) {

                    // 2. Check if the user has ALREADY granted the permission
                    if (ContextCompat.checkSelfPermission(context, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {

                        // 3. If no permission, show the system pop-up!
                        ActivityCompat.requestPermissions((Activity) context, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 100);

                        // Tell them to click again after saying yes
                        Toast.makeText(context, "Please allow permission and click Save again.", Toast.LENGTH_LONG).show();
                        return; // Stop the code here so it doesn't crash trying to save
                    }
                }

                // 4. If the phone is new (Android 10+) OR permission was already granted, save it!
                saveImageToGallery(model.getImages1(), model.getText());
            }
        });
    }

    // Used to count the number of items available in the list [cite: 105]
    @Override
    public int getItemCount() {
        return arrlist.size();
    }
    // --- NEW: The Method that Saves the Image ---
    private void saveImageToGallery(int imageResId, String title) {
        // 1. Convert the image resource into a Bitmap (a digital canvas)
        Bitmap bitmap = BitmapFactory.decodeResource(context.getResources(), imageResId);

        // 2. Prepare the details for the gallery
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.DISPLAY_NAME, title + ".png");
        values.put(MediaStore.Images.Media.MIME_TYPE, "image/png");

        // Tells Android 10+ that we are currently writing the file
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            values.put(MediaStore.Images.Media.IS_PENDING, 1);
        }

        ContentResolver resolver = context.getContentResolver();
        Uri uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);

        try {
            if (uri != null) {
                // 3. Write the image to the phone's gallery
                OutputStream out = resolver.openOutputStream(uri);
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, out);
                out.close();

                // Tells Android 10+ the file is ready to be viewed
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    values.clear();
                    values.put(MediaStore.Images.Media.IS_PENDING, 0);
                    resolver.update(uri, values, null, null);
                }

                // Show a tiny pop-up telling the user it worked!
                Toast.makeText(context, title + " saved to Gallery!", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(context, "Failed to save image.", Toast.LENGTH_SHORT).show();
        }
    }

    // Class to find and attach the id of UI view with its declared variable [cite: 81]
    public static class viewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView;
        Button btnSave; // --- NEW: Declare the button variable ---

        public viewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageView);
            textView = itemView.findViewById(R.id.textView);
            btnSave = itemView.findViewById(R.id.btnSave); // --- NEW: Connect it to your XML ---
        }
    }
}