// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.blocks;

import binnie.botany.api.gardening.EnumSoilType;
import binnie.botany.api.gardening.IBlockSoil;
import java.util.Random;
import net.minecraft.creativetab.CreativeTabs;
import binnie.botany.core.BotanyCore;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import binnie.botany.CreativeTabBotany;
import net.minecraft.block.properties.PropertyEnum;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.BlockBush;

public class BlockPlant extends BlockBush implements IItemModelRegister
{
    public static final PropertyEnum<PlantType> PLANT_TYPE;
    
    public BlockPlant() {
        this.setRegistryName("plant");
        this.func_149647_a(CreativeTabBotany.INSTANCE);
        this.func_149675_a(true);
        this.func_149672_a(SoundType.field_185850_c);
    }
    
    public static boolean isWeed(final IBlockAccess world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        if (!(blockState.func_177230_c() instanceof BlockPlant)) {
            return false;
        }
        final PlantType type = (PlantType)blockState.func_177229_b((IProperty)BlockPlant.PLANT_TYPE);
        return type.isWeed();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (int i = 0; i < PlantType.values().length; ++i) {
            final PlantType type = PlantType.getType(i);
            manager.registerItemModel(item, i, type.func_176610_l());
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockPlant.PLANT_TYPE });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((PlantType)state.func_177229_b((IProperty)BlockPlant.PLANT_TYPE)).ordinal();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockPlant.PLANT_TYPE, (Comparable)PlantType.getType(meta));
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        return super.func_176196_c(worldIn, pos) || BotanyCore.getGardening().isSoil(worldIn.func_180495_p(pos).func_177230_c());
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs p_149666_2_, final NonNullList<ItemStack> subBlocks) {
        for (final PlantType type : PlantType.values()) {
            subBlocks.add((Object)type.get());
        }
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        final PlantType type = (PlantType)state.func_177229_b((IProperty)BlockPlant.PLANT_TYPE);
        if (rand.nextInt(4) == 0) {
            if (type == PlantType.WEEDS) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)BlockPlant.PLANT_TYPE, (Comparable)PlantType.WEEDS_LONG), 2);
            }
            else if (type == PlantType.WEEDS_LONG) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)BlockPlant.PLANT_TYPE, (Comparable)PlantType.WEEDS_VERY_LONG), 2);
            }
            else if (type == PlantType.DEAD_FLOWER) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)BlockPlant.PLANT_TYPE, (Comparable)PlantType.DECAYING_FLOWER), 2);
            }
            else if (type == PlantType.DECAYING_FLOWER) {
                world.func_175698_g(pos);
                return;
            }
        }
        if (rand.nextInt(6) == 0) {
            if (type == PlantType.WEEDS) {
                world.func_175698_g(pos);
            }
            else if (type == PlantType.WEEDS_LONG) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)BlockPlant.PLANT_TYPE, (Comparable)PlantType.WEEDS), 2);
            }
            else if (type == PlantType.WEEDS_VERY_LONG) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)BlockPlant.PLANT_TYPE, (Comparable)PlantType.WEEDS_LONG), 2);
            }
        }
        final Block below = world.func_180495_p(pos.func_177977_b()).func_177230_c();
        if (!BotanyCore.getGardening().isSoil(below)) {
            return;
        }
        final IBlockSoil soil = (IBlockSoil)below;
        if (rand.nextInt(3) != 0) {
            return;
        }
        if (type.isWeed()) {
            if (!soil.degrade(world, pos.func_177977_b(), EnumSoilType.LOAM)) {
                soil.degrade(world, pos.func_177977_b(), EnumSoilType.SOIL);
            }
        }
        else if (type == PlantType.DECAYING_FLOWER && !soil.fertilise(world, pos.func_177977_b(), EnumSoilType.LOAM)) {
            soil.fertilise(world, pos.func_177977_b(), EnumSoilType.FLOWERBED);
        }
    }
    
    public boolean func_176200_f(final IBlockAccess worldIn, final BlockPos pos) {
        return true;
    }
    
    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.XZ;
    }
    
    static {
        PLANT_TYPE = PropertyEnum.func_177709_a("plant_type", (Class)PlantType.class);
    }
}
