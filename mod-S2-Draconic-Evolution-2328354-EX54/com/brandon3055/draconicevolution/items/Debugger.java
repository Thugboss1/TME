// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.items;

import java.util.HashMap;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.init.Blocks;
import com.brandon3055.draconicevolution.blocks.tileentity.TileFusionCraftingCore;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import cofh.redstoneflux.api.IEnergyProvider;
import cofh.redstoneflux.api.IEnergyReceiver;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.entity.monster.EntityCreeper;
import com.brandon3055.brandonscore.utils.DataUtils;
import com.brandon3055.draconicevolution.entity.EntityChaosGuardian;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.Random;
import java.util.Map;
import com.brandon3055.brandonscore.items.ItemBCore;

public class Debugger extends ItemBCore
{
    private static final Map<Integer, String> MODES;
    private static Random rand;
    
    public boolean onLeftClickEntity(final ItemStack stack, final EntityPlayer player, final Entity entity) {
        final World world = player.field_70170_p;
        final EntityChaosGuardian guardian = (EntityChaosGuardian)DataUtils.firstMatch((Iterable)world.func_72872_a((Class)EntityChaosGuardian.class, player.func_174813_aQ().func_186662_g(300.0)), entityChaosGuardian -> true);
        if (guardian != null) {
            guardian.func_184226_ay();
            if (entity instanceof EntityCreeper) {
                ((EntityCreeper)entity).func_110163_bv();
            }
            entity.func_184205_a((Entity)guardian, true);
            LogHelper.dev((Object)"Success");
        }
        return super.onLeftClickEntity(stack, player, entity);
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
    }
    
    public NBTTagCompound getNBTShareTag(final ItemStack stack) {
        return super.getNBTShareTag(stack);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return true;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack itemStack = player.func_184586_b(hand);
        final double posX = player.field_70165_t - player.field_70165_t % 16.0 + 8.0;
        final double posZ = player.field_70161_v - player.field_70161_v % 16.0 + 8.0;
        Debugger.MODES.clear();
        Debugger.MODES.put(0, "Complete Crafting");
        Debugger.MODES.put(1, "Insert RF");
        Debugger.MODES.put(2, "Extract RF");
        Debugger.MODES.put(3, "List Particles");
        Debugger.MODES.put(4, "Recipe");
        Debugger.MODES.put(5, "Clear");
        Debugger.MODES.put(6, "Mod Wiki");
        Debugger.MODES.put(7, "Explode");
        Debugger.MODES.put(8, "Light");
        this.handleRightClick(itemStack, world, player, hand);
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public ActionResult<ItemStack> handleRightClick(final ItemStack stack, final World world, final EntityPlayer player, final EnumHand hand) {
        int mode = ItemNBTHelper.getInteger(stack, "mode", 0);
        if (player.func_70093_af()) {
            if (++mode == Debugger.MODES.size()) {
                mode = 0;
            }
            if (!world.field_72995_K) {
                player.func_145747_a((ITextComponent)new TextComponentString((String)Debugger.MODES.get(mode)));
            }
            ItemNBTHelper.setInteger(stack, "mode", mode);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        switch (mode) {
            case 3: {
                if (world.field_72995_K) {
                    break;
                }
                break;
            }
            case 4: {
                if (!world.field_72995_K) {
                    player.openGui((Object)DraconicEvolution.instance, 2016, world, 0, 0, 0);
                    break;
                }
                break;
            }
            case 6: {
                if (world.field_72995_K) {
                    this.openWiki();
                    break;
                }
                break;
            }
            case 7: {
                if (!world.field_72995_K) {
                    this.destroyUniverse(player);
                    break;
                }
                break;
            }
            case 8: {
                if (!world.field_72995_K) {}
                break;
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final int mode = ItemNBTHelper.getInteger(stack, "mode", 0);
        switch (mode) {
            case 0: {
                return this.finishCraft(world, pos);
            }
            case 1:
            case 2: {
                final TileEntity tile = world.func_175625_s(pos);
                if (mode == 1 && tile instanceof IEnergyReceiver) {
                    if (!world.field_72995_K) {
                        LogHelper.info(((IEnergyReceiver)tile).receiveEnergy(side, Integer.MAX_VALUE, false));
                    }
                    return EnumActionResult.PASS;
                }
                if (mode == 2 && tile instanceof IEnergyProvider) {
                    if (!world.field_72995_K) {
                        ((IEnergyProvider)tile).extractEnergy(side, Integer.MAX_VALUE, false);
                    }
                    return EnumActionResult.PASS;
                }
                break;
            }
        }
        return this.miscFunctions(stack, player, world, pos, side, hitX, hitY, hitZ, hand, mode);
    }
    
    public EnumActionResult miscFunctions(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand, final int mode) {
        final IBlockState state = world.func_180495_p(pos);
        return EnumActionResult.PASS;
    }
    
    private void openWiki() {
    }
    
    public EnumActionResult finishCraft(final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileFusionCraftingCore && !world.field_72995_K) {
            if (((TileFusionCraftingCore)tile).craftingInProgress()) {
                ((TileFusionCraftingCore)tile).craftingStage.value = 2000;
            }
            return EnumActionResult.FAIL;
        }
        return EnumActionResult.PASS;
    }
    
    private void destroyUniverse(final EntityPlayer player) {
        IBlockState lava = Blocks.field_150356_k.func_176223_P();
        LogHelper.dev(FluidRegistry.isFluidRegistered("pyrotheum"));
        if (FluidRegistry.isFluidRegistered("pyrotheum")) {
            final Fluid pyro = FluidRegistry.getFluid("pyrotheum");
            if (pyro.canBePlacedInWorld()) {
                lava = pyro.getBlock().func_176223_P();
            }
        }
        final World world = player.field_70170_p;
        world.func_72876_a((Entity)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, 8.0f, true);
        for (int c = 25 + world.field_73012_v.nextInt(25), i = 0; i < c; ++i) {
            final EntityFallingBlock entity = new EntityFallingBlock(world, (int)player.field_70165_t + 0.5, (double)(int)player.field_70163_u, (int)player.field_70161_v + 0.5, lava);
            entity.field_145812_b = 1;
            entity.field_145813_c = false;
            final double vMod = 0.5 + 2.0 * world.field_73012_v.nextDouble();
            entity.func_70024_g((world.field_73012_v.nextDouble() - 0.5) * vMod, world.field_73012_v.nextDouble() / 1.5 * vMod, (world.field_73012_v.nextDouble() - 0.5) * vMod);
            world.func_72838_d((Entity)entity);
        }
    }
    
    static {
        MODES = new HashMap<Integer, String>();
        Debugger.rand = new Random();
        Debugger.MODES.put(0, "Complete Crafting");
        Debugger.MODES.put(1, "Insert RF");
        Debugger.MODES.put(2, "Extract RF");
        Debugger.MODES.put(3, "List Particles");
        Debugger.MODES.put(4, "Recipe");
        Debugger.MODES.put(5, "Clear");
        Debugger.MODES.put(6, "Mod Wiki");
        Debugger.MODES.put(7, "Explode");
        Debugger.MODES.put(8, "Light");
    }
}
