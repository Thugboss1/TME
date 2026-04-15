// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import noppes.npcs.controllers.FactionController;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;

public class FactionOptions
{
    public boolean decreaseFactionPoints;
    public boolean decreaseFaction2Points;
    public int factionId;
    public int faction2Id;
    public int factionPoints;
    public int faction2Points;
    
    public FactionOptions() {
        this.decreaseFactionPoints = false;
        this.decreaseFaction2Points = false;
        this.factionId = -1;
        this.faction2Id = -1;
        this.factionPoints = 100;
        this.faction2Points = 100;
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
        this.factionId = compound.func_74762_e("OptionFactions1");
        this.faction2Id = compound.func_74762_e("OptionFactions2");
        this.decreaseFactionPoints = compound.func_74767_n("DecreaseFaction1Points");
        this.decreaseFaction2Points = compound.func_74767_n("DecreaseFaction2Points");
        this.factionPoints = compound.func_74762_e("OptionFaction1Points");
        this.faction2Points = compound.func_74762_e("OptionFaction2Points");
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound par1NBTTagCompound) {
        par1NBTTagCompound.func_74768_a("OptionFactions1", this.factionId);
        par1NBTTagCompound.func_74768_a("OptionFactions2", this.faction2Id);
        par1NBTTagCompound.func_74768_a("OptionFaction1Points", this.factionPoints);
        par1NBTTagCompound.func_74768_a("OptionFaction2Points", this.faction2Points);
        par1NBTTagCompound.func_74757_a("DecreaseFaction1Points", this.decreaseFactionPoints);
        par1NBTTagCompound.func_74757_a("DecreaseFaction2Points", this.decreaseFaction2Points);
        return par1NBTTagCompound;
    }
    
    public boolean hasFaction(final int id) {
        return this.factionId == id || this.faction2Id == id;
    }
    
    public void addPoints(final EntityPlayer player) {
        if (this.factionId < 0 && this.faction2Id < 0) {
            return;
        }
        final PlayerData playerdata = PlayerData.get(player);
        final PlayerFactionData data = playerdata.factionData;
        if (this.factionId >= 0 && this.factionPoints > 0) {
            this.addPoints(player, data, this.factionId, this.decreaseFactionPoints, this.factionPoints);
        }
        if (this.faction2Id >= 0 && this.faction2Points > 0) {
            this.addPoints(player, data, this.faction2Id, this.decreaseFaction2Points, this.faction2Points);
        }
        playerdata.updateClient = true;
    }
    
    private void addPoints(final EntityPlayer player, final PlayerFactionData data, final int factionId, final boolean decrease, final int points) {
        final Faction faction = FactionController.instance.getFaction(factionId);
        if (faction == null) {
            return;
        }
        if (!faction.hideFaction) {
            final String message = decrease ? "faction.decreasepoints" : "faction.increasepoints";
            player.func_145747_a((ITextComponent)new TextComponentTranslation(message, new Object[] { faction.name, points }));
        }
        data.increasePoints(player, factionId, decrease ? (-points) : points);
    }
}
