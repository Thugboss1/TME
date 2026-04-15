// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.util.math.BlockPos;
import com.brandon3055.brandonscore.utils.Teleporter;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.handlers.DislocatorLinkHandler;
import net.minecraft.inventory.IInventory;
import com.brandon3055.brandonscore.utils.InventoryUtils;
import net.minecraft.entity.Entity;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import net.minecraft.init.Blocks;
import net.minecraft.command.ICommandSender;
import com.brandon3055.brandonscore.lib.ChatHelper;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.draconicevolution.items.tools.Dislocator;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import net.minecraftforge.fml.common.Optional;
import appeng.api.movable.IMovableTile;
import com.brandon3055.draconicevolution.api.ITeleportEndPoint;
import com.brandon3055.brandonscore.blocks.TileInventoryBase;

@Optional.Interface(modid = "appliedenergistics2", iface = "appeng.api.movable.IMovableTile")
public class TileDislocatorPedestal extends TileInventoryBase implements ITeleportEndPoint, IMovableTile
{
    public final ManagedInt rotation;
    
    public TileDislocatorPedestal() {
        this.rotation = (ManagedInt)this.register("rotation", (IManagedData)new ManagedInt(0)).saveToTile().syncViaTile().trigerUpdate().finish();
        this.setInventorySize(1);
    }
    
    public boolean onBlockActivated(final EntityPlayer player) {
        if (this.field_145850_b.field_72995_K) {
            return true;
        }
        final ItemStack stack = this.func_70301_a(0);
        if (!player.func_70093_af() && !stack.func_190926_b()) {
            if (stack.func_77973_b() instanceof Dislocator) {
                final Teleporter.TeleportLocation location = ((Dislocator)stack.func_77973_b()).getLocation(stack, this.field_145850_b);
                if (location == null) {
                    if (DEFeatures.dislocatorBound.isValid(stack)) {
                        if (DEFeatures.dislocatorBound.isPlayer(stack)) {
                            ChatHelper.translate((ICommandSender)player, "info.de.bound_dislocator.cant_find_player", TextFormatting.RED, new Object[0]);
                        }
                        else {
                            ChatHelper.translate((ICommandSender)player, "info.de.bound_dislocator.cant_find_target", TextFormatting.RED, new Object[0]);
                        }
                    }
                    return true;
                }
                if (DEFeatures.dislocatorBound.isValid(stack)) {
                    location.setYaw(player.field_70177_z);
                    location.setPitch(player.field_70125_A);
                }
                final boolean silenced = this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()).func_177230_c() == Blocks.field_150325_L;
                if (!silenced) {
                    DESoundHandler.playSoundFromServer(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, player.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
                }
                DEFeatures.dislocatorBound.notifyArriving(stack, player.field_70170_p, (Entity)player);
                location.teleport((Entity)player);
                if (!silenced) {
                    DESoundHandler.playSoundFromServer(player.field_70170_p, player.field_70165_t, player.field_70163_u, player.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, player.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
                }
            }
            return true;
        }
        InventoryUtils.handleHeldStackTransfer(0, (IInventory)this, player);
        if (DEFeatures.dislocatorBound.isValid(stack) && !DEFeatures.dislocatorBound.isPlayer(stack) && this.func_70301_a(0).func_190926_b()) {
            DislocatorLinkHandler.updateLink(this.field_145850_b, stack, player);
        }
        this.checkIn();
        this.func_70296_d();
        this.updateBlock();
        return true;
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return stack.func_77973_b() instanceof Dislocator;
    }
    
    public BlockPos getArrivalPos(final String linkID) {
        if (!DEFeatures.dislocatorBound.isValid(this.func_70301_a(0)) || !DEFeatures.dislocatorBound.getLinkID(this.func_70301_a(0)).equals(linkID)) {
            return null;
        }
        return this.func_174877_v();
    }
    
    public void entityArriving(final Entity entity) {
    }
    
    public void checkIn() {
        final ItemStack stack = this.func_70301_a(0);
        if (DEFeatures.dislocatorBound.isValid(stack) && !DEFeatures.dislocatorBound.isPlayer(stack)) {
            DislocatorLinkHandler.updateLink(this.field_145850_b, stack, this.field_174879_c, this.field_145850_b.field_73011_w.getDimension());
        }
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public boolean prepareToMove() {
        return true;
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public void doneMoving() {
        this.checkIn();
    }
}
