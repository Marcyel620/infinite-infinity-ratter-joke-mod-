package com.infiniteinfinity;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.gui.screen.TitleScreen;

public class InfiniteInfinityClient implements ClientModInitializer {
	private static boolean shown = false;

	@Override
	public void onInitializeClient() {
		// Pokaz zartobliwy ekran raz, gdy pojawi sie menu glowne.
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (!shown && client.currentScreen instanceof TitleScreen title) {
				shown = true;
				client.setScreen(new JokeScreen(title));
			}
		});
	}
}
