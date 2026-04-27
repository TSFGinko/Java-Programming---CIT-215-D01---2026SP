package io.github.some_example_name;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class Main implements ApplicationListener
{
    private Player      dog;
    private Texture     backgroundImage;
    private Sprite      background;
    private SpriteBatch batch;
    private FitViewport viewport;

    // 3 bones to collect
    private Bone[] bones = new Bone[3];

    // Score
    private int          score = 0;
    private BitmapFont   font;
    private ScreenViewport uiViewport;

    @Override
    public void create()
    {
        backgroundImage = new Texture("background-clouds.jpg");
        background      = new Sprite(backgroundImage);
        batch           = new SpriteBatch();
        viewport        = new FitViewport(8, 5);
        uiViewport      = new ScreenViewport();

        // Font for score display
        font = new BitmapFont();
        font.setColor(Color.WHITE);
        font.getData().setScale(2f); // make score text bigger

        background.setSize(viewport.getWorldWidth(), viewport.getWorldHeight());
        background.setPosition(0, 0);

        // Create player
        dog = new Player();

        // Place 3 bones across the ground
        bones[0] = new Bone(2, 0.2f);
        bones[1] = new Bone(4, 0.2f);
        bones[2] = new Bone(6, 0.2f);
    }

    @Override
    public void resize(int width, int height)
    {
        if(width <= 0 || height <= 0) return;
        viewport.update(width, height, true);
        uiViewport.update(width, height, true);
    }

    @Override
    public void render()
    {
        // Update player
        dog.input(viewport);

        // Check if player collected any bones
        for (Bone bone : bones)
        {
            if (dog.checkBoneCollision(bone))
            {
                score += 10; // +10 points per bone
            }
        }

        // Draw game world
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        ScreenUtils.clear(Color.BLACK);

        batch.begin();
        background.draw(batch);

        // Only draw bones that have not been collected
        for (Bone bone : bones)
        {
            if (!bone.isCollected())
            {
                bone.draw(batch);
            }
        }

        dog.draw(batch);
        batch.end();

        // Draw score on screen
        uiViewport.apply();
        batch.setProjectionMatrix(uiViewport.getCamera().combined);
        batch.begin();
        font.draw(batch, "Score: " + score,
            10, uiViewport.getScreenHeight() - 10);
        batch.end();
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void dispose()
    {
        batch.dispose();
        backgroundImage.dispose();
        font.dispose();
    }
}