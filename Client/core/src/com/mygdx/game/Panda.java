package com.mygdx.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;
public class Panda {
    public Vector2 position;
    public Sprite sprite;
    public float speed = 500;

    public Panda(Texture img) {
        sprite = new Sprite(img);
        sprite.setScale(0.5F);
        position = new Vector2(Gdx.graphics.getWidth() / 2, sprite.getScaleY() * sprite.getHeight() / 2);
    }
    public void Update(float deltaTime) {
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            position.x -= deltaTime * speed;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            position.x += deltaTime * speed;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            position.y += deltaTime * speed;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)){
            position.y -= deltaTime * speed;
        }
    }
    public void Draw(SpriteBatch batch) {
        Update(Gdx.graphics.getDeltaTime());
        sprite.setPosition(position.x, position.y);
        sprite.draw(batch);
    }
}
