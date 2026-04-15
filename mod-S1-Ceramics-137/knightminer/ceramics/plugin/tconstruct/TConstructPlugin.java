// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.plugin.tconstruct;

import java.util.Iterator;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import knightminer.ceramics.blocks.BlockClayHard;
import slimeknights.tconstruct.shared.TinkerFluids;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.Item;
import slimeknights.tconstruct.library.smeltery.BucketCastingRecipe;
import slimeknights.tconstruct.library.smeltery.ICastingRecipe;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.smeltery.CastingRecipe;
import slimeknights.mantle.util.RecipeMatch;
import net.minecraft.item.ItemStack;
import knightminer.ceramics.items.ItemClayUnfired;
import knightminer.ceramics.Ceramics;
import net.minecraftforge.fluids.FluidStack;
import slimeknights.tconstruct.smeltery.TinkerSmeltery;
import net.minecraftforge.fml.common.registry.GameRegistry;
import knightminer.ceramics.library.Config;

public class TConstructPlugin
{
    public static void postInit() {
        if (Config.porcelainEnabled) {
            final ItemStack castIngot = GameRegistry.makeItemStack("tconstruct:cast_custom", 0, 1, (String)null);
            for (final FluidStack fluid : TinkerSmeltery.castCreationFluids) {
                TinkerRegistry.registerTableCasting((ICastingRecipe)new CastingRecipe(castIngot, RecipeMatch.of(new ItemStack(Ceramics.clayUnfired, 1, ItemClayUnfired.UnfiredType.PORCELAIN_BRICK.getMeta())), fluid, true, true));
            }
        }
        if (Config.bucketEnabled) {
            TinkerRegistry.registerTableCasting((ICastingRecipe)new BucketCastingRecipe(Ceramics.clayBucket) {
                public boolean matches(final ItemStack cast, final Fluid fluid) {
                    return cast.func_77973_b() == Ceramics.clayBucket && cast.func_77978_p() == null;
                }
            });
        }
        if (Config.armorEnabled) {
            final ItemStack castPlate = GameRegistry.makeItemStack("tconstruct:cast_custom", 3, 1, (String)null);
            if (!castPlate.func_190926_b()) {
                TinkerRegistry.registerTableCasting(new ItemStack(Ceramics.clayUnfired, 1, ItemClayUnfired.UnfiredType.CLAY_PLATE.getMeta()), castPlate, (Fluid)TinkerFluids.clay, 288);
                for (final FluidStack fluid : TinkerSmeltery.castCreationFluids) {
                    TinkerRegistry.registerTableCasting((ICastingRecipe)new CastingRecipe(castPlate, RecipeMatch.of(new ItemStack(Ceramics.clayUnfired, 1, ItemClayUnfired.UnfiredType.CLAY_PLATE.getMeta())), fluid, true, true));
                }
            }
            else {
                Ceramics.log.error("Failed to find Tinkers Construct cast item");
            }
        }
        if (Config.fancyBricksEnabled) {
            TinkerRegistry.registerBasinCasting((ICastingRecipe)new CastingRecipe(new ItemStack((Block)Ceramics.clayHard, 1, BlockClayHard.ClayTypeHard.LAVA_BRICKS.getMeta()), RecipeMatch.of(Blocks.field_150336_V), FluidRegistry.LAVA, 125, true, false));
        }
    }
}
