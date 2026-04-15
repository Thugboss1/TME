// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.addons.minecraft;

import net.minecraft.tileentity.TileEntityFurnace;
import mcp.mobius.waila.api.IWailaRegistrar;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import mcp.mobius.waila.api.SpecialChars;
import net.minecraft.init.Blocks;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import java.util.List;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaDataProvider;

public class HUDHandlerFurnace implements IWailaDataProvider
{
    @Nonnull
    @Override
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        if (!config.getConfig("vanilla.furnacedisplay") || accessor.getBlock() != Blocks.field_150470_am) {
            return currenttip;
        }
        final int cookTime = accessor.getNBTData().func_74765_d("CookTime");
        final NBTTagList itemTag = accessor.getNBTData().func_150295_c("Items", 10);
        final ItemStack[] inventory = new ItemStack[3];
        for (int i = 0; i < itemTag.func_74745_c(); ++i) {
            final NBTTagCompound tagCompound = itemTag.func_150305_b(i);
            final byte slot = tagCompound.func_74771_c("Slot");
            final ItemStack stack = new ItemStack(tagCompound);
            inventory[slot] = stack;
        }
        String renderStr = "";
        if (inventory[0] != null) {
            final String name = inventory[0].func_77973_b().getRegistryName().toString();
            renderStr += SpecialChars.getRenderString("waila.stack", "1", name, String.valueOf(inventory[0].func_190916_E()), String.valueOf(inventory[0].func_77952_i()));
        }
        else {
            renderStr += SpecialChars.getRenderString("waila.stack", "2");
        }
        if (inventory[1] != null) {
            final String name = inventory[1].func_77973_b().getRegistryName().toString();
            renderStr += SpecialChars.getRenderString("waila.stack", "1", name, String.valueOf(inventory[1].func_190916_E()), String.valueOf(inventory[1].func_77952_i()));
        }
        else {
            renderStr += SpecialChars.getRenderString("waila.stack", "2");
        }
        renderStr += SpecialChars.getRenderString("waila.progress", String.valueOf(cookTime), String.valueOf(200));
        if (inventory[2] != null) {
            final String name = inventory[2].func_77973_b().getRegistryName().toString();
            renderStr += SpecialChars.getRenderString("waila.stack", "1", name, String.valueOf(inventory[2].func_190916_E()), String.valueOf(inventory[2].func_77952_i()));
        }
        else {
            renderStr += SpecialChars.getRenderString("waila.stack", "2");
        }
        currenttip.add(renderStr);
        return currenttip;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        return te.func_189515_b(tag);
    }
    
    public static void register(final IWailaRegistrar registrar) {
        registrar.addConfig("VanillaMC", "vanilla.furnacedisplay", true);
        final HUDHandlerFurnace provider = new HUDHandlerFurnace();
        registrar.registerBodyProvider(provider, TileEntityFurnace.class);
        registrar.registerNBTProvider(provider, TileEntityFurnace.class);
    }
}
