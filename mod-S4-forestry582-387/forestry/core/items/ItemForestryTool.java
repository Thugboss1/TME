// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import forestry.core.utils.ItemStackUtil;
import net.minecraftforge.event.entity.player.PlayerDestroyItemEvent;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.block.material.Material;
import forestry.core.ModuleCore;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.ItemStack;

public class ItemForestryTool extends ItemForestry
{
    private final ItemStack remnants;
    private float efficiencyOnProperMaterial;
    
    public ItemForestryTool(final ItemStack remnants) {
        this.field_77777_bU = 1;
        this.efficiencyOnProperMaterial = 6.0f;
        this.func_77656_e(200);
        this.remnants = remnants;
        if (!remnants.func_190926_b()) {
            MinecraftForge.EVENT_BUS.register((Object)this);
        }
    }
    
    public void setEfficiencyOnProperMaterial(final float efficiencyOnProperMaterial) {
        this.efficiencyOnProperMaterial = efficiencyOnProperMaterial;
    }
    
    public boolean func_150897_b(final IBlockState block) {
        if (this == ModuleCore.getItems().bronzePickaxe) {
            final Material material = block.func_185904_a();
            return material == Material.field_151576_e || material == Material.field_151573_f || material == Material.field_151574_g;
        }
        return super.func_150897_b(block);
    }
    
    public float func_150893_a(final ItemStack itemstack, final IBlockState state) {
        for (final String type : this.getToolClasses(itemstack)) {
            if (state.func_177230_c().isToolEffective(type, state)) {
                return this.efficiencyOnProperMaterial;
            }
        }
        if (this == ModuleCore.getItems().bronzePickaxe) {
            final Material material = state.func_185904_a();
            return (material != Material.field_151573_f && material != Material.field_151574_g && material != Material.field_151576_e) ? super.func_150893_a(itemstack, state) : this.efficiencyOnProperMaterial;
        }
        return super.func_150893_a(itemstack, state);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (this != ModuleCore.getItems().bronzeShovel) {
            return EnumActionResult.PASS;
        }
        final ItemStack heldItem = player.func_184586_b(hand);
        if (!player.func_175151_a(pos.func_177972_a(facing), facing, heldItem)) {
            return EnumActionResult.FAIL;
        }
        final IBlockState iblockstate = worldIn.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        if (facing != EnumFacing.DOWN && worldIn.func_180495_p(pos.func_177984_a()).func_185904_a() == Material.field_151579_a && block == Blocks.field_150349_c) {
            final IBlockState iblockstate2 = Blocks.field_185774_da.func_176223_P();
            worldIn.func_184133_a(player, pos, SoundEvents.field_187771_eN, SoundCategory.BLOCKS, 1.0f, 1.0f);
            if (!worldIn.field_72995_K) {
                worldIn.func_180501_a(pos, iblockstate2, 11);
                heldItem.func_77972_a(1, (EntityLivingBase)player);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    @SubscribeEvent
    public void onDestroyCurrentItem(final PlayerDestroyItemEvent event) {
        if (event.getOriginal().func_190926_b() || event.getOriginal().func_77973_b() != this) {
            return;
        }
        final EntityPlayer player = event.getEntityPlayer();
        final World world = player.field_70170_p;
        if (!world.field_72995_K && !this.remnants.func_190926_b()) {
            ItemStackUtil.dropItemStackAsEntity(this.remnants.func_77946_l(), world, player.field_70165_t, player.field_70163_u, player.field_70161_v);
        }
    }
    
    public boolean func_179218_a(final ItemStack stack, final World worldIn, final IBlockState state, final BlockPos pos, final EntityLivingBase entityLiving) {
        if (state.func_185887_b(worldIn, pos) != 0.0f) {
            stack.func_77972_a(1, entityLiving);
        }
        return true;
    }
    
    public boolean func_77662_d() {
        return true;
    }
}
