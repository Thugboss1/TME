// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import net.minecraft.entity.Entity;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.entity.IPlayer;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.constants.EnumGuiType;
import java.util.UUID;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import noppes.npcs.NoppesStringUtils;
import noppes.npcs.EventHooks;
import noppes.npcs.api.event.RoleEvent;
import net.minecraft.nbt.NBTBase;
import java.util.Map;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.translation.I18n;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.NpcMiscInventory;
import java.util.HashMap;
import noppes.npcs.api.entity.data.role.IRoleFollower;

public class RoleFollower extends RoleInterface implements IRoleFollower
{
    private String ownerUUID;
    public boolean isFollowing;
    public HashMap<Integer, Integer> rates;
    public NpcMiscInventory inventory;
    public String dialogHire;
    public String dialogFarewell;
    public int daysHired;
    public long hiredTime;
    public boolean disableGui;
    public boolean infiniteDays;
    public boolean refuseSoulStone;
    public EntityPlayer owner;
    
    public RoleFollower(final EntityNPCInterface npc) {
        super(npc);
        this.isFollowing = true;
        this.dialogHire = I18n.func_74838_a("follower.hireText") + " {days} " + I18n.func_74838_a("follower.days");
        this.dialogFarewell = I18n.func_74838_a("follower.farewellText") + " {player}";
        this.disableGui = false;
        this.infiniteDays = false;
        this.refuseSoulStone = false;
        this.owner = null;
        this.inventory = new NpcMiscInventory(3);
        this.rates = new HashMap<Integer, Integer>();
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74768_a("MercenaryDaysHired", this.daysHired);
        nbttagcompound.func_74772_a("MercenaryHiredTime", this.hiredTime);
        nbttagcompound.func_74778_a("MercenaryDialogHired", this.dialogHire);
        nbttagcompound.func_74778_a("MercenaryDialogFarewell", this.dialogFarewell);
        if (this.hasOwner()) {
            nbttagcompound.func_74778_a("MercenaryOwner", this.ownerUUID);
        }
        nbttagcompound.func_74782_a("MercenaryDayRates", (NBTBase)NBTTags.nbtIntegerIntegerMap(this.rates));
        nbttagcompound.func_74782_a("MercenaryInv", (NBTBase)this.inventory.getToNBT());
        nbttagcompound.func_74757_a("MercenaryIsFollowing", this.isFollowing);
        nbttagcompound.func_74757_a("MercenaryDisableGui", this.disableGui);
        nbttagcompound.func_74757_a("MercenaryInfiniteDays", this.infiniteDays);
        nbttagcompound.func_74757_a("MercenaryRefuseSoulstone", this.refuseSoulStone);
        return nbttagcompound;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        this.ownerUUID = nbttagcompound.func_74779_i("MercenaryOwner");
        this.daysHired = nbttagcompound.func_74762_e("MercenaryDaysHired");
        this.hiredTime = nbttagcompound.func_74763_f("MercenaryHiredTime");
        this.dialogHire = nbttagcompound.func_74779_i("MercenaryDialogHired");
        this.dialogFarewell = nbttagcompound.func_74779_i("MercenaryDialogFarewell");
        this.rates = NBTTags.getIntegerIntegerMap(nbttagcompound.func_150295_c("MercenaryDayRates", 10));
        this.inventory.setFromNBT(nbttagcompound.func_74775_l("MercenaryInv"));
        this.isFollowing = nbttagcompound.func_74767_n("MercenaryIsFollowing");
        this.disableGui = nbttagcompound.func_74767_n("MercenaryDisableGui");
        this.infiniteDays = nbttagcompound.func_74767_n("MercenaryInfiniteDays");
        this.refuseSoulStone = nbttagcompound.func_74767_n("MercenaryRefuseSoulstone");
    }
    
    @Override
    public boolean aiShouldExecute() {
        this.owner = this.getOwner();
        if (!this.infiniteDays && this.owner != null && this.getDays() <= 0) {
            final RoleEvent.FollowerFinishedEvent event = new RoleEvent.FollowerFinishedEvent(this.owner, this.npc.wrappedNPC);
            EventHooks.onNPCRole(this.npc, event);
            this.owner.func_145747_a((ITextComponent)new TextComponentTranslation(NoppesStringUtils.formatText(this.dialogFarewell, this.owner, this.npc), new Object[0]));
            this.killed();
        }
        return false;
    }
    
    public EntityPlayer getOwner() {
        if (this.ownerUUID == null || this.ownerUUID.isEmpty()) {
            return null;
        }
        try {
            final UUID uuid = UUID.fromString(this.ownerUUID);
            if (uuid != null) {
                return this.npc.field_70170_p.func_152378_a(uuid);
            }
        }
        catch (final IllegalArgumentException ex) {}
        return this.npc.field_70170_p.func_72924_a(this.ownerUUID);
    }
    
    public boolean hasOwner() {
        return (this.infiniteDays || this.daysHired > 0) && this.ownerUUID != null && !this.ownerUUID.isEmpty();
    }
    
    @Override
    public void killed() {
        this.ownerUUID = null;
        this.daysHired = 0;
        this.hiredTime = 0L;
        this.isFollowing = true;
    }
    
    @Override
    public void reset() {
        this.killed();
    }
    
    @Override
    public void interact(final EntityPlayer player) {
        if (this.ownerUUID == null || this.ownerUUID.isEmpty()) {
            this.npc.say(player, this.npc.advanced.getInteractLine());
            NoppesUtilServer.sendOpenGui(player, EnumGuiType.PlayerFollowerHire, this.npc);
        }
        else if (player == this.owner && !this.disableGui) {
            NoppesUtilServer.sendOpenGui(player, EnumGuiType.PlayerFollower, this.npc);
        }
    }
    
    @Override
    public boolean defendOwner() {
        return this.isFollowing() && this.npc.advanced.job == 3;
    }
    
    @Override
    public void delete() {
    }
    
    @Override
    public boolean isFollowing() {
        return this.owner != null && this.isFollowing && this.getDays() > 0;
    }
    
    public void setOwner(final EntityPlayer player) {
        final UUID id = player.func_110124_au();
        if (this.ownerUUID == null || id == null || !this.ownerUUID.equals(id.toString())) {
            this.killed();
        }
        this.ownerUUID = id.toString();
    }
    
    @Override
    public int getDays() {
        if (this.infiniteDays) {
            return 100;
        }
        if (this.daysHired <= 0) {
            return 0;
        }
        final int days = (int)((this.npc.field_70170_p.func_82737_E() - this.hiredTime) / 24000L);
        return this.daysHired - days;
    }
    
    @Override
    public void addDays(final int days) {
        this.daysHired = days + this.getDays();
        this.hiredTime = this.npc.field_70170_p.func_82737_E();
    }
    
    @Override
    public boolean getInfinite() {
        return this.infiniteDays;
    }
    
    @Override
    public void setInfinite(final boolean infinite) {
        this.infiniteDays = infinite;
    }
    
    @Override
    public boolean getGuiDisabled() {
        return this.disableGui;
    }
    
    @Override
    public void setGuiDisabled(final boolean disabled) {
        this.disableGui = disabled;
    }
    
    @Override
    public boolean getRefuseSoulstone() {
        return this.refuseSoulStone;
    }
    
    @Override
    public void setRefuseSoulstone(final boolean refuse) {
        this.refuseSoulStone = refuse;
    }
    
    @Override
    public IPlayer getFollowing() {
        final EntityPlayer owner = this.getOwner();
        if (owner != null) {
            return (IPlayer)NpcAPI.Instance().getIEntity((Entity)owner);
        }
        return null;
    }
    
    @Override
    public void setFollowing(final IPlayer player) {
        if (player == null) {
            this.setOwner(null);
        }
        else {
            this.setOwner(player.getMCEntity());
        }
    }
}
