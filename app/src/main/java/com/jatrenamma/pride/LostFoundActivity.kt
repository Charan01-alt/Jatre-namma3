package com.jatrenamma.pride

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LostFoundActivity : AppCompatActivity() {

    private lateinit var imgPreview: ImageView
    private lateinit var btnUploadImage: Button
    private lateinit var btnSubmitLost: Button

    private val PICK_IMAGE_REQUEST = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lost_found)

        imgPreview = findViewById(R.id.imgPreview)
        btnUploadImage = findViewById(R.id.btnUploadImage)
        btnSubmitLost = findViewById(R.id.btnSubmitLost)

        // OPEN GALLERY

        btnUploadImage.setOnClickListener {

            val intent = Intent(Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI)

            startActivityForResult(intent, PICK_IMAGE_REQUEST)
        }

        // SUBMIT BUTTON

        btnSubmitLost.setOnClickListener {

            Toast.makeText(
                this,
                "Lost Item Submitted Successfully",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    // SHOW SELECTED IMAGE

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {

        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_IMAGE_REQUEST &&
            resultCode == Activity.RESULT_OK &&
            data != null &&
            data.data != null
        ) {

            val imageUri: Uri? = data.data
            imgPreview.setImageURI(imageUri)
        }
    }
}