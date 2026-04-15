// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.script;

import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.blocks.tiles.TileScripted;

public class GuiScriptBlock extends GuiScriptInterface
{
    private TileScripted script;
    
    public GuiScriptBlock(final int x, final int y, final int z) {
        final TileScripted tileScripted = (TileScripted)this.player.field_70170_p.func_175625_s(new BlockPos(x, y, z));
        this.script = tileScripted;
        this.handler = tileScripted;
        Client.sendData(EnumPacketServer.ScriptBlockDataGet, x, y, z);
    }
    
    @Override
    public void setGuiData(final NBTTagCompound compound) {
        this.script.setNBT(compound);
        super.setGuiData(compound);
    }
    
    @Override
    public void save() {
        super.save();
        final BlockPos pos = this.script.func_174877_v();
        Client.sendData(EnumPacketServer.ScriptBlockDataSave, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), this.script.getNBT(new NBTTagCompound()));
    }
}
