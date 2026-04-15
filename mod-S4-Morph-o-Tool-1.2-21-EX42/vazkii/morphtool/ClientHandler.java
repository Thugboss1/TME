// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.morphtool;

import java.util.List;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.morphtool.network.MessageMorphTool;
import vazkii.arl.network.NetworkHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumHand;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientHandler
{
    public static final ClientHandler INSTANCE;
    protected static boolean autoMode;
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onMouseEvent(final MouseEvent event) {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        final ItemStack mainHandItem = player.func_184586_b(ConfigHandler.invertHandShift ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND);
        if (MorphingHandler.isMorphTool(mainHandItem)) {
            ItemStack newStack = mainHandItem;
            final RayTraceResult res = MorphingHandler.raycast((Entity)player, 4.5);
            String mod = MorphingHandler.getModFromStack(mainHandItem);
            String modlook = "";
            if (res != null) {
                final IBlockState state = player.field_70170_p.func_180495_p(res.func_178782_a());
                modlook = MorphingHandler.getModFromState(state);
                if (ClientHandler.autoMode && event.getDwheel() == 0) {
                    newStack = MorphingHandler.getShiftStackForMod(mainHandItem, modlook);
                }
            }
            if (event.getDwheel() != 0 && player.func_70093_af() && !modlook.equals(mod) && mainHandItem.func_77978_p() != null) {
                final NBTTagCompound morphData = mainHandItem.func_77978_p().func_74775_l("morphtool:data");
                mod = ((event.getDwheel() < 0) ? nextMod(morphData, mod) : previousMod(morphData, mod));
                newStack = MorphingHandler.getShiftStackForMod(mainHandItem, mod);
                ClientHandler.autoMode = mod.equals("morphtool");
                event.setCanceled(true);
            }
            if (newStack != mainHandItem && !ItemStack.func_179545_c(newStack, mainHandItem)) {
                player.field_71071_by.func_70299_a(ConfigHandler.invertHandShift ? (player.field_71071_by.func_70302_i_() - 1) : player.field_71071_by.field_70461_c, newStack);
                NetworkHandler.INSTANCE.sendToServer((IMessage)new MessageMorphTool(newStack, player.field_71071_by.field_70461_c));
                MorphTool.proxy.updateEquippedItem();
            }
        }
    }
    
    public static String nextMod(final NBTTagCompound morphData, final String mod) {
        final List<String> mods = new ArrayList<String>(morphData.func_150296_c());
        mods.add("morphtool");
        if (!mod.equals("morphtool")) {
            mods.add(mod);
        }
        Collections.sort(mods);
        final int id = mods.indexOf(mod);
        int retid = 0;
        if (mods.size() > id + 1) {
            retid = id + 1;
        }
        return mods.get(retid);
    }
    
    public static String previousMod(final NBTTagCompound morphData, final String mod) {
        final List<String> mods = new ArrayList<String>(morphData.func_150296_c());
        mods.add("morphtool");
        if (!mod.equals("morphtool")) {
            mods.add(mod);
        }
        Collections.sort(mods);
        final int id = mods.indexOf(mod);
        int retid = mods.size() - 1;
        if (0 <= id - 1) {
            retid = id - 1;
        }
        return mods.get(retid);
    }
    
    static {
        INSTANCE = new ClientHandler();
        ClientHandler.autoMode = true;
    }
}
