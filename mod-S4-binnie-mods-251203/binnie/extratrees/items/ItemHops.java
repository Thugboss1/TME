// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.items;

import net.minecraftforge.common.EnumPlantType;
import binnie.core.util.I18N;
import net.minecraft.block.SoundType;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.core.IModelManager;
import forestry.api.core.Tabs;
import net.minecraft.block.Block;
import forestry.api.core.IItemModelRegister;
import net.minecraftforge.common.IPlantable;
import net.minecraft.item.Item;

public class ItemHops extends Item implements IPlantable, IItemModelRegister
{
    private final Block crops;
    private final Block soil;
    
    public ItemHops(final Block crops, final Block soil) {
        this.crops = crops;
        this.soil = soil;
        this.func_77655_b("hops");
        this.setRegistryName("hops");
        this.func_77637_a(Tabs.tabArboriculture);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final IBlockState state = worldIn.func_180495_p(pos);
        final Block block = state.func_177230_c();
        final ItemStack itemstack = player.func_184586_b(hand);
        if (itemstack.func_190926_b() || facing != EnumFacing.UP || !player.func_175151_a(pos, facing, itemstack) || !state.func_177230_c().canSustainPlant(state, (IBlockAccess)worldIn, pos, EnumFacing.UP, (IPlantable)this) || !worldIn.func_175623_d(pos.func_177984_a())) {
            return EnumActionResult.FAIL;
        }
        pos = pos.func_177984_a();
        IBlockState blockState = this.crops.getStateForPlacement(worldIn, pos, facing, hitX, hitY, hitZ, 0, (EntityLivingBase)player, hand);
        if (!worldIn.func_180501_a(pos, blockState, 11)) {
            return EnumActionResult.FAIL;
        }
        blockState = worldIn.func_180495_p(pos);
        if (blockState.func_177230_c() == this.crops) {
            blockState.func_177230_c().func_180633_a(worldIn, pos, blockState, (EntityLivingBase)player, itemstack);
        }
        final SoundType soundtype = blockState.func_177230_c().getSoundType(blockState, worldIn, pos, (Entity)player);
        worldIn.func_184133_a(player, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
        itemstack.func_190918_g(1);
        return EnumActionResult.SUCCESS;
    }
    
    public String func_77653_i(final ItemStack itemStack) {
        return I18N.localise("extratrees.item.hops.name");
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Crop;
    }
    
    public IBlockState getPlant(final IBlockAccess world, final BlockPos pos) {
        return this.crops.func_176223_P();
    }
}
