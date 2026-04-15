// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import forestry.core.ModuleCore;
import net.minecraft.init.Items;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import forestry.api.core.IItemModelRegister;
import forestry.api.core.IStateMapperRegister;
import net.minecraft.block.Block;

public class BlockAsh extends Block implements IStateMapperRegister, IItemModelRegister
{
    public static final PropertyInteger AMOUNT;
    private final int startAmount;
    
    public BlockAsh(final int startAmount) {
        super(Material.field_151578_c, MapColor.field_151646_E);
        this.func_149672_a(SoundType.field_185855_h);
        this.setHarvestLevel("shovel", 0);
        this.startAmount = startAmount;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockAsh.AMOUNT });
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (int i = 0; i < 16; ++i) {
            manager.registerItemModel(item, i, "ash_block");
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockAsh.AMOUNT);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockAsh.AMOUNT, (Comparable)meta);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final Random rand = (world instanceof World) ? ((World)world).field_73012_v : new Random();
        int amount = this.startAmount + (int)state.func_177229_b((IProperty)BlockAsh.AMOUNT);
        if (amount > 0) {
            if (fortune > 0) {
                amount += rand.nextInt(1 + fortune);
            }
            drops.add((Object)new ItemStack(Items.field_151044_h, amount, 1));
            drops.add((Object)new ItemStack((Item)ModuleCore.getItems().ash, 1 + rand.nextInt(amount / 4)));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMapperBase() {
            protected ModelResourceLocation func_178132_a(final IBlockState state) {
                return new ModelResourceLocation("forestry:ash_block", "normal");
            }
        });
    }
    
    static {
        AMOUNT = PropertyInteger.func_177719_a("amount", 0, 15);
    }
}
