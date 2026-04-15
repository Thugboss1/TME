// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.world.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraftforge.common.EnumPlantType;
import slimeknights.tconstruct.world.TinkerWorld;
import net.minecraftforge.common.IPlantable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import slimeknights.mantle.block.EnumBlock;

public class BlockSlimeDirt extends EnumBlock<DirtType>
{
    public static PropertyEnum<DirtType> TYPE;
    
    public BlockSlimeDirt() {
        super(Material.field_151578_c, (PropertyEnum)BlockSlimeDirt.TYPE, (Class)DirtType.class);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabWorld);
        this.func_149711_c(0.55f);
        this.func_149672_a(SoundType.field_185859_l);
    }
    
    public boolean canSustainPlant(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, final BlockPos pos, @Nonnull final EnumFacing direction, final IPlantable plantable) {
        return plantable.getPlantType(world, pos) == TinkerWorld.slimePlantType || plantable.getPlantType(world, pos) == EnumPlantType.Plains;
    }
    
    static {
        BlockSlimeDirt.TYPE = (PropertyEnum<DirtType>)PropertyEnum.func_177709_a("type", (Class)DirtType.class);
    }
    
    public enum DirtType implements IStringSerializable, EnumBlock.IEnumMeta
    {
        GREEN, 
        BLUE, 
        PURPLE, 
        MAGMA;
        
        public final int meta;
        
        private DirtType() {
            this.meta = this.ordinal();
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public String func_176610_l() {
            return this.toString().toLowerCase(Locale.US);
        }
    }
}
