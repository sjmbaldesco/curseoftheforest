package com.cupids.curseoftheforest.creatures;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.cupids.curseoftheforest.player.Player;

/**
 * Parent of the folklore characters.
 * Shared positioning and rendering; subclasses define their interactions.
 */
public abstract class Creature implements Interactable {
    private static final float BREATH_SECONDS = 2.5f;
    private static final float BREATH_HEIGHT = 2f;
    private final String name;
    protected float x;
    protected float y;
    protected Texture sprite;
    private int frameCount = 1;
    private float animationTime;
    private boolean breathingIdle;
    /** Mirrors the sprite sideways, for creatures that turn to face Dayo. */
    protected boolean flipX;

    protected Creature(String name, float x, float y) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Creature needs a name.");
        this.name = name;
        this.x = x;
        this.y = y;
    }

    @Override
    public abstract void interact(Player p);

    public void update(float delta) {
        if (Float.isFinite(delta) && delta > 0) animationTime = (animationTime + delta) % 1000;
    }

    public void render(SpriteBatch batch) {
        if (sprite != null) {
            int width = sprite.getWidth() / frameCount;
            int height = sprite.getHeight();
            float left = drawX(width);
            if (breathingIdle) {
                drawBreathingIdle(batch, left, width, height);
                return;
            }
            int frame = (int) (animationTime / 0.18f) % frameCount;
            batch.draw(sprite, left, y, width, height, frame * width, 0, width, height, flipX, false);
        }
    }

    private void drawBreathingIdle(SpriteBatch batch, float left, int width, int height) {
        int upperHeight = height / 2;
        int lowerHeight = height - upperHeight;
        float phase = (animationTime % BREATH_SECONDS) / BREATH_SECONDS;
        float breath = (1f - MathUtils.cos(phase * MathUtils.PI2)) * (BREATH_HEIGHT / 2f);
        // Stretch only the upper half of the first pose so the stance and feet stay fixed.
        batch.draw(sprite, left, y, width, lowerHeight, 0, upperHeight, width, lowerHeight, flipX, false);
        batch.draw(sprite, left, y + lowerHeight, width, upperHeight + breath,
                0, 0, width, upperHeight, flipX, false);
    }

    /** Left edge of the picture; a creature whose position is its centre overrides this. */
    protected float drawX(int frameWidth) {
        return x;
    }

    public String getName() {
        return name;
    }

    /** Texture ownership remains with AssetLoader. */
    public void setSprite(Texture sprite) { this.sprite = sprite; }

    public void setSpriteSheet(Texture sprite, int frames) {
        if (sprite == null || frames < 1) {
            throw new IllegalArgumentException("Sprite sheet and positive frame count are required.");
        }
        this.sprite = sprite;
        // A missing-image placeholder is a single frame, not a five-frame strip.
        frameCount = sprite.getWidth() % frames == 0 ? frames : 1;
        breathingIdle = false;
    }

    public void setIdleSpriteSheet(Texture sprite, int frames) {
        setSpriteSheet(sprite, frames);
        breathingIdle = true;
    }

    public boolean isNear(Player player) {
        return Math.abs(player.getX() - x) <= 100 && Math.abs(player.getY() - y) <= 96;
    }

    public float getX() { return x; }
    public float getY() { return y; }
}
