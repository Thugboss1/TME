// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import de.teamlapen.vampirism.fluids.BloodHelper;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.EnumAction;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;

public class ItemBloodBottle extends VampirismItem
{
    public static final int AMOUNT = 9;
    private static final String name = "blood_bottle";
    private static final int MULTIPLIER = 100;
    private static final int capacity = 900;
    
    public ItemBloodBottle() {
        super("blood_bottle");
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        final IBlockState b = world.func_180495_p(pos);
        return b.func_177230_c().hasTileEntity(b) && world.func_175625_s(pos).hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.DRINK;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 15;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            items.add((Object)new ItemStack((Item)this, 1));
            items.add((Object)new ItemStack((Item)this, 1, 9));
        }
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new BloodBottleFluidHandler(stack, 900);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack stack = playerIn.func_184586_b(handIn);
        final VampirePlayer vampire = VampirePlayer.get(playerIn);
        if (vampire.getLevel() == 0) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        if (vampire.getBloodStats().needsBlood()) {
            playerIn.func_184598_c(handIn);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving) {
        final IFluidHandlerItem handler = FluidUtil.getFluidHandler(stack);
        return (handler != null) ? handler.getContainer() : super.func_77654_b(stack, worldIn, entityLiving);
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase player, final int count) {
        if (!(player instanceof EntityPlayer)) {
            player.func_184597_cx();
            return;
        }
        int blood = BloodHelper.getBlood(stack);
        final VampirePlayer vampire = VampirePlayer.get((EntityPlayer)player);
        if (vampire.getLevel() == 0 || blood == 0 || !vampire.getBloodStats().needsBlood()) {
            player.func_184597_cx();
            return;
        }
        if (blood > 0 && count == 1) {
            final EnumHand activeHand = player.func_184600_cs();
            final int drink = Math.min(blood, 300);
            if (BloodHelper.drain(stack, drink, true, true, newContainer -> player.func_184611_a(activeHand, newContainer)) > 0) {
                vampire.drinkBlood(Math.round(drink / 100.0f), 0.3f, false);
            }
            blood = BloodHelper.getBlood(stack);
            if (blood > 0) {
                player.func_184598_c(player.func_184600_cs());
            }
        }
    }
}
