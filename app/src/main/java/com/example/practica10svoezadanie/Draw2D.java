package com.example.practica10svoezadanie;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;

public class Draw2D extends View {

    private final Paint mPaint = new Paint();
    private final Rect mRect = new Rect();
    private final Bitmap mBitmap;

    public Draw2D(Context context) {
        super(context);

        Resources res = this.getResources();
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.anotherkat);
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        int width = getWidth();
        int height = getHeight();


        mPaint.setColor(Color.CYAN);
        canvas.drawRect(0, 0, width, (float) height / 2, mPaint);


        mPaint.setColor(Color.GREEN);
        canvas.drawRect(0, (float) height / 2, width, height, mPaint);


        mPaint.setColor(Color.YELLOW);
        canvas.drawCircle(width - 100, 100, 80, mPaint);


        int catWidth = mBitmap.getWidth();
        int catHeight = mBitmap.getHeight();
        float scaleFactor = Math.min(400.0f / catWidth, 300.0f / catHeight);
        int scaledWidth = (int)(catWidth * scaleFactor);
        int scaledHeight = (int)(catHeight * scaleFactor);


        int catLeft = 50;
        int catTop = height / 2 + 50;
        int catRight = catLeft + scaledWidth;
        int catBottom = catTop + scaledHeight;

        mRect.set(catLeft, catTop, catRight, catBottom);
        canvas.drawBitmap(mBitmap, null, mRect, mPaint);


        mPaint.setColor(Color.RED);
        canvas.drawRect((float) width / 2 - 150, (float) height / 2 - 100,
                (float) width / 2 + 150, (float) height / 2 + 100, mPaint);


        mPaint.setColor(Color.DKGRAY);
        mPaint.setStrokeWidth(10f);


        canvas.drawLine((float) width / 2 - 150, (float) height / 2 - 100,
                (float) width / 2, (float) height / 2 - 200, mPaint);
        canvas.drawLine((float) width / 2 + 150, (float) height / 2 - 100,
                (float) width / 2, (float) height / 2 - 200, mPaint);
        canvas.drawLine((float) width / 2 - 150, (float) height / 2 - 100,
                (float) width / 2 + 150, (float) height / 2 - 100, mPaint);


        mPaint.setStyle(Paint.Style.FILL);
        mPaint.setColor(Color.rgb(120, 120, 120));


        @SuppressLint("DrawAllocation") android.graphics.Path roofPath = new android.graphics.Path();
        roofPath.moveTo((float) width / 2 - 150, (float) height / 2 - 100);
        roofPath.lineTo((float) width / 2, (float) height / 2 - 200);
        roofPath.lineTo((float) width / 2 + 150, (float) height / 2 - 100);
        roofPath.close();
        canvas.drawPath(roofPath, mPaint);


        mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        mPaint.setStrokeWidth(1f);


        mPaint.setColor(Color.rgb(101, 67, 33));
        canvas.drawRect((float) (width * 3) / 4, (float) height / 2 + 50,
                (float) (width * 3) / 4 + 40, (float) height / 2 + 250, mPaint);
        mPaint.setColor(Color.GREEN);
        canvas.drawCircle((float) (width * 3) / 4 + 20, (float) height / 2, 100, mPaint);


        mPaint.setColor(Color.BLACK);
        mPaint.setTextSize(40);
        canvas.drawText("Мой дом", (float) width / 2 - 100, height - 50, mPaint);
    }
}