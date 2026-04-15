// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import vazkii.botania.common.entity.EntityCorporeaSpark;
import vazkii.botania.api.corporea.CorporeaHelper;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;

public class ItemCorporeaSpark extends ItemMod
{
    public ItemCorporeaSpark() {
        super("corporeaSpark");
        this.func_77627_a(true);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 2; ++i) {
                list.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float xv, final float yv, final float zv) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null && (tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.UP) || tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)) && !CorporeaHelper.doesBlockHaveSpark(world, pos)) {
            final ItemStack stack = player.func_184586_b(hand);
            stack.func_190918_g(1);
            if (!world.field_72995_K) {
                final EntityCorporeaSpark spark = new EntityCorporeaSpark(world);
                if (stack.func_77952_i() == 1) {
                    spark.setMaster(true);
                }
                spark.func_70107_b(pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.5, pos.func_177952_p() + 0.5);
                world.func_72838_d((Entity)spark);
                world.func_184138_a(pos, world.func_180495_p(pos), world.func_180495_p(pos), 0);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + stack.func_77952_i();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAppendMeta(this, 2, "corporeaSpark");
    }
}
