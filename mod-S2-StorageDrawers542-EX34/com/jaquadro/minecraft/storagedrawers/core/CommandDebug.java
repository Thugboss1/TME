// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.core;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import com.jaquadro.minecraft.storagedrawers.capabilities.CapabilityItemRepository;
import com.jaquadro.minecraft.storagedrawers.api.capabilities.IItemRepository;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.EnumHand;
import net.minecraft.command.CommandException;
import net.minecraft.entity.Entity;
import java.util.Arrays;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandDebug extends CommandBase
{
    public String func_71517_b() {
        return "storagedrawers";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "commands.storagedrawers.usage";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 1) {
            return;
        }
        if (args[0].equals("simulate")) {
            final Entity e = sender.func_174793_f();
            if (e instanceof EntityPlayerMP) {
                final EntityPlayerMP mp = (EntityPlayerMP)e;
                this.simulateOp(server, mp, Arrays.copyOfRange(args, 1, args.length));
            }
        }
    }
    
    private void simulateOp(final MinecraftServer server, final EntityPlayerMP player, final String[] args) {
        if (args.length < 2) {
            return;
        }
        ItemStack item = player.func_184586_b(EnumHand.MAIN_HAND);
        if (item.func_190926_b()) {
            this.sendMessage((ICommandSender)player, "Need item in hand to perform simulation");
            return;
        }
        final RayTraceResult rayResult = ForgeHooks.rayTraceEyes((EntityLivingBase)player, player.field_71134_c.getBlockReachDistance() + 1.0);
        if (rayResult == null) {
            this.sendMessage((ICommandSender)player, "Not facing a block");
            return;
        }
        final BlockPos pos = rayResult.func_178782_a();
        final World world = (World)server.func_71218_a(player.field_71093_bK);
        if (world == null) {
            return;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile == null) {
            this.sendMessage((ICommandSender)player, "Target block not a suitable inventory");
            return;
        }
        if (args[0].equals("itemrepo")) {
            final IItemRepository repo = (IItemRepository)tile.getCapability((Capability)CapabilityItemRepository.ITEM_REPOSITORY_CAPABILITY, (EnumFacing)null);
            if (repo == null) {
                this.sendMessage((ICommandSender)player, "Target block does not have the IItemRepository capability");
                return;
            }
            if (args[1].equals("insert")) {
                if (args.length > 2) {
                    item = item.func_77946_l();
                    item.func_190920_e(Integer.parseInt(args[2]));
                }
                this.sendMessage((ICommandSender)player, "Simulate inserting " + item.toString() + " into tile " + tile.getClass().getSimpleName() + " at " + pos.toString());
                final ItemStack remainder = repo.insertItem(item, true);
                this.sendMessage((ICommandSender)player, "Count = " + item.func_190916_E() + "; Accepted = " + (item.func_190916_E() - remainder.func_190916_E()) + "; Remainder = " + remainder.func_190916_E());
            }
        }
        else if (args[0].equals("itemhandler")) {
            final IItemHandler handler = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
            if (handler == null) {
                this.sendMessage((ICommandSender)player, "Target block does not have the IItemHandler capability");
                return;
            }
            if (args[1].equals("insert")) {
                if (args.length > 2) {
                    item = item.func_77946_l();
                    item.func_190920_e(Integer.parseInt(args[2]));
                }
                final int slotCount = handler.getSlots();
                int matchCount = 0;
                this.sendMessage((ICommandSender)player, "Simulate inserting " + item.toString() + " into tile " + tile.getClass().getSimpleName() + " at " + pos.toString());
                for (int i = 0; i < slotCount; ++i) {
                    final ItemStack remainder2 = handler.insertItem(i, item, true);
                    if (item.func_190916_E() > remainder2.func_190916_E()) {
                        ++matchCount;
                        this.sendMessage((ICommandSender)player, "Slot " + i + ": Count = " + item.func_190916_E() + "; Accepted = " + (item.func_190916_E() - remainder2.func_190916_E()) + "; Remainder = " + remainder2.func_190916_E());
                    }
                }
                this.sendMessage((ICommandSender)player, "Stack full or partial acceptance in " + matchCount + " slots");
            }
        }
    }
    
    private void sendMessage(final ICommandSender sender, final String message) {
        sender.func_145747_a((ITextComponent)new TextComponentString(message));
    }
}
