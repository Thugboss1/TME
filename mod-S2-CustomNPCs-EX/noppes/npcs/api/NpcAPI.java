// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api;

import net.minecraftforge.fml.common.Loader;
import java.io.File;
import net.minecraftforge.fml.common.eventhandler.EventBus;
import noppes.npcs.api.gui.ICustomGui;
import noppes.npcs.api.entity.data.IPlayerMail;
import net.minecraft.util.DamageSource;
import noppes.npcs.api.handler.ICloneHandler;
import noppes.npcs.api.handler.IDialogHandler;
import noppes.npcs.api.handler.IQuestHandler;
import noppes.npcs.api.handler.IRecipeHandler;
import noppes.npcs.api.handler.IFactionHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.WorldServer;
import noppes.npcs.api.item.IItemStack;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import noppes.npcs.api.block.IBlock;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.api.entity.IEntity;
import net.minecraft.entity.Entity;
import noppes.npcs.api.entity.ICustomNpc;
import net.minecraft.world.World;

public abstract class NpcAPI
{
    private static NpcAPI instance;
    
    public abstract ICustomNpc createNPC(final World p0);
    
    public abstract ICustomNpc spawnNPC(final World p0, final int p1, final int p2, final int p3);
    
    public abstract IEntity getIEntity(final Entity p0);
    
    public abstract IBlock getIBlock(final World p0, final BlockPos p1);
    
    public abstract IContainer getIContainer(final IInventory p0);
    
    public abstract IContainer getIContainer(final Container p0);
    
    public abstract IItemStack getIItemStack(final ItemStack p0);
    
    public abstract IWorld getIWorld(final WorldServer p0);
    
    public abstract IWorld getIWorld(final int p0);
    
    public abstract IWorld[] getIWorlds();
    
    public abstract INbt getINbt(final NBTTagCompound p0);
    
    public abstract IPos getIPos(final double p0, final double p1, final double p2);
    
    public abstract IFactionHandler getFactions();
    
    public abstract IRecipeHandler getRecipes();
    
    public abstract IQuestHandler getQuests();
    
    public abstract IDialogHandler getDialogs();
    
    public abstract ICloneHandler getClones();
    
    public abstract IDamageSource getIDamageSource(final DamageSource p0);
    
    public abstract INbt stringToNbt(final String p0);
    
    public abstract IPlayerMail createMail(final String p0, final String p1);
    
    public abstract ICustomGui createCustomGui(final int p0, final int p1, final int p2, final boolean p3);
    
    public abstract INbt getRawPlayerData(final String p0);
    
    public abstract EventBus events();
    
    public abstract void registerCommand(final CommandNoppesBase p0);
    
    public abstract File getGlobalDir();
    
    public abstract File getWorldDir();
    
    public static boolean IsAvailable() {
        return Loader.isModLoaded("customnpcs");
    }
    
    public static NpcAPI Instance() {
        if (NpcAPI.instance != null) {
            return NpcAPI.instance;
        }
        if (!IsAvailable()) {
            return null;
        }
        try {
            final Class c = Class.forName("noppes.npcs.api.wrapper.WrapperNpcAPI");
            NpcAPI.instance = (NpcAPI)c.getMethod("Instance", (Class[])new Class[0]).invoke(null, new Object[0]);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return NpcAPI.instance;
    }
    
    public abstract void registerPermissionNode(final String p0, final int p1);
    
    public abstract boolean hasPermissionNode(final String p0);
    
    public abstract String executeCommand(final IWorld p0, final String p1);
    
    public abstract String getRandomName(final int p0, final int p1);
    
    static {
        NpcAPI.instance = null;
    }
}
