// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.CustomNpcs;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import noppes.npcs.controllers.data.PlayerData;
import java.util.Collection;
import java.util.ArrayList;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import noppes.npcs.NpcMiscInventory;

public class RolePostman extends RoleInterface
{
    public NpcMiscInventory inventory;
    private List<EntityPlayer> recentlyChecked;
    private List<EntityPlayer> toCheck;
    
    public RolePostman(final EntityNPCInterface npc) {
        super(npc);
        this.inventory = new NpcMiscInventory(1);
        this.recentlyChecked = new ArrayList<EntityPlayer>();
    }
    
    @Override
    public boolean aiShouldExecute() {
        if (this.npc.field_70173_aa % 20 != 0) {
            return false;
        }
        (this.toCheck = this.npc.field_70170_p.func_72872_a((Class)EntityPlayer.class, this.npc.func_174813_aQ().func_72314_b(10.0, 10.0, 10.0))).removeAll(this.recentlyChecked);
        final List<EntityPlayer> listMax = this.npc.field_70170_p.func_72872_a((Class)EntityPlayer.class, this.npc.func_174813_aQ().func_72314_b(20.0, 20.0, 20.0));
        this.recentlyChecked.retainAll(listMax);
        this.recentlyChecked.addAll(this.toCheck);
        for (final EntityPlayer player : this.toCheck) {
            if (PlayerData.get(player).mailData.hasMail()) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("You've got mail", new Object[0]));
            }
        }
        return false;
    }
    
    @Override
    public boolean aiContinueExecute() {
        return false;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74782_a("PostInv", (NBTBase)this.inventory.getToNBT());
        return nbttagcompound;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        this.inventory.setFromNBT(nbttagcompound.func_74775_l("PostInv"));
    }
    
    @Override
    public void interact(final EntityPlayer player) {
        player.openGui((Object)CustomNpcs.instance, EnumGuiType.PlayerMailman.ordinal(), player.field_70170_p, 1, 1, 0);
    }
}
