package net.killerkrow.achromatic.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.killerkrow.achromatic.Achromatic;
import net.killerkrow.achromatic.utils.ModItems;
import net.minecraft.block.Blocks;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

import java.util.function.Consumer;

public class ModRecipeProvider extends FabricRecipeProvider {

    public ModRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.BASE_LENS)
                .pattern(" S ")
                .pattern(" AS")
                .pattern("N  ")
                .input('A', Items.SPYGLASS)
                .input('S', Items.STRING)
                .input('N', Blocks.SAND)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "base_lens"));

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.SLIGHTLY_BLURRED_LENS)
                .pattern(" N ")
                .pattern(" BN")
                .pattern("N  ")
                .input('B', ModItems.BASE_LENS)
                .input('N', Blocks.SAND)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "slightly_blurred_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ROUGHLY_BLURRED_LENS)
                .pattern(" NN")
                .pattern(" BN")
                .pattern("N  ")
                .input('B', ModItems.BASE_LENS)
                .input('N', Blocks.SAND)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "roughly_blurred_lens_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.OLD_LENS)
                .pattern(" N ")
                .pattern(" BN")
                .pattern("N  ")
                .input('B', ModItems.BASE_LENS)
                .input('N', Blocks.SAND)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "old_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.SEMI_BLURRY_LENS)
                .pattern(" N ")
                .pattern(" B ")
                .pattern("N  ")
                .input('B', ModItems.BASE_LENS)
                .input('N', Blocks.SAND)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "semi_blurry_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.MORE_SEMI_BLURRY_LENS)
                .pattern("   ")
                .pattern(" B ")
                .pattern("N  ")
                .input('B', ModItems.BASE_LENS)
                .input('N', Blocks.SAND)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "more_semi_blurry_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.CAPPED_LENS)
                .pattern(" S ")
                .pattern(" BS")
                .pattern("   ")
                .input('B', ModItems.BASE_LENS)
                .input('S', Items.BLACK_DYE)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "capped_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.ESOTERIC_LENS)
                .pattern(" S ")
                .pattern(" BS")
                .pattern("S  ")
                .input('B', ModItems.BASE_LENS)
                .input('S', Blocks.STONE_BRICK_SLAB)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "esoteric_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.COLORFUL_LENS)
                .pattern("SSS")
                .pattern("SBS")
                .pattern("SSS")
                .input('B', ModItems.BASE_LENS)
                .input('S', Items.RED_DYE)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "colorful_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.OLDER_LENS)
                .pattern(" S ")
                .pattern(" BS")
                .pattern("N  ")
                .input('B', ModItems.BASE_LENS)
                .input('S', Blocks.GRAVEL)
                .input('N', Blocks.SAND)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "older_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.CHROMATIC_LENS)
                .pattern(" N ")
                .pattern(" BN")
                .pattern("N  ")
                .input('B', ModItems.BASE_LENS)
                .input('N', Blocks.GLASS)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "chromatic_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.COLORLESS_LENS)
                .pattern(" S ")
                .pattern(" BS")
                .pattern("N  ")
                .input('B', ModItems.BASE_LENS)
                .input('S', Blocks.GRAVEL)
                .input('N', Blocks.SAND)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "colorless_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.REVERSAL_LENS)
                .pattern(" S ")
                .pattern(" BS")
                .pattern("   ")
                .input('B', ModItems.BASE_LENS)
                .input('S', Items.RECOVERY_COMPASS)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "reversal_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.GREEN_LENS)
                .pattern("GGG")
                .pattern("GBG")
                .pattern("GGG")
                .input('B', ModItems.BASE_LENS)
                .input('G', Items.GREEN_DYE)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "green_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.INVERTED_LENS)
                .pattern(" S ")
                .pattern(" BS")
                .pattern("N  ")
                .input('B', ModItems.BASE_LENS)
                .input('S', Items.COMPASS)
                .input('N', Items.CLOCK)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "inverted_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.NOTCH_LENS)
                .pattern(" S ")
                .pattern(" BS")
                .pattern("N  ")
                .input('B', ModItems.BASE_LENS)
                .input('S', Items.GOLDEN_APPLE)
                .input('N', Items.ENCHANTED_GOLDEN_APPLE)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "notch_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.NINETEEN_LENS)
                .pattern(" S ")
                .pattern("SBS")
                .pattern(" S ")
                .input('B', ModItems.BASE_LENS)
                .input('S', Items.GUNPOWDER)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "nineteen_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.SKETCHY_LENS)
                .pattern(" S ")
                .pattern(" BS")
                .pattern("S  ")
                .input('B', ModItems.BASE_LENS)
                .input('S', Items.PAPER)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "sketchy_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.GLITCHY_LENS)
                .pattern(" S ")
                .pattern(" BS")
                .pattern("S  ")
                .input('B', ModItems.BASE_LENS)
                .input('S', Items.NETHER_STAR)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "glitchy_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.OLDEY_LENS)
                .pattern(" S ")
                .pattern(" BS")
                .pattern("N  ")
                .input('B', ModItems.BASE_LENS)
                .input('S', Items.STRING)
                .input('N', Items.GUNPOWDER)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "oldey_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.WEIRD_LENS)
                .pattern(" S ")
                .pattern(" BS")
                .pattern("N  ")
                .input('B', ModItems.BASE_LENS)
                .input('S', Items.DIAMOND)
                .input('N', Blocks.CRYING_OBSIDIAN)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "weird_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.SPIDER_LENS)
                .pattern(" S ")
                .pattern(" BS")
                .pattern("   ")
                .input('B', ModItems.BASE_LENS)
                .input('S', Items.SPIDER_EYE)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "spider_lens"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.PARTY_LENS)
                .pattern(" E ")
                .pattern("RBR")
                .pattern(" E ")
                .input('B', ModItems.BASE_LENS)
                .input('R', Items.EMERALD)
                .input('E', Items.REDSTONE)
                .criterion(hasItem(ModItems.BASE_LENS), conditionsFromItem(ModItems.BASE_LENS))
                .offerTo(exporter, new Identifier(Achromatic.MOD_ID, "party_lens"));

    }
}