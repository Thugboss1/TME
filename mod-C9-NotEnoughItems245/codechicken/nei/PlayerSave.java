// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei;

import codechicken.nei.network.NEIServerPacketHandler;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import codechicken.lib.inventory.InventoryUtils;
import codechicken.lib.util.ArrayUtils;
import codechicken.nei.util.LogHelper;
import codechicken.nei.util.NEIServerUtils;
import codechicken.lib.util.ServerUtils;
import net.minecraft.entity.item.EntityItem;
import java.util.HashSet;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import java.io.File;
import net.minecraft.entity.player.EntityPlayerMP;

public class PlayerSave
{
    public EntityPlayerMP player;
    private File saveFile;
    private NBTTagCompound nbt;
    public ItemStack[] creativeInv;
    private boolean creativeInvDirty;
    private boolean isDirty;
    private boolean wasOp;
    public HashSet<EntityItem> magneticItems;
    
    public PlayerSave(final EntityPlayerMP player, final File saveLocation) {
        this.magneticItems = new HashSet<EntityItem>();
        this.player = player;
        this.wasOp = ServerUtils.mc().func_184103_al().func_152596_g(player.func_146103_bH());
        this.saveFile = new File(saveLocation, player.func_70005_c_() + ".dat");
        if (!this.saveFile.getParentFile().exists()) {
            this.saveFile.getParentFile().mkdirs();
        }
        this.load();
    }
    
    private void load() {
        this.nbt = new NBTTagCompound();
        try {
            if (!this.saveFile.exists()) {
                this.saveFile.createNewFile();
            }
            if (this.saveFile.length() > 0L) {
                this.nbt = NEIServerUtils.readNBT(this.saveFile);
            }
        }
        catch (final Exception e) {
            LogHelper.errorError("Error loading player save: " + this.player, e);
        }
        this.loadCreativeInv();
    }
    
    private void loadCreativeInv() {
        ArrayUtils.fillArray((Object[])(this.creativeInv = new ItemStack[54]), (Object)ItemStack.field_190927_a);
        final NBTTagList itemList = this.nbt.func_150295_c("creativeitems", 10);
        if (itemList != null) {
            InventoryUtils.readItemStacksFromTag(this.creativeInv, itemList);
        }
    }
    
    public void save() {
        if (!this.isDirty) {
            return;
        }
        if (this.creativeInvDirty) {
            this.saveCreativeInv();
        }
        try {
            NEIServerUtils.writeNBT(this.nbt, this.saveFile);
            this.isDirty = false;
        }
        catch (final Exception e) {
            LogHelper.errorError("Error saving player: " + this.player, e);
        }
    }
    
    private void saveCreativeInv() {
        final NBTTagList invsave = InventoryUtils.writeItemStacksToTag(this.creativeInv);
        this.nbt.func_74782_a("creativeitems", (NBTBase)invsave);
        this.creativeInvDirty = false;
    }
    
    public void setCreativeDirty() {
        final boolean b = true;
        this.isDirty = b;
        this.creativeInvDirty = b;
    }
    
    public void setDirty() {
        this.isDirty = true;
    }
    
    public void updateOpChange() {
        final boolean isOp = ServerUtils.mc().func_184103_al().func_152596_g(this.player.func_146103_bH());
        if (isOp != this.wasOp) {
            NEIServerPacketHandler.sendServerSideCheck(this.player);
            this.wasOp = isOp;
        }
    }
    
    public boolean isActionEnabled(final String name) {
        return this.getEnabledActions().func_74767_n(name);
    }
    
    private NBTTagCompound getEnabledActions() {
        final NBTTagCompound tag = this.nbt.func_74775_l("enabledActions");
        if (!this.nbt.func_74764_b("enabledActions")) {
            this.nbt.func_74782_a("enabledActions", (NBTBase)tag);
        }
        return tag;
    }
    
    public void changeActionState(final String name, final boolean enabled) {
        this.getEnabledActions().func_74757_a(name, enabled);
        NEIServerPacketHandler.sendActionStateChange(this.player, name, enabled);
        this.setDirty();
    }
    
    public void onWorldReload() {
        NEIServerPacketHandler.sendServerSideCheck(this.player);
        this.magneticItems.clear();
    }
}
