package com.example.helloandroid;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

public class MainActivity extends Activity {
    private static final int REQUEST_IMAGE = 1;
    private static final int REQUEST_VIDEO = 2;

    private ImageView imagePreview;
    private VideoView videoPreview;
    private TextView textImageStatus;
    private TextView textVideoStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main6);

        imagePreview = findViewById(R.id.imagePreview);
        videoPreview = findViewById(R.id.videoPreview);
        textImageStatus = findViewById(R.id.textImageStatus);
        textVideoStatus = findViewById(R.id.textVideoStatus);

        findViewById(R.id.buttonChooseImage).setOnClickListener(view -> captureImage());
        findViewById(R.id.buttonChooseVideo).setOnClickListener(view -> captureVideo());
        findViewById(R.id.buttonOpenConverter).setOnClickListener(view ->
                startActivity(new Intent(this, ConverterActivity.class)));
        findViewById(R.id.buttonOpenForm).setOnClickListener(view ->
                startActivity(new Intent(this, FormActivity.class)));
        findViewById(R.id.buttonOpenApp1).setOnClickListener(view ->
                startActivity(new Intent(this, App1Activity.class)));

        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoPreview);
        videoPreview.setMediaController(mediaController);
        videoPreview.setOnPreparedListener(mediaPlayer -> {
            textVideoStatus.setText(R.string.video_playing);
            videoPreview.start();
        });
        videoPreview.setOnCompletionListener(mediaPlayer ->
                textVideoStatus.setText(R.string.video_finished));
        videoPreview.setOnErrorListener((mediaPlayer, what, extra) -> {
            textVideoStatus.setText(R.string.video_error);
            Toast.makeText(this, R.string.video_error, Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private void captureImage() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        try {
            startActivityForResult(intent, REQUEST_IMAGE);
        } catch (ActivityNotFoundException exception) {
            textImageStatus.setText(R.string.camera_unavailable);
            Toast.makeText(this, R.string.camera_unavailable, Toast.LENGTH_SHORT).show();
        }
    }

    private void captureVideo() {
        Intent intent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);
        try {
            startActivityForResult(intent, REQUEST_VIDEO);
        } catch (ActivityNotFoundException exception) {
            textVideoStatus.setText(R.string.camera_unavailable);
            Toast.makeText(this, R.string.camera_unavailable, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_IMAGE) {
            if (resultCode != RESULT_OK) {
                if (resultCode == RESULT_CANCELED) {
                    textImageStatus.setText(R.string.photo_capture_cancelled);
                }
                return;
            }

            Object capturedImage = data == null || data.getExtras() == null
                    ? null
                    : data.getExtras().get("data");
            if (!(capturedImage instanceof Bitmap)) {
                textImageStatus.setText(R.string.photo_capture_failed);
                Toast.makeText(this, R.string.photo_capture_failed, Toast.LENGTH_SHORT).show();
                return;
            }

            imagePreview.setImageTintList(null);
            imagePreview.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imagePreview.setPadding(0, 0, 0, 0);
            imagePreview.setImageBitmap((Bitmap) capturedImage);
            textImageStatus.setText(R.string.photo_captured);
            return;
        }

        if (requestCode == REQUEST_VIDEO) {
            if (resultCode != RESULT_OK) {
                if (resultCode == RESULT_CANCELED) {
                    textVideoStatus.setText(R.string.video_capture_cancelled);
                }
                return;
            }

            Uri recordedVideo = data == null ? null : data.getData();
            if (recordedVideo == null) {
                textVideoStatus.setText(R.string.video_error);
                Toast.makeText(this, R.string.video_error, Toast.LENGTH_SHORT).show();
                return;
            }

            textVideoStatus.setText(R.string.video_loading);
            videoPreview.setVideoURI(recordedVideo);
        }
    }
}
