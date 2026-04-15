// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.stairs.living;

import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.LivingWoodVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.common.block.decor.stairs.BlockLivingStairs;

public class BlockLivingwoodPlankStairs extends BlockLivingStairs
{
    public BlockLivingwoodPlankStairs() {
        super(ModBlocks.livingwood.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.LIVINGWOOD_VARIANT, (Comparable)LivingWoodVariant.PLANKS));
    }
}
