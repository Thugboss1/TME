// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.tile;

import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.EntityLivingBase;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftblib.lib.config.ConfigTeam;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftblib.lib.tile.EnumSaveType;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.tile.TileBase;

public class TileWithTeam extends TileBase
{
    public String team;
    public boolean indestructible;
    
    public TileWithTeam() {
        this.team = "";
        this.indestructible = false;
    }
    
    protected void writeData(final NBTTagCompound nbt, final EnumSaveType type) {
        if (!this.team.isEmpty() && !type.item) {
            nbt.func_74778_a("Team", this.team);
        }
        if (this.indestructible) {
            nbt.func_74757_a("Indestructible", true);
        }
    }
    
    protected void readData(final NBTTagCompound nbt, final EnumSaveType type) {
        this.team = nbt.func_74779_i("Team");
        this.indestructible = nbt.func_74767_n("Indestructible");
        this.func_145836_u();
    }
    
    public final boolean isOwner(final EntityPlayer player) {
        return this.team.isEmpty() || FTBLibAPI.getTeam(player.func_110124_au()).equals(this.team);
    }
    
    protected ConfigTeam createTeamConfig() {
        return new ConfigTeam(() -> Universe.get().getTeam(this.team), v -> this.team = v.getId());
    }
    
    public void setIDFromPlacer(final EntityLivingBase placer) {
        if (this.team.isEmpty() && placer instanceof EntityPlayerMP) {
            this.team = FTBLibAPI.getTeam(placer.func_110124_au());
        }
    }
}
