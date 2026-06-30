package io5533.demodisable.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.main.GameConfig;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class DisableDemo {
	@Final @Shadow @Mutable
	private boolean demo;

	@Inject(method = "<init>", at = @At("TAIL"))
	public final void init(GameConfig gameConfig, CallbackInfo ci){
		demo = false;
	}
}