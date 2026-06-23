package net.killerkrow.achromatic.utils;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.killerkrow.achromatic.Achromatic;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final ItemGroup ACHRROMATIC_TAG = Registry.register(Registries.ITEM_GROUP,
            new Identifier(Achromatic.MOD_ID, "base_lens"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.achromatic"))
                    .icon(() -> new ItemStack(ModItems.BASE_LENS)).entries((displayContext, entries) -> {
                        entries.add(ModItems.BASE_LENS);
                        entries.add(ModItems.SLIGHTLY_BLURRED_LENS);
                        entries.add(ModItems.ROUGHLY_BLURRED_LENS);
                        entries.add(ModItems.OLD_LENS);
                        entries.add(ModItems.SEMI_BLURRY_LENS);
                        entries.add(ModItems.MORE_SEMI_BLURRY_LENS);
                        entries.add(ModItems.CAPPED_LENS);
                        entries.add(ModItems.ESOTERIC_LENS);
                        entries.add(ModItems.COLORFUL_LENS);
                        entries.add(ModItems.OLDER_LENS);
                        entries.add(ModItems.CHROMATIC_LENS);
                        entries.add(ModItems.COLORLESS_LENS);
                        entries.add(ModItems.REVERSAL_LENS);
                        entries.add(ModItems.GREEN_LENS);
                        entries.add(ModItems.INVERTED_LENS);
                        entries.add(ModItems.NOTCH_LENS);
                        entries.add(ModItems.NINETEEN_LENS);
                        entries.add(ModItems.SKETCHY_LENS);
                        entries.add(ModItems.GLITCHY_LENS);
                        entries.add(ModItems.OLDEY_LENS);
                        entries.add(ModItems.WEIRD_LENS);
                        entries.add(ModItems.SPIDER_LENS);
                        entries.add(ModItems.PARTY_LENS);
                    }).build());

    public static void registerItemGroups() {
        Achromatic.LOGGER.info("Registering Item Groups for " + Achromatic.MOD_ID);
    }
}

