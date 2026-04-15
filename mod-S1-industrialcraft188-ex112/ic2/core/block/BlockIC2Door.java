// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import ic2.core.item.block.ItemIC2Door;
import ic2.core.init.BlocksItems;
import net.minecraft.creativetab.CreativeTabs;
import ic2.core.IC2;
import ic2.core.ref.BlockName;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import ic2.core.ref.IBlockModelProvider;
import net.minecraft.block.BlockDoor;

public class BlockIC2Door extends BlockDoor implements IBlockModelProvider
{
    public BlockIC2Door() {
        super(Material.field_151573_f);
        this.func_149711_c(50.0f);
        this.func_149752_b(150.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149649_H();
        this.func_149663_c(BlockName.reinforced_door.name());
        this.func_149647_a((CreativeTabs)IC2.tabIC2);
        final ResourceLocation name = IC2.getIdentifier(BlockName.reinforced_door.name());
        BlocksItems.registerBlock(this, name);
        BlocksItems.registerItem(new ItemIC2Door((Block)this), name);
        BlockName.reinforced_door.setInstance(this);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final BlockName name) {
        final IStateMapper mapper = (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockIC2Door.field_176522_N }).func_178441_a();
        ModelLoader.setCustomStateMapper((Block)this, mapper);
        BlockBase.registerDefaultVanillaItemModel((Block)this, null);
    }
    
    public String func_149739_a() {
        return "ic2." + super.func_149739_a().substring(5);
    }
    
    public boolean func_176198_a(final World world, final BlockPos pos, final EnumFacing side) {
        return side == EnumFacing.UP && super.func_176198_a(world, pos, side);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        if (state.func_177229_b((IProperty)BlockIC2Door.field_176523_O) == BlockDoor.EnumDoorHalf.UPPER) {
            return null;
        }
        return Item.func_150898_a((Block)this);
    }
    
    public ItemStack func_185473_a(final World world, final BlockPos pos, final IBlockState state) {
        return new ItemStack(Item.func_150898_a((Block)this));
    }
}
