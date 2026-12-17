package com.example.xrayscanner;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ActionBar;
import android.content.DialogInterface;
import android.content.pm.ActivityInfo;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;

public class BodyScannerAct extends AppCompatActivity {
    private FrameLayout scanningRectangle;
    private ImageView upperImageView,lowerImageView;
    private Button head, chest, hands, waist, legs, feets;
    private float xDelta;
    private float yDelta;
    private boolean isTouching = false;

    private int screenWidth, screenHeight;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_body_scanner);
        // Set the orientation to landscape mode
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);


        scanningRectangle = findViewById(R.id.scanningRectangle);
        upperImageView = findViewById(R.id.upperImageView);
        lowerImageView = findViewById(R.id.lowerImageView);
        head = findViewById(R.id.Muscular_btn);
        chest = findViewById(R.id.Skeletal_btn);
        hands = findViewById(R.id.Respiratory_btn);
        waist = findViewById(R.id.Circulatory_btn);
        legs = findViewById(R.id.Digestive_btn);
        feets = findViewById(R.id.Nervous_btn);

        // Initialize scanningRectangle and screen dimensions
        scanningRectangle = findViewById(R.id.scanningRectangle);
        screenWidth = getResources().getDisplayMetrics().widthPixels;
        screenHeight = getResources().getDisplayMetrics().heightPixels;

        scanningRectangle.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent event) {
                final float x = event.getRawX();
                final float y = event.getRawY();

                switch (event.getAction() & MotionEvent.ACTION_MASK) {
                    case MotionEvent.ACTION_DOWN:
                        xDelta = x - scanningRectangle.getX();
                        yDelta = y - scanningRectangle.getY();
                        isTouching = true; // Scanning rectangle is being touched
                        break;

                    case MotionEvent.ACTION_MOVE:
                        float newX = x - xDelta;
                        float newY = y - yDelta;

                        // Ensure the scanningRectangle stays within screen bounds
                        if (newX < 0) {
                            newX = 0;
                        } else if (newX + scanningRectangle.getWidth() > screenWidth) {
                            newX = screenWidth - scanningRectangle.getWidth();
                        }

                        if (newY < 0) {
                            newY = 0;
                        } else if (newY + scanningRectangle.getHeight() > screenHeight) {
                            newY = screenHeight - scanningRectangle.getHeight();
                        }

                        scanningRectangle.setX(newX);
                        scanningRectangle.setY(newY);

                        // Calculate the intersection between the scanning rectangle and lower image
                        Rect scanningRect = new Rect();
                        scanningRectangle.getHitRect(scanningRect);


                        Rect lowerImageRect = new Rect();
                        lowerImageView.getHitRect(lowerImageRect);

                        Rect intersection = new Rect();
                        if (intersection.setIntersect(scanningRect, lowerImageRect)) {
                            // Set the visible portion of the lower image within the scanning rectangle
                            lowerImageView.setClipBounds(intersection);
                            lowerImageView.setAlpha(1.0f);
                        }
                        else {
                            // No intersection, hide the lower image
                            lowerImageView.setClipBounds(intersection);
                            lowerImageView.setAlpha(.01f);
                        }

                        break;

                    case MotionEvent.ACTION_UP:
                        isTouching = false; // Scanning rectangle touch released
                        break;
                }
                return true;
            }
        });

        Button openDialogButton = findViewById(R.id.openDialogButton);

        openDialogButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Create an AlertDialog.Builder
                AlertDialog.Builder builder = new AlertDialog.Builder(BodyScannerAct.this);

                // Set the dialog title and message
                builder.setTitle("Useful Information")
                        .setMessage("Circulatory system/Cardiovascular system Circulates blood around the body via the heart, arteries and veins, delivering oxygen and nutrients to organs and cells and carrying their waste products away, as well as keeping the body's temperature in a safe range.");

                // Set a positive button and its listener
                builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        // User clicked OK button
                        dialog.dismiss(); // Close the dialog
                    }
                });

                // Create and show the AlertDialog
                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });


        String categories = getIntent().getStringExtra("cate");

        if (categories.equals("head")) {

            // Initially, set the first lower image as visible
            upperImageView.setImageResource(R.drawable.a1);
            lowerImageView.setImageResource(R.drawable.b1);

            head.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    lowerImageView.setImageResource(R.drawable.b1);
                }
            });

            chest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.c1);
                }
            });

            hands.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.d1);
                }
            });

            waist.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.e1);
                }
            });

            legs.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.f1);
                }
            });

            feets.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.g1);
                }
            });
        }

        else if (categories.equals("chest")) {

            // Initially, set the first lower image as visible
            upperImageView.setImageResource(R.drawable.a2);
            lowerImageView.setImageResource(R.drawable.b2);

            head.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    lowerImageView.setImageResource(R.drawable.b2);
                }
            });

            chest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.c2);
                }
            });

            hands.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.d2);
                }
            });

            waist.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.e2);
                }
            });

            legs.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.f2);
                }
            });

            feets.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.g2);
                }
            });

        }

        else if (categories.equals("hands")) {

            // Initially, set the first lower image as visible
            upperImageView.setImageResource(R.drawable.a3);
            lowerImageView.setImageResource(R.drawable.b3);

            head.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    lowerImageView.setImageResource(R.drawable.b3);
                }
            });

            chest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.c3);
                }
            });

            hands.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.d3);
                }
            });

            waist.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.e3);
                }
            });

            legs.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.f3);
                }
            });

            feets.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.g3);
                }
            });

        }

        else if (categories.equals("waist")) {

            // Initially, set the first lower image as visible
            upperImageView.setImageResource(R.drawable.a4);
            lowerImageView.setImageResource(R.drawable.b4);

            head.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    lowerImageView.setImageResource(R.drawable.b4);
                }
            });

            chest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.c4);
                }
            });

            hands.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.d4);
                }
            });

            waist.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.e4);
                }
            });

            legs.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.f4);
                }
            });

            feets.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.g4);
                }
            });

        }

        else if (categories.equals("legs")) {

            // Initially, set the first lower image as visible
            upperImageView.setImageResource(R.drawable.a5);
            lowerImageView.setImageResource(R.drawable.b5);

            head.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    lowerImageView.setImageResource(R.drawable.b5);
                }
            });

            chest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.c5);
                }
            });

            hands.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.d5);
                }
            });

            waist.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.e5);
                }
            });

            legs.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.f5);
                }
            });

            feets.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.g5);
                }
            });

        }

        else if (categories.equals("foots")) {

            // Initially, set the first lower image as visible
            upperImageView.setImageResource(R.drawable.a6);
            lowerImageView.setImageResource(R.drawable.b6);

            head.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    lowerImageView.setImageResource(R.drawable.b6);
                }
            });

            chest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.c6);
                }
            });

            hands.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.d6);
                }
            });

            waist.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.e6);
                }
            });

            legs.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.f6);
                }
            });

            feets.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    lowerImageView.setImageResource(R.drawable.g6);
                }
            });

        }

    }

    @Override
    public void onBackPressed() {
        if (isTouching) {
            // If scanning rectangle is still being touched, do nothing on back press
        }
        else
        {
            super.onBackPressed();
        }
    }
}