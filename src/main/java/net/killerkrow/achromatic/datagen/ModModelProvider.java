package net.killerkrow.achromatic.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.killerkrow.achromatic.utils.ModItems;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.BASE_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.SLIGHTLY_BLURRED_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.ROUGHLY_BLURRED_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.OLD_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.SEMI_BLURRY_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.MORE_SEMI_BLURRY_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.CAPPED_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.ESOTERIC_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.COLORFUL_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.OLDER_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.CHROMATIC_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.COLORLESS_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.REVERSAL_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.GREEN_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.INVERTED_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.NOTCH_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.NINETEEN_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.SKETCHY_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.GLITCHY_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.OLDEY_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.WEIRD_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.SPIDER_LENS, Models.GENERATED);
        itemModelGenerator.register(ModItems.PARTY_LENS, Models.GENERATED);
    }
}
