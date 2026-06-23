package net.killerkrow.achromatic.effects;

import net.killerkrow.achromatic.Achromatic;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModStatusEffects {

    public static final StatusEffect SLIGHTLYBLURRED = new SlightlyBlurred();
    public static final StatusEffect ROUGHLYBLURRED = new RoughlyBlurred();
    public static final StatusEffect OLD = new Old();
    public static final StatusEffect SEMIBLURRY = new SemiBlurry();
    public static final StatusEffect MORESEMIBLURRY = new MoreSemiBlurry();
    public static final StatusEffect CAPPED = new Capped();
    public static final StatusEffect ESOTERIC = new Esoteric();
    public static final StatusEffect COLORFUL = new Colorful();
    public static final StatusEffect OLDER = new Older();
    public static final StatusEffect CHROMATIC = new Chromatic();
    public static final StatusEffect COLORLESS = new Colorless();
    public static final StatusEffect REVERSAL = new Reversal();
    public static final StatusEffect GREEN = new Green();
    public static final StatusEffect INVERTED = new Inverted();
    public static final StatusEffect NOTCH = new Notch();
    public static final StatusEffect NINETEEN = new Nineteen();
    public static final StatusEffect SKETCHY = new Sketchy();
    public static final StatusEffect GLITCHY = new Glitchy();
    public static final StatusEffect OLDEY = new Oldey();
    public static final StatusEffect WEIRD = new Weird();
    public static final StatusEffect SPIDER = new Spider();
    public static final StatusEffect PARTY = new Party();

    public static void initialize() {
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "slightly_blurred"), SLIGHTLYBLURRED);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "roughly_blurred"), ROUGHLYBLURRED);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "old"), OLD);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "semi_blurry"), SEMIBLURRY);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "more_semi_blurry"), MORESEMIBLURRY);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "capped"), CAPPED);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "esoteric"), ESOTERIC);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "colorful"), COLORFUL);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "older"), OLDER);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "chromatic"), CHROMATIC);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "colorless"), COLORLESS);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "reversal"), REVERSAL);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "green"), GREEN);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "inverted"), INVERTED);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "notch"), NOTCH);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "nineteen"), NINETEEN);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "sketchy"), SKETCHY);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "glitchy"), GLITCHY);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "oldey"), OLDEY);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "weird"), WEIRD);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "spider"), SPIDER);
        Registry.register(Registries.STATUS_EFFECT, new Identifier(Achromatic.MOD_ID, "party"), PARTY);

        Achromatic.LOGGER.info("Registering Effects For " + Achromatic.MOD_ID);
    }

}