// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.tools;

import com.brandon3055.draconicevolution.integration.BaublesHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.brandonscore.utils.InfoHelper;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.util.math.Vec3i;
import java.util.Iterator;
import java.util.Collection;
import java.util.List;
import java.util.ArrayList;
import com.brandon3055.draconicevolution.integration.ModHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.foxmcloud.draconicadditions.entity.EntityPlug;
import net.minecraft.util.SoundCategory;
import net.foxmcloud.draconicadditions.lib.DASoundHandler;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.EnergyHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.entity.EntityPersistentItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.foxmcloud.draconicadditions.DAFeatures;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import com.brandon3055.brandonscore.items.ItemEnergyBase;

public class PortableWiredCharger extends ItemEnergyBase
{
    public static final int basicTransfer = 100000;
    public static final int wyvernTransfer = 800000;
    public static final int draconicTransfer = 6400000;
    public static final int chaoticTransfer = 51200000;
    public boolean active;
    public double maxDistance;
    
    public PortableWiredCharger() {
        this.active = false;
        this.maxDistance = 3.0;
        this.func_77627_a(true);
        this.addName(0, "basic").addName(1, "wyvern").addName(2, "draconic").addName(3, "chaotic");
        this.addName(4, "basic").addName(5, "wyvern").addName(6, "draconic").addName(7, "chaotic");
        this.func_77625_d(1);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            subItems.add((Object)new ItemStack((Item)DAFeatures.pwc, 1, 0));
            subItems.add((Object)new ItemStack((Item)DAFeatures.pwc, 1, 1));
            subItems.add((Object)new ItemStack((Item)DAFeatures.pwc, 1, 2));
            subItems.add((Object)new ItemStack((Item)DAFeatures.pwc, 1, 3));
        }
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return (Entity)new EntityPersistentItem(world, location, itemstack);
    }
    
    public int getCapacity(final ItemStack stack) {
        switch (stack.func_77952_i()) {
            case 0:
            case 4: {
                return 100000;
            }
            case 1:
            case 5: {
                return 800000;
            }
            case 2:
            case 6: {
                return 6400000;
            }
            case 3:
            case 7: {
                return 51200000;
            }
            default: {
                return 0;
            }
        }
    }
    
    public int getMaxReceive(final ItemStack stack) {
        return this.getCapacity(stack);
    }
    
    public int getMaxExtract(final ItemStack stack) {
        return this.getCapacity(stack);
    }
    
    public int receiveEnergy(final ItemStack stack, final int maxReceive, final boolean simulate) {
        return 0;
    }
    
    public int extractEnergy(final ItemStack stack, final int maxExtract, final boolean simulate) {
        return 0;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (ItemNBTHelper.getBoolean(stack, "pluggedIn", false)) {
            this.unplug(stack, player);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        final RayTraceResult trace = this.func_77621_a(world, player, false);
        if (trace != null && trace.field_72313_a == RayTraceResult.Type.BLOCK && this.isDistanceValid(trace.func_178782_a(), trace.field_178784_b, player)) {
            final BlockPos pos = trace.func_178782_a();
            if (world.func_180495_p(pos).func_177230_c().hasTileEntity(world.func_180495_p(pos))) {
                final TileEntity te = world.func_175625_s(pos);
                if (EnergyHelper.isEnergyTile(te, (EnumFacing)null)) {
                    if (EnergyHelper.isEnergyTile(te, trace.field_178784_b)) {
                        final Vec3D vec = Vec3D.getCenter(trace.func_178782_a());
                        if (!world.field_72995_K) {
                            DASoundHandler.playSoundFromServer(world, vec, DASoundHandler.unplug, SoundCategory.BLOCKS, 0.8f, 1.5f, false, 64.0);
                        }
                        ItemNBTHelper.setBoolean(stack, "pluggedIn", true);
                        ItemNBTHelper.setInteger(stack, "blockX", vec.floorX());
                        ItemNBTHelper.setInteger(stack, "blockY", vec.floorY());
                        ItemNBTHelper.setInteger(stack, "blockZ", vec.floorZ());
                        ItemNBTHelper.setString(stack, "blockSide", trace.field_178784_b.func_176610_l());
                        world.func_72838_d((Entity)new EntityPlug(world, player, vec, trace.field_178784_b));
                    }
                    else if (!world.field_72995_K) {
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.portableWiredCharger.invalidSide", new Object[0]), true);
                    }
                }
                else if (!world.field_72995_K) {
                    player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.portableWiredCharger.connectEnergySource", new Object[0]), true);
                }
            }
            else if (!world.field_72995_K) {
                player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.portableWiredCharger.connectEnergySource", new Object[0]), true);
            }
        }
        else if (!world.field_72995_K) {
            player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.portableWiredCharger.connectEnergySource", new Object[0]), true);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!(entity instanceof EntityPlayer) || world.field_72995_K) {
            return;
        }
        this.updateActive(stack);
        final EntityPlayer player = (EntityPlayer)entity;
        if (this.active) {
            if (player.func_184614_ca() != stack && player.func_184592_cb() != stack) {
                this.unplug(stack, player);
            }
            else if (this.getTileEntity(stack, world) != null) {
                this.checkDistance(stack, world, player);
                this.extractEnergyFromSource(stack, world);
            }
            else {
                this.unplug(stack, player);
            }
        }
        if (this.getEnergyStored(stack) > 0) {
            if (ModHelper.isBaublesInstalled) {
                this.chargeItems(stack, player, getBaubles(player));
            }
            else {
                this.chargeItems(stack, player, new ArrayList<ItemStack>());
            }
        }
        if (this.getEnergyStored(stack) > 0) {
            this.sendEnergyToSource(stack, world);
        }
    }
    
    public void chargeItems(final ItemStack charger, final EntityPlayer player, final List<ItemStack> stacks) {
        stacks.addAll((Collection<? extends ItemStack>)player.field_71071_by.field_70460_b);
        stacks.addAll((Collection<? extends ItemStack>)player.field_71071_by.field_70462_a);
        stacks.addAll((Collection<? extends ItemStack>)player.field_71071_by.field_184439_c);
        for (final ItemStack stack : stacks) {
            if (this.getEnergyStored(charger) == 0) {
                break;
            }
            if (stack.func_190926_b()) {
                continue;
            }
            if (!EnergyHelper.canReceiveEnergy(stack)) {
                continue;
            }
            final int max = Math.min(this.getEnergyStored(charger), this.getMaxExtract(charger));
            final int insertedEnergy = EnergyHelper.insertEnergy(stack, Math.min(this.getMaxExtract(charger), max), false);
            super.extractEnergy(charger, insertedEnergy, false);
        }
    }
    
    public void extractEnergyFromSource(final ItemStack stack, final World world) {
        if (this.active) {
            final TileEntity te = this.getTileEntity(stack, world);
            final EnumFacing extractSide = EnumFacing.func_176739_a(ItemNBTHelper.getString(stack, "blockSide", "NONE"));
            if (te != null && EnergyHelper.canExtractEnergy(te, extractSide)) {
                int storedEnergy = ItemNBTHelper.getInteger(stack, "Energy", 0);
                final int energyToExtract = Math.min(this.getCapacity(stack) - storedEnergy, EnergyHelper.getEnergyStored(te, extractSide));
                if (energyToExtract == 0) {
                    return;
                }
                storedEnergy += EnergyHelper.extractEnergy(te, energyToExtract, extractSide, false);
                ItemNBTHelper.setInteger(stack, "Energy", storedEnergy);
            }
        }
    }
    
    public void sendEnergyToSource(final ItemStack stack, final World world) {
        if (this.active) {
            final TileEntity te = this.getTileEntity(stack, world);
            final EnumFacing insertSide = EnumFacing.func_176739_a(ItemNBTHelper.getString(stack, "blockSide", "NONE"));
            if (te != null && EnergyHelper.canReceiveEnergy(te, insertSide)) {
                int storedEnergy = ItemNBTHelper.getInteger(stack, "Energy", 0);
                if (storedEnergy > 0) {
                    storedEnergy -= EnergyHelper.insertEnergy(te, storedEnergy, insertSide, false);
                    ItemNBTHelper.setInteger(stack, "Energy", storedEnergy);
                }
            }
        }
    }
    
    public void checkDistance(final ItemStack stack, final World world, final EntityPlayer player) {
        final TileEntity te = this.getTileEntity(stack, world);
        if (te != null) {
            final EnumFacing side = EnumFacing.func_176739_a(ItemNBTHelper.getString(stack, "blockSide", "NONE"));
            if (!this.isDistanceValid(te.func_174877_v(), side, player)) {
                this.unplug(stack, player);
            }
        }
    }
    
    public boolean isDistanceValid(final BlockPos pos, final EnumFacing side, final EntityPlayer player) {
        final BlockPos offset = pos.func_177972_a(side).func_177973_b((Vec3i)player.func_180425_c());
        return Math.abs(offset.func_177958_n()) <= this.maxDistance && Math.abs(offset.func_177956_o()) <= this.maxDistance && Math.abs(offset.func_177952_p()) <= this.maxDistance;
    }
    
    public void unplug(final ItemStack stack, final EntityPlayer player) {
        if (!player.func_130014_f_().field_72995_K) {
            DASoundHandler.playSoundFromServer(player.func_130014_f_(), Vec3D.getCenter(player.func_180425_c()), DASoundHandler.unplug, SoundCategory.BLOCKS, 0.8f, 1.0f, false, 64.0);
        }
        ItemNBTHelper.setBoolean(stack, "pluggedIn", false);
        ItemNBTHelper.setInteger(stack, "blockX", 0);
        ItemNBTHelper.setInteger(stack, "blockY", 0);
        ItemNBTHelper.setInteger(stack, "blockZ", 0);
        ItemNBTHelper.setString(stack, "blockSide", "NONE");
        this.updateActive(stack);
    }
    
    public TileEntity getTileEntity(final ItemStack stack, final World world) {
        if (this.active) {
            final int x = ItemNBTHelper.getInteger(stack, "blockX", 0);
            final int y = ItemNBTHelper.getInteger(stack, "blockY", 0);
            final int z = ItemNBTHelper.getInteger(stack, "blockZ", 0);
            final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
            return te;
        }
        return null;
    }
    
    public void updateActive(final ItemStack stack) {
        this.active = ItemNBTHelper.getBoolean(stack, "pluggedIn", false);
        final int newDamage = stack.func_77952_i() % 4 + (this.active ? 4 : 0);
        if (newDamage != stack.func_77952_i()) {
            stack.func_77964_b(newDamage);
        }
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "pluggedIn", false);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return false;
    }
    
    public boolean onDroppedByPlayer(final ItemStack stack, final EntityPlayer player) {
        if (this.active) {
            this.unplug(stack, player);
        }
        return true;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        final boolean isPWC = oldStack.func_77973_b() instanceof PortableWiredCharger && newStack.func_77973_b() instanceof PortableWiredCharger;
        final boolean isSameDamage = oldStack.func_77973_b().getDamage(oldStack) % 4 == newStack.func_77973_b().getDamage(newStack) % 4;
        return !isPWC || !isSameDamage;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        if (InfoHelper.holdShiftForDetails((List)tooltip)) {
            final boolean pluggedIn = ItemNBTHelper.getBoolean(stack, "pluggedIn", false);
            tooltip.add("Plugged In: " + pluggedIn);
            if (pluggedIn) {
                tooltip.add("X: " + ItemNBTHelper.getInteger(stack, "blockX", 0));
                tooltip.add("Y: " + ItemNBTHelper.getInteger(stack, "blockY", 0));
                tooltip.add("Z: " + ItemNBTHelper.getInteger(stack, "blockZ", 0));
                tooltip.add("Side: " + ItemNBTHelper.getString(stack, "blockSide", "NONE"));
            }
        }
        InfoHelper.addEnergyInfo(stack, (List)tooltip);
    }
    
    private static List<ItemStack> getBaubles(final EntityPlayer entity) {
        return BaublesHelper.getBaubles(entity);
    }
}
