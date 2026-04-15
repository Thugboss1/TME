// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.items;

import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.Server;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import noppes.npcs.CustomItems;
import noppes.npcs.util.IPermission;
import net.minecraft.item.Item;

public class ItemNbtBook extends Item implements IPermission
{
    public ItemNbtBook() {
        this.field_77777_bU = 1;
        this.func_77637_a((CreativeTabs)CustomItems.tab);
    }
    
    public Item func_77655_b(final String name) {
        super.func_77655_b(name);
        this.setRegistryName(new ResourceLocation("customnpcs", name));
        return this;
    }
    
    public void blockEvent(final PlayerInteractEvent.RightClickBlock event) {
        Server.sendData((EntityPlayerMP)event.getEntityPlayer(), EnumPacketClient.GUI, EnumGuiType.NbtBook, event.getPos().func_177958_n(), event.getPos().func_177956_o(), event.getPos().func_177952_p());
        final IBlockState state = event.getWorld().func_180495_p(event.getPos());
        final NBTTagCompound data = new NBTTagCompound();
        final TileEntity tile = event.getWorld().func_175625_s(event.getPos());
        if (tile != null) {
            tile.func_189515_b(data);
        }
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74782_a("Data", (NBTBase)data);
        Server.sendData((EntityPlayerMP)event.getEntityPlayer(), EnumPacketClient.GUI_DATA, compound);
    }
    
    public void entityEvent(final PlayerInteractEvent.EntityInteract event) {
        Server.sendData((EntityPlayerMP)event.getEntityPlayer(), EnumPacketClient.GUI, EnumGuiType.NbtBook, 0, 0, 0);
        final NBTTagCompound data = new NBTTagCompound();
        event.getTarget().func_184198_c(data);
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74768_a("EntityId", event.getTarget().func_145782_y());
        compound.func_74782_a("Data", (NBTBase)data);
        Server.sendData((EntityPlayerMP)event.getEntityPlayer(), EnumPacketClient.GUI_DATA, compound);
    }
    
    public boolean isAllowed(final EnumPacketServer e) {
        return e == EnumPacketServer.NbtBookSaveEntity || e == EnumPacketServer.NbtBookSaveBlock;
    }
}
