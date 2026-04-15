// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import noppes.npcs.CustomNpcs;
import java.io.File;
import noppes.npcs.util.NBTJsonUtil;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.NoppesUtilServer;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.entity.EntityNPCInterface;

public abstract class RoleMarket extends RoleInterface
{
    public String marketName;
    public boolean toSave;
    
    public RoleMarket(final EntityNPCInterface npc) {
        super(npc);
        this.marketName = "";
        this.toSave = false;
    }
    
    public abstract String getMarketType();
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        this.marketName = nbttagcompound.func_74779_i("market");
        this.readNBT(nbttagcompound);
    }
    
    public abstract void readNBT(final NBTTagCompound p0);
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74778_a("market", this.marketName);
        this.writeNBT(nbttagcompound);
        if (this.toSave && !this.npc.isRemote()) {
            save(this, this.marketName);
        }
        this.toSave = false;
        return nbttagcompound;
    }
    
    public abstract NBTTagCompound writeNBT(final NBTTagCompound p0);
    
    @Override
    public void interact(final EntityPlayer player) {
        this.npc.say(player, this.npc.advanced.getInteractLine());
        try {
            load(this, this.marketName);
        }
        catch (final Exception var3) {
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, null, var3);
        }
        final EnumGuiType guiType = this.getInteractGui();
        if (guiType != null) {
            NoppesUtilServer.sendOpenGui(player, guiType, this.npc);
        }
    }
    
    public abstract EnumGuiType getInteractGui();
    
    public static void load(final RoleMarket role, final String name) {
        if (!role.npc.field_70170_p.field_72995_K) {
            final File file = getFile(role.getMarketType(), name);
            if (file.exists()) {
                try {
                    role.readNBT(NBTJsonUtil.LoadFile(file));
                }
                catch (final Exception ex) {}
            }
        }
    }
    
    public static void save(final RoleMarket role, final String name) {
        if (!name.isEmpty()) {
            final File file = getFile(role.getMarketType(), name + "_new");
            final File file2 = getFile(role.getMarketType(), name);
            try {
                NBTJsonUtil.SaveFile(file, role.writeNBT(new NBTTagCompound()));
                if (file2.exists()) {
                    file2.delete();
                }
                file.renameTo(file2);
            }
            catch (final Exception ex) {}
        }
    }
    
    public static void setMarket(final EntityNPCInterface npc, final String marketName) {
        if (!marketName.isEmpty()) {
            final RoleMarket role = (RoleMarket)npc.roleInterface;
            if (!getFile(role.getMarketType(), marketName).exists()) {
                save(role, marketName);
            }
            load(role, marketName);
        }
    }
    
    private static File getFile(final String type, final String name) {
        final File dir = new File(CustomNpcs.getWorldSaveDirectory(), "markets/" + type);
        if (!dir.exists() || dir.isFile()) {
            dir.mkdirs();
        }
        return new File(dir, name.toLowerCase() + ".json");
    }
}
