// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.controllers.data.DialogOption;
import noppes.npcs.api.handler.data.IDialog;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.command.ICommandSender;
import noppes.npcs.NoppesUtilServer;
import net.minecraft.entity.Entity;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.entity.IProjectile;
import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.entity.IEntityLivingBase;
import noppes.npcs.api.entity.IPlayer;
import noppes.npcs.controllers.data.Line;
import noppes.npcs.util.ValueUtil;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.api.entity.data.INPCJob;
import noppes.npcs.api.entity.data.INPCRole;
import noppes.npcs.controllers.data.Faction;
import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.controllers.FactionController;
import noppes.npcs.api.ITimers;
import noppes.npcs.api.handler.data.IFaction;
import noppes.npcs.api.entity.data.INPCStats;
import noppes.npcs.api.entity.data.INPCAdvanced;
import noppes.npcs.api.entity.data.INPCAi;
import noppes.npcs.api.entity.data.INPCInventory;
import noppes.npcs.api.entity.data.INPCDisplay;
import net.minecraft.entity.EntityLiving;
import noppes.npcs.api.entity.ICustomNpc;
import noppes.npcs.entity.EntityNPCInterface;

public class NPCWrapper<T extends EntityNPCInterface> extends EntityLivingWrapper<T> implements ICustomNpc
{
    public NPCWrapper(final T npc) {
        super((EntityLiving)npc);
    }
    
    @Override
    public void setMaxHealth(final float health) {
        if ((int)health == this.entity.stats.maxHealth) {
            return;
        }
        super.setMaxHealth(health);
        this.entity.stats.maxHealth = (int)health;
        this.entity.updateClient = true;
    }
    
    @Override
    public INPCDisplay getDisplay() {
        return this.entity.display;
    }
    
    @Override
    public INPCInventory getInventory() {
        return this.entity.inventory;
    }
    
    @Override
    public INPCAi getAi() {
        return this.entity.ais;
    }
    
    @Override
    public INPCAdvanced getAdvanced() {
        return this.entity.advanced;
    }
    
    @Override
    public INPCStats getStats() {
        return this.entity.stats;
    }
    
    @Override
    public IFaction getFaction() {
        return this.entity.faction;
    }
    
    @Override
    public ITimers getTimers() {
        return this.entity.timers;
    }
    
    @Override
    public void setFaction(final int id) {
        final Faction faction = FactionController.instance.getFaction(id);
        if (faction == null) {
            throw new CustomNPCsException("Unknown faction id: " + id, new Object[0]);
        }
        this.entity.setFaction(id);
    }
    
    @Override
    public INPCRole getRole() {
        return this.entity.roleInterface;
    }
    
    @Override
    public INPCJob getJob() {
        return this.entity.jobInterface;
    }
    
    @Override
    public int getHomeX() {
        return this.entity.ais.startPos().func_177958_n();
    }
    
    @Override
    public int getHomeY() {
        return this.entity.ais.startPos().func_177956_o();
    }
    
    @Override
    public int getHomeZ() {
        return this.entity.ais.startPos().func_177952_p();
    }
    
    @Override
    public void setHome(final int x, final int y, final int z) {
        this.entity.ais.setStartPos(new BlockPos(x, y, z));
    }
    
    public int getOffsetX() {
        return (int)this.entity.ais.bodyOffsetX;
    }
    
    public int getOffsetY() {
        return (int)this.entity.ais.bodyOffsetY;
    }
    
    public int getOffsetZ() {
        return (int)this.entity.ais.bodyOffsetZ;
    }
    
    public void setOffset(final int x, final int y, final int z) {
        this.entity.ais.bodyOffsetX = ValueUtil.correctFloat((float)x, 0.0f, 9.0f);
        this.entity.ais.bodyOffsetY = ValueUtil.correctFloat((float)y, 0.0f, 9.0f);
        this.entity.ais.bodyOffsetZ = ValueUtil.correctFloat((float)z, 0.0f, 9.0f);
        this.entity.updateClient = true;
    }
    
    @Override
    public void say(final String message) {
        this.entity.saySurrounding(new Line(message));
    }
    
    @Override
    public void sayTo(final IPlayer player, final String message) {
        this.entity.say(player.getMCEntity(), new Line(message));
    }
    
    @Override
    public void reset() {
        this.entity.reset();
    }
    
    @Override
    public long getAge() {
        return this.entity.totalTicksAlive;
    }
    
    @Override
    public IProjectile shootItem(final IEntityLivingBase target, final IItemStack item, int accuracy) {
        if (item == null) {
            throw new CustomNPCsException("No item was given", new Object[0]);
        }
        if (target == null) {
            throw new CustomNPCsException("No target was given", new Object[0]);
        }
        accuracy = ValueUtil.CorrectInt(accuracy, 1, 100);
        return (IProjectile)NpcAPI.Instance().getIEntity((Entity)this.entity.shoot(target.getMCEntity(), accuracy, item.getMCItemStack(), false));
    }
    
    @Override
    public IProjectile shootItem(final double x, final double y, final double z, final IItemStack item, int accuracy) {
        if (item == null) {
            throw new CustomNPCsException("No item was given", new Object[0]);
        }
        accuracy = ValueUtil.CorrectInt(accuracy, 1, 100);
        return (IProjectile)NpcAPI.Instance().getIEntity((Entity)this.entity.shoot(x, y, z, accuracy, item.getMCItemStack(), false));
    }
    
    @Override
    public void giveItem(final IPlayer player, final IItemStack item) {
        this.entity.givePlayerItem(player.getMCEntity(), item.getMCItemStack());
    }
    
    @Override
    public String executeCommand(final String command) {
        if (!this.entity.func_184102_h().func_82356_Z()) {
            throw new CustomNPCsException("Command blocks need to be enabled to executeCommands", new Object[0]);
        }
        return NoppesUtilServer.runCommand((ICommandSender)this.entity, this.entity.func_70005_c_(), command, null);
    }
    
    @Override
    public int getType() {
        return 2;
    }
    
    @Override
    public String getName() {
        return this.entity.display.getName();
    }
    
    @Override
    public void setName(final String name) {
        this.entity.display.setName(name);
    }
    
    @Override
    public void setRotation(final float rotation) {
        super.setRotation(rotation);
        final int r = (int)rotation;
        if (this.entity.ais.orientation != r) {
            this.entity.ais.orientation = r;
            this.entity.updateClient = true;
        }
    }
    
    @Override
    public boolean typeOf(final int type) {
        return type == 2 || super.typeOf(type);
    }
    
    @Override
    public void setDialog(final int slot, final IDialog dialog) {
        if (slot < 0 || slot > 11) {
            throw new CustomNPCsException("Slot needs to be between 0 and 11", new Object[0]);
        }
        if (dialog == null) {
            this.entity.dialogs.remove(slot);
        }
        else {
            final DialogOption option = new DialogOption();
            option.dialogId = dialog.getId();
            option.title = dialog.getName();
            this.entity.dialogs.put(slot, option);
        }
    }
    
    @Override
    public IDialog getDialog(final int slot) {
        if (slot < 0 || slot > 11) {
            throw new CustomNPCsException("Slot needs to be between 0 and 11", new Object[0]);
        }
        final DialogOption option = this.entity.dialogs.get(slot);
        if (option == null || !option.hasDialog()) {
            return null;
        }
        return option.getDialog();
    }
    
    @Override
    public void updateClient() {
        this.entity.updateClient();
    }
    
    @Override
    public IEntityLivingBase getOwner() {
        final EntityLivingBase owner = this.entity.getOwner();
        if (owner != null) {
            return (IEntityLivingBase)NpcAPI.Instance().getIEntity((Entity)owner);
        }
        return null;
    }
}
