// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon.multiblock.component;

import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.properties.PropertyEnum;

public class ColorSwitchingComponent extends MultiblockComponent
{
    private final PropertyEnum<EnumDyeColor> colorProp;
    
    public ColorSwitchingComponent(final BlockPos relPos, final Block block, final PropertyEnum<EnumDyeColor> colorProp) {
        super(relPos, block.func_176223_P());
        this.colorProp = colorProp;
    }
    
    @Override
    public IBlockState getBlockState() {
        return this.state.func_177226_a((IProperty)this.colorProp, (Comparable)EnumDyeColor.func_176764_b((int)(BotaniaAPI.internalHandler.getWorldElapsedTicks() / 20L) % 16));
    }
    
    @Override
    public boolean matches(final World world, final BlockPos pos) {
        return world.func_180495_p(pos).func_177230_c() == this.getBlockState().func_177230_c();
    }
    
    @Override
    public MultiblockComponent copy() {
        return new ColorSwitchingComponent(this.getRelativePosition(), this.getBlockState().func_177230_c(), this.colorProp);
    }
}
