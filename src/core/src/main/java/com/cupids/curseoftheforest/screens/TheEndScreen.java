package com.cupids.curseoftheforest.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.cupids.curseoftheforest.ForestGame;

import java.util.List;

/** Closing credits after Stage 5. Enter or Esc returns to the main menu. */
public class TheEndScreen extends ScreenAdapter {
    /** One team member and what they built, shown as a name line and a smaller role line. */
    public record Credit(String name, String role) {
        public Credit {
            if (name == null || name.isBlank()) throw new IllegalArgumentException("A credit needs a name.");
        }
    }

    public static final List<Credit> CREDITS = List.of(
            new Credit("Jairus Matthew M. Baldesco", "Lead | Core, Player, Stage 3"),
            new Credit("Johndel M. Cuentas", "Items, Shop | Stages 1-2"),
            new Credit("Phebe A. De Galicia", "HUD, Cutscenes | Stages 4-5"));

    private final ForestGame game;
    private Texture backdrop;

    public TheEndScreen(ForestGame game) {
        this.game = game;
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER) || Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.toMainMenu();
            return;
        }

        ScreenUtils.clear(Theme.NIGHT);
        if (backdrop == null) {
            backdrop = Theme.loadBackdrop(game.getAssetLoader(), "images/backgrounds/ending.png");
        }
        SpriteBatch batch = game.getBatch();
        MenuText.begin(batch);
        Theme.drawBackdrop(batch, backdrop);
        float top = ForestGame.WORLD_HEIGHT;
        Theme.title(batch, Theme.Size.HUGE, "The End", 480, top - 40, Theme.GOLD);
        UiSkin.frame(batch, UiSkin.Frame.PANEL, 204, top - 456, 552, 312);
        Theme.textCentred(batch, Theme.Size.HEADING, "Curse of the Forest", 480, top - 160, Theme.GOLD);
        Theme.textCentred(batch, Theme.Size.BODY, "Harana sa Dilim", 480, top - 192, Theme.PAPER);
        Theme.rect(batch, Theme.GOLD, 240, top - 222, 480, 4);
        Theme.textCentred(batch, Theme.Size.TALK, "Team CUPIDS", 480, top - 234, Theme.PAPER);
        float y = top - 270;
        for (Credit credit : CREDITS) {
            Theme.textCentred(batch, Theme.Size.TALK, credit.name(), 480, y, Theme.PAPER);
            Theme.textCentred(batch, Theme.Size.SMALL, credit.role(), 480, y - 26, Theme.MUTED);
            y -= 52;
        }
        Theme.textCentred(batch, Theme.Size.SMALL, "BatStateU | CS-2103 | OOP 101", 480, top - 424, Theme.MUTED);
        MenuText.button(batch, "[ENTER] Main menu", 476, 296, true);
        batch.end();
    }
}
