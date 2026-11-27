package com.infiniteinfinity;

import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class JokeScreen extends Screen {
	private static final Identifier IMAGE = Identifier.of("infinite_infinity", "textures/gui/joke_screen.png");
	private static final int IMG_W = 979;
	private static final int IMG_H = 584;

	private final Screen parent;

	public JokeScreen(Screen parent) {
		super(Text.literal("Infinite Infinity"));
		this.parent = parent;
	}

	@Override
	public boolean shouldCloseOnEsc() {
		return false; // ESC nie zamyka ekranu
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		context.fill(0, 0, this.width, this.height, 0xFF000000);

		// Wyrazny napis, ze to zart - zeby nikt sie nie przestraszyl.
		context.drawCenteredTextWithShadow(this.textRenderer,
				Text.literal("TO TYLKO ZART! Zadne pliki nie zostaly zaszyfrowane."),
				this.width / 2, 6, 0xFF55FF55);
		context.drawCenteredTextWithShadow(this.textRenderer,
				Text.literal("Aby zamknac gre: Alt+F4 lub Menedzer zadan"),
				this.width / 2, 17, 0xFFFFFF55);

		int top = 32;
		int bottom = 8;
		double availW = this.width * 0.95;
		double availH = this.height - top - bottom;
		double scale = Math.min(availW / IMG_W, availH / IMG_H);
		int w = (int) (IMG_W * scale);
		int h = (int) (IMG_H * scale);
		int x = (this.width - w) / 2;
		int y = top + (int) ((availH - h) / 2);

		context.drawTexture(RenderPipelines.GUI_TEXTURED, IMAGE, x, y, 0f, 0f, w, h, IMG_W, IMG_H, IMG_W, IMG_H);

		super.render(context, mouseX, mouseY, delta);
	}

	@Override
	public void close() {
		// Celowo puste - ekran zamyka sie tylko razem z gra.
	}
}
