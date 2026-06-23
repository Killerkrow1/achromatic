package net.killerkrow.achromatic.mixin;

import net.killerkrow.achromatic.effects.ModStatusEffects;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
	@Shadow
	public abstract void loadPostProcessor(Identifier id);

	private static final Identifier SLIGHTLYBLURRED = new Identifier("minecraft", "shaders/post/antialias.json");
	private static final Identifier ROUGHLYBLURRED = new Identifier("minecraft", "shaders/post/art.json");
	private static final Identifier OLD = new Identifier("minecraft", "shaders/post/bits.json");
	private static final Identifier SEMIBLURRY = new Identifier("minecraft", "shaders/post/blobs.json");
	private static final Identifier MORESEMIBLURRY = new Identifier("minecraft", "shaders/post/blobs2.json");
	private static final Identifier CAPPED = new Identifier("minecraft", "shaders/post/blur.json");
	private static final Identifier ESOTERIC = new Identifier("minecraft", "shaders/post/bumpy.json");
	private static final Identifier COLORFUL = new Identifier("minecraft", "shaders/post/color_convolve.json");
	private static final Identifier OLDER = new Identifier("minecraft", "shaders/post/creeper.json");
	private static final Identifier CHROMATIC = new Identifier("minecraft", "shaders/post/deconverge.json");
	private static final Identifier COLORLESS = new Identifier("minecraft", "shaders/post/desaturate.json");
	private static final Identifier REVERSAL = new Identifier("minecraft", "shaders/post/flip.json");
	private static final Identifier GREEN = new Identifier("minecraft", "shaders/post/green.json");
	private static final Identifier INVERTED = new Identifier("minecraft", "shaders/post/invert.json");
	private static final Identifier NOTCH = new Identifier("minecraft", "shaders/post/notch.json");
	private static final Identifier NINETEEN = new Identifier("minecraft", "shaders/post/ntsc.json");
	private static final Identifier SKETCHY = new Identifier("minecraft", "shaders/post/pencil.json");
	private static final Identifier GLITCHY = new Identifier("minecraft", "shaders/post/phosphor.json");
	private static final Identifier OLDEY = new Identifier("minecraft", "shaders/post/scan_pincushion.json");
	private static final Identifier WEIRD = new Identifier("minecraft", "shaders/post/sobel.json");
	private static final Identifier SPIDER = new Identifier("minecraft", "shaders/post/spider.json");
	private static final Identifier PARTY = new Identifier("minecraft", "shaders/post/wobble.json");

	@Inject(method = "render", at = @At("HEAD"))
	private void applyShaderOnEffect(float tickDelta, long startTime, boolean tick, CallbackInfo ci) {
		MinecraftClient client = MinecraftClient.getInstance();

		if (client.player != null) {
			// Do you have my poitionous effects?
			boolean SlightlyBlurred = client.player.hasStatusEffect(ModStatusEffects.SLIGHTLYBLURRED);
			boolean RoughlyBlurred = client.player.hasStatusEffect(ModStatusEffects.ROUGHLYBLURRED);
			boolean Old = client.player.hasStatusEffect(ModStatusEffects.OLD);
			boolean SemiBlurry = client.player.hasStatusEffect(ModStatusEffects.SEMIBLURRY);
			boolean MoreSemiBlurry = client.player.hasStatusEffect(ModStatusEffects.MORESEMIBLURRY);
			boolean Capped = client.player.hasStatusEffect(ModStatusEffects.CAPPED);
			boolean Esoteric = client.player.hasStatusEffect(ModStatusEffects.ESOTERIC);
			boolean Colorful = client.player.hasStatusEffect(ModStatusEffects.COLORFUL);
			boolean Older = client.player.hasStatusEffect(ModStatusEffects.OLDER);
			boolean Chromatic = client.player.hasStatusEffect(ModStatusEffects.CHROMATIC);
			boolean Colorless = client.player.hasStatusEffect(ModStatusEffects.COLORLESS);
			boolean Reversal = client.player.hasStatusEffect(ModStatusEffects.REVERSAL);
			boolean Green = client.player.hasStatusEffect(ModStatusEffects.GREEN);
			boolean Inverted = client.player.hasStatusEffect(ModStatusEffects.INVERTED);
			boolean Notch = client.player.hasStatusEffect(ModStatusEffects.NOTCH);
			boolean Nineteen = client.player.hasStatusEffect(ModStatusEffects.NINETEEN);
			boolean Sketchy = client.player.hasStatusEffect(ModStatusEffects.SKETCHY);
			boolean Glitchy = client.player.hasStatusEffect(ModStatusEffects.GLITCHY);
			boolean Oldey = client.player.hasStatusEffect(ModStatusEffects.OLDEY);
			boolean Weird = client.player.hasStatusEffect(ModStatusEffects.WEIRD);
			boolean Spider = client.player.hasStatusEffect(ModStatusEffects.SPIDER);
			boolean Party = client.player.hasStatusEffect(ModStatusEffects.PARTY);

			boolean hasShader = client.gameRenderer.getPostProcessor() != null;

			if (SlightlyBlurred && !hasShader) {
				// THIS WILL APPLY THE SHADER
				loadPostProcessor(SLIGHTLYBLURRED);
			} else if (RoughlyBlurred && !hasShader) {
				loadPostProcessor(ROUGHLYBLURRED);
			} else if (Old && !hasShader) {
				loadPostProcessor(OLD);
			} else if (SemiBlurry && !hasShader) {
				loadPostProcessor(SEMIBLURRY);
			} else if (MoreSemiBlurry && !hasShader) {
				loadPostProcessor(MORESEMIBLURRY);
			} else if (Capped && !hasShader) {
				loadPostProcessor(CAPPED);
			} else if (Esoteric && !hasShader) {
				loadPostProcessor(ESOTERIC);
			} else if (Colorful && !hasShader) {
				loadPostProcessor(COLORFUL);
			} else if (Older && !hasShader) {
				loadPostProcessor(OLDER);
			} else if (Chromatic && !hasShader) {
				loadPostProcessor(CHROMATIC);
			} else if (Colorless && !hasShader) {
				loadPostProcessor(COLORLESS);
			} else if (Reversal && !hasShader) {
				loadPostProcessor(REVERSAL);
			} else if (Green && !hasShader) {
				loadPostProcessor(GREEN);
			} else if (Inverted && !hasShader) {
				loadPostProcessor(INVERTED);
			} else if (Notch && !hasShader) {
				loadPostProcessor(NOTCH);
			} else if (Nineteen && !hasShader) {
				loadPostProcessor(NINETEEN);
			} else if (Sketchy && !hasShader) {
				loadPostProcessor(SKETCHY);
			} else if (Glitchy && !hasShader) {
				loadPostProcessor(GLITCHY);
			} else if (Oldey && !hasShader) {
				loadPostProcessor(OLDEY);
			} else if (Weird && !hasShader) {
				loadPostProcessor(WEIRD);
			} else if (Spider && !hasShader) {
				loadPostProcessor(SPIDER);
			} else if (Party && !hasShader) {
				loadPostProcessor(PARTY);
			} else if (!SlightlyBlurred && !RoughlyBlurred && !Old && !SemiBlurry && !MoreSemiBlurry &&
					!Capped && !Esoteric && !Colorful && !Older && !Chromatic && !Colorless && !Reversal
					&& !Green && !Inverted && !Notch && !Nineteen && !Sketchy && !Glitchy && !Oldey && !Weird
					&& !Spider && !Party && hasShader) {
				// If they no no have it, they no no have shader, we don't give away our shaders for free
				client.gameRenderer.disablePostProcessor();
			}
		}
	}
}