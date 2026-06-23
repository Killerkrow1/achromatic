package net.killerkrow.achromatic.utils;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.killerkrow.achromatic.Achromatic;
import net.killerkrow.achromatic.utils.items.*;
import net.minecraft.item.Item;
import net.minecraft.item.SpyglassItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item BASE_LENS = registerItem("base_lens",
            new SpyglassItem(new FabricItemSettings().maxCount(1)));

    public static final Item SLIGHTLY_BLURRED_LENS = registerItem("slightly_blurred_lens",
            new SlightlyBlurredLens(new FabricItemSettings().maxCount(1)));
    public static final Item ROUGHLY_BLURRED_LENS = registerItem("roughly_blurred_lens",
            new RoughlyBlurredLens(new FabricItemSettings().maxCount(1)));
    public static final Item OLD_LENS = registerItem("old_lens",
            new OldLens(new FabricItemSettings().maxCount(1)));
    public static final Item SEMI_BLURRY_LENS = registerItem("semi_blurry_lens",
            new SemiBlurryLens(new FabricItemSettings().maxCount(1)));
    public static final Item MORE_SEMI_BLURRY_LENS = registerItem("more_semi_blurry_lens",
            new MoreSemiBlurryLens(new FabricItemSettings().maxCount(1)));
    public static final Item CAPPED_LENS = registerItem("capped_lens",
            new CappedLens(new FabricItemSettings().maxCount(1)));
    public static final Item ESOTERIC_LENS = registerItem("esoteric_lens",
            new EsotericLens(new FabricItemSettings().maxCount(1)));
    public static final Item COLORFUL_LENS = registerItem("colorful_lens",
            new ColorfulLens(new FabricItemSettings().maxCount(1)));
    public static final Item OLDER_LENS = registerItem("older_lens",
            new OlderLens(new FabricItemSettings().maxCount(1)));
    public static final Item CHROMATIC_LENS = registerItem("chromatic_lens",
            new ChromaticLens(new FabricItemSettings().maxCount(1)));
    public static final Item COLORLESS_LENS = registerItem("colorless_lens",
            new ColorlessLens(new FabricItemSettings().maxCount(1)));
    public static final Item REVERSAL_LENS = registerItem("reversal_lens",
            new ReversalLens(new FabricItemSettings().maxCount(1)));
    public static final Item GREEN_LENS = registerItem("green_lens",
            new GreenLens(new FabricItemSettings().maxCount(1)));
    public static final Item INVERTED_LENS = registerItem("inverted_lens",
            new InvertedLens(new FabricItemSettings().maxCount(1)));
    public static final Item NOTCH_LENS = registerItem("notch_lens",
            new NotchLens(new FabricItemSettings().maxCount(1)));
    public static final Item NINETEEN_LENS = registerItem("nineteen_lens",
            new NineteenLens(new FabricItemSettings().maxCount(1)));
    public static final Item SKETCHY_LENS = registerItem("sketchy_lens",
            new SketchyLens(new FabricItemSettings().maxCount(1)));
    public static final Item GLITCHY_LENS = registerItem("glitchy_lens",
            new GlitchyLens(new FabricItemSettings().maxCount(1)));
    public static final Item OLDEY_LENS = registerItem("oldey_lens",
            new OldeyLens(new FabricItemSettings().maxCount(1)));
    public static final Item WEIRD_LENS = registerItem("weird_lens",
            new WeirdLens(new FabricItemSettings().maxCount(1)));
    public static final Item SPIDER_LENS = registerItem("spider_lens",
            new SpiderLens(new FabricItemSettings().maxCount(1)));
    public static final Item PARTY_LENS = registerItem("party_lens",
            new PartyLens(new FabricItemSettings().maxCount(1)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(Achromatic.MOD_ID, name), item);
    }

    public static void registerModItems() {
        Achromatic.LOGGER.info("Registering Mod Items for " + Achromatic.MOD_ID);

    }
}
