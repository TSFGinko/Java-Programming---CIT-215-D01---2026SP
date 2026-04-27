package io.github.some_example_name;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class Bone extends Sprite
{
    private boolean collected = false;

    public Bone(float x, float y)
    {
        super(new Texture("bone.png"));
        setSize(0.75f, 0.5f);
        setPosition(x, y);
    }

    public void collect()
    {
        collected = true;
    }

    public boolean isCollected()
    {
        return collected;
    }
}