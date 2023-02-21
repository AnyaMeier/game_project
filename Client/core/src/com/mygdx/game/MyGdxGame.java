package com.mygdx.game;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class MyGdxGame extends ApplicationAdapter {
	private OrthogonalTiledMapRenderer tmr;
	FitViewport viewport;
	private TiledMap map;
	SpriteBatch batch;
	Texture img;
	Panda panda;
	@Override
	public void create () {
		OrthographicCamera camera = new OrthographicCamera();
		batch = new SpriteBatch();
		img = new Texture("Images/test_sprite_panda_no_bg.png");
		panda = new Panda(img);
		map = new TmxMapLoader().load("Maps/test_collision_map.tmx");
		tmr = new OrthogonalTiledMapRenderer(map);
		camera.setToOrtho(false, 512, 512);
		//camera.translate(256, 0);
		viewport = new FitViewport(512, 512, camera);
		camera.update();
	}

	@Override
	public void render () {
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);
		if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
			viewport.getCamera().translate(20, 0, 0);
		}
		if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			viewport.getCamera().translate(-20, 0, 0);
		}
		if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
			viewport.getCamera().translate(0, 20, 0);
		}
		if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
			viewport.getCamera().translate(0, -20, 0);
		}
		viewport.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		tmr.setView((OrthographicCamera) viewport.getCamera());
		float deltaTime = Gdx.graphics.getDeltaTime();
		//ScreenUtils.clear(1, 0, 2, 1);


		tmr.render();
		batch.begin();
		panda.Draw(batch);
		batch.end();
	}

	@Override
	public void dispose () {
		batch.dispose();
		img.dispose();
		tmr.dispose();
		map.dispose();
	}
}
