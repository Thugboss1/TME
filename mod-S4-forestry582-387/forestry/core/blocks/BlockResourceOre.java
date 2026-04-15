// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import java.util.Iterator;
import net.minecraft.creativetab.CreativeTabs;
import forestry.core.ModuleCore;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.MathHelper;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import forestry.core.CreativeTabForestry;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.Block;

public class BlockResourceOre extends Block implements IItemModelRegister, IBlockWithMeta
{
    public static final PropertyEnum<EnumResourceType> ORE_RESOURCES;
    
    public BlockResourceOre() {
        super(Material.field_151576_e);
        this.func_149711_c(3.0f);
        this.func_149752_b(5.0f);
        this.func_149647_a(CreativeTabForestry.tabForestry);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockResourceOre.ORE_RESOURCES, (Comparable)EnumResourceType.APATITE));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockResourceOre.ORE_RESOURCES });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumResourceType)state.func_177229_b((IProperty)BlockResourceOre.ORE_RESOURCES)).getMeta();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockResourceOre.ORE_RESOURCES, (Comparable)EnumResourceType.VALUES[meta]);
    }
    
    public int getExpDrop(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int fortune) {
        final Random rand = (world instanceof World) ? ((World)world).field_73012_v : new Random();
        if (state.func_177229_b((IProperty)BlockResourceOre.ORE_RESOURCES) == EnumResourceType.APATITE) {
            return MathHelper.func_76136_a(rand, 1, 4);
        }
        return super.getExpDrop(state, world, pos, fortune);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final EnumResourceType type = (EnumResourceType)state.func_177229_b((IProperty)BlockResourceOre.ORE_RESOURCES);
        switch (type) {
            case APATITE: {
                int fortuneModifier = BlockResourceOre.RANDOM.nextInt(fortune + 2) - 1;
                if (fortuneModifier < 0) {
                    fortuneModifier = 0;
                }
                final int amount = (2 + BlockResourceOre.RANDOM.nextInt(5)) * (fortuneModifier + 1);
                if (amount > 0) {
                    drops.add((Object)ModuleCore.getItems().apatite.getItemStack(amount));
                    break;
                }
                break;
            }
            case TIN: {
                drops.add((Object)new ItemStack((Block)this, 1, this.func_180651_a(state)));
                break;
            }
            case COPPER: {
                drops.add((Object)new ItemStack((Block)this, 1, this.func_180651_a(state)));
                break;
            }
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final EnumResourceType resourceType : BlockResourceOre.ORE_RESOURCES.func_177700_c()) {
            list.add((Object)this.get(resourceType, 1));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0, "ores/apatite");
        manager.registerItemModel(item, 1, "ores/copper");
        manager.registerItemModel(item, 2, "ores/tin");
    }
    
    public ItemStack get(final EnumResourceType type, final int amount) {
        return new ItemStack((Block)this, amount, type.getMeta());
    }
    
    public String getNameFromMeta(final int meta) {
        final EnumResourceType resourceType = (EnumResourceType)this.func_176203_a(meta).func_177229_b((IProperty)BlockResourceOre.ORE_RESOURCES);
        return resourceType.func_176610_l();
    }
    
    static {
        ORE_RESOURCES = PropertyEnum.func_177708_a("resource", (Class)EnumResourceType.class, input -> input != null && input.hasOre());
    }
}
