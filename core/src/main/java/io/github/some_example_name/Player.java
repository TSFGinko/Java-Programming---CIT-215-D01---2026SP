package io.github.some_example_name;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.viewport.Viewport;

public class Player extends Sprite
{
    private float   speed        = 2f;
    private float   velocityY    = 0f;
    private float   gravity      = -9.8f;
    private float   jumpVelocity = 5f;
    private boolean isGrounded   = true;

    public Player()
    {
        super(new Texture("dog.png"));
        setSize(1, 1);
        setPosition(1, 1);
    }

    public void input(Viewport viewport)
    {
        float delta = Gdx.graphics.getDeltaTime();

        // Move left
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT) ||
            Gdx.input.isKeyPressed(Input.Keys.A))
        {
            this.translateX(-speed * delta);
        }
        // Move right
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) ||
            Gdx.input.isKeyPressed(Input.Keys.D))
        {
            this.translateX(speed * delta);
        }
        // Jump
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && isGrounded)
        {
            velocityY  = jumpVelocity;
            isGrounded = false;
        }

        // Apply gravity
        velocityY += gravity * delta;
        this.translateY(velocityY * delta);

        // Land on ground
        if (this.getY() <= 0)
        {
            this.setY(0);
            velocityY  = 0;
            isGrounded = true;
        }

        // Keep player inside screen
        this.setX(MathUtils.clamp(this.getX(),
            0, viewport.getWorldWidth()  - this.getWidth()));
        this.setY(MathUtils.clamp(this.getY(),
            0, viewport.getWorldHeight() - this.getHeight()));
    }

    // Returns true if player is touching the bone
    public boolean checkBoneCollision(Bone bone)
    {
        if (!bone.isCollected() &&
            this.getBoundingRectangle().overlaps(bone.getBoundingRectangle()))
        {
            bone.collect();
            return true;
        }
        return false;
    }
}