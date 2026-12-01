package com.cupids.curseoftheforest.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Dialogue state can be tested without graphics; drawing resources are allocated on show. */
public class CutScene extends ScreenAdapter {
    private final String[] lines;
    private final Map<String, TextureRegion> portraits = new LinkedHashMap<>();
    private final Map<String, Texture> characters = new LinkedHashMap<>();
    private int currentIndex;
    private final Texture background;
    private SpriteBatch batch;
    private BitmapFont font;
    private Runnable onFinished;
    private float blink;

    public CutScene(String[] lines, Texture background) {
        this.lines = Objects.requireNonNull(lines, "lines").clone();
        for (String line : this.lines) {
            if (line == null || line.isBlank()) throw new IllegalArgumentException("Dialogue cannot be blank.");
        }
        this.background = background;
    }

    public void advance() { if (!isFinished()) currentIndex++; }

    /**
     * Runs {@code action} once, on the frame the last line is dismissed. The scene draws nothing
     * after that, so the action may switch screens and dispose this scene.
     */
    public void setOnFinished(Runnable action) { onFinished = action; }
    /** Associates a speaker name with the portrait shown on that speaker's dialogue lines. */
    public void setPortrait(String speaker, TextureRegion portrait) {
        speaker = Objects.requireNonNull(speaker, "speaker");
        portrait = Objects.requireNonNull(portrait, "portrait");
        portraits.put(speaker, portrait);
        Texture texture = portrait.getTexture();
        if (texture.getHeight() == 64 && texture.getWidth() >= 64) {
            characters.put(speaker, texture);
        }
    }
    public String getCurrentLine() { return isFinished() ? "" : lines[currentIndex]; }

    @Override
    public void show() {
        if (batch == null) { batch = new SpriteBatch(); font = Theme.font(Theme.Size.TALK); }
    }

    @Override
    public void render(float delta) {
        if (batch == null) show();
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            currentIndex = lines.length;
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)
                || Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            advance();
        }
        if (isFinished() && onFinished != null) {
            Runnable action = onFinished;
            onFinished = null;
            action.run();
            return;
        }
        blink = (blink + delta) % 1000f;
        ScreenUtils.clear(Theme.NIGHT);
        MenuText.begin(batch);
        if (background != null) batch.draw(background, 0, 0, 960, 540);
        String line = getCurrentLine();
        drawCharacters(batch, speakerFor(line));
        // Caption in the talk-box frame along the bottom.
        UiSkin.frame(batch, UiSkin.Frame.TALKBOX, 40, 32, 880, 116);
        UiSkin.frame(batch, UiSkin.Frame.PANEL, 758, 494, 184, 30);
        Theme.textCentred(batch, Theme.Size.SMALL, "[ESC] Skip", 850, 514, Theme.GOLD);
        TextureRegion portrait = portraits.get(speakerFor(line));
        float textX = 72;
        float textWidth = 816;
        if (portrait != null) {
            UiSkin.frame(batch, UiSkin.Frame.PORTRAIT, 52, 50, 80, 80);
            batch.draw(portrait, 60, 58, 64, 64);
            textX = 152;
            textWidth = 736;
        }
        font.setColor(Theme.PAPER);
        font.draw(batch, line, textX, 130, textWidth, Align.left, true);
        Theme.textRight(batch, Theme.Size.BODY, "[ENTER] continue", 880, 58, Theme.GOLD);
        if ((int) (blink * 2) % 2 == 0) {
            UiSkin.triangle(batch, Theme.GOLD, 888, 52);
        }
        batch.end();
    }

    private void drawCharacters(SpriteBatch batch, String speaker) {
        Texture left = characters.get(speaker);
        String leftName = speaker;
        if (left == null && !characters.isEmpty()) {
            Map.Entry<String, Texture> first = characters.entrySet().iterator().next();
            leftName = first.getKey();
            left = first.getValue();
        }

        Texture right = null;
        for (Map.Entry<String, Texture> entry : characters.entrySet()) {
            if (!entry.getKey().equals(leftName)) {
                right = entry.getValue();
                break;
            }
        }
        if (left != null) {
            batch.draw(left, 0, 32, 320, 320, 0, 0, 64, 64, true, false);
        }
        if (right != null) {
            batch.draw(right, 640, 32, 320, 320, 0, 0, 64, 64, false, false);
        }
    }

    public boolean isFinished() { return currentIndex >= lines.length; }

    private static String speakerFor(String line) {
        int separator = line.indexOf(':');
        return separator > 0 ? line.substring(0, separator).trim() : "";
    }

    @Override
    public void dispose() {
        if (batch != null) { batch.dispose(); batch = null; font = null; } // the font belongs to Theme
        // Background is shared and disposed by AssetLoader.
    }

    public static String[] intro() {
        return new String[] {
            "Dayo dreams of a dark forest. In the darkness, he sees a purple moon necklace.",
            "A whisper: Come...",
            "Dayo wakes with a start, drenched in sweat. The whisper stays with him."
        };
    }

    public static String[] flashbackOne() {
        return new String[] {
            "Dayo remembers Lola Pacita's advice: ask permission before crossing another's home.",
            "Dayo: Tabi-tabi po. I mean no harm."
        };
    }

    public static String[] flashbackTwo() {
        return new String[] {
            "Fifteen years ago, Dayo would wander into the Narra Forest by San Nicolas.",
            "The villagers called it the Golden Forest. Fireflies lit the paths at night.",
            "There he met Luna. He thought she was another child from the village.",
            "They became best friends. Luna showed him the creatures that lived in the forest.",
            "When it was time to go home, they promised to meet again at the mango tree.",
            "Luna broke open a purple gem, tied it to a cord, and gave Dayo the necklace as a promise.",
            "The next time Dayo came to the forest, he heard shouting.",
            "Men with pitchforks and torches ran past him.",
            "Men: Burn the witch! [Sunugin ang mangkukulam!]",
            "Flames rose through the trees. Someone in a hood pulled Dayo away.",
            "His family fled San Nicolas, and he never made it back to the mango tree."
        };
    }

    public static String[] serenade() {
        return serenade(false);
    }

    public static String[] serenade(boolean hasGuitarStrings) {
        List<String> lines = new ArrayList<>();
        lines.add("Dayo takes out his Lumang Gitara.");
        if (hasGuitarStrings) {
            lines.add("The Kwerdas ng Gitara ring clear as Dayo strums the new strings.");
        }
        lines.add("Dayo: Luna, this harana is for you.");
        lines.add("Dayo begins to sing. Under the moonlight, Luna joins him in a duet.");
        return lines.toArray(String[]::new);
    }

    public static String[] ending() {
        return new String[] {
            "The fog clears as the curse lifts from the Narra Forest.",
            "Fireflies return to light the paths until the sun rises over San Nicolas."
        };
    }
}
