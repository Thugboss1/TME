// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity;

import noppes.npcs.api.handler.data.IDialog;
import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.ITimers;
import noppes.npcs.api.entity.data.INPCJob;
import noppes.npcs.api.entity.data.INPCRole;
import noppes.npcs.api.handler.data.IFaction;
import noppes.npcs.api.entity.data.INPCAdvanced;
import noppes.npcs.api.entity.data.INPCAi;
import noppes.npcs.api.entity.data.INPCStats;
import noppes.npcs.api.entity.data.INPCInventory;
import noppes.npcs.api.entity.data.INPCDisplay;
import net.minecraft.entity.EntityCreature;

public interface ICustomNpc<T extends EntityCreature> extends IEntityLiving<T>
{
    INPCDisplay getDisplay();
    
    INPCInventory getInventory();
    
    INPCStats getStats();
    
    INPCAi getAi();
    
    INPCAdvanced getAdvanced();
    
    IFaction getFaction();
    
    void setFaction(final int p0);
    
    INPCRole getRole();
    
    INPCJob getJob();
    
    ITimers getTimers();
    
    int getHomeX();
    
    int getHomeY();
    
    int getHomeZ();
    
    IEntityLivingBase getOwner();
    
    void setHome(final int p0, final int p1, final int p2);
    
    void reset();
    
    void say(final String p0);
    
    void sayTo(final IPlayer p0, final String p1);
    
    IProjectile shootItem(final IEntityLivingBase p0, final IItemStack p1, final int p2);
    
    IProjectile shootItem(final double p0, final double p1, final double p2, final IItemStack p3, final int p4);
    
    void giveItem(final IPlayer p0, final IItemStack p1);
    
    void setDialog(final int p0, final IDialog p1);
    
    IDialog getDialog(final int p0);
    
    void updateClient();
    
    String executeCommand(final String p0);
}
