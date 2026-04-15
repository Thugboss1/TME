// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.network;

import net.minecraft.item.crafting.CraftingManager;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.inventory.Container;
import slimeknights.tconstruct.tools.common.inventory.ContainerCraftingStation;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.item.crafting.IRecipe;
import slimeknights.mantle.network.AbstractPacket;

public class LastRecipeMessage extends AbstractPacket
{
    private IRecipe recipe;
    
    public LastRecipeMessage() {
    }
    
    public LastRecipeMessage(final IRecipe recipe) {
        this.recipe = recipe;
    }
    
    public IMessage handleClient(final NetHandlerPlayClient netHandler) {
        final Container container = Minecraft.func_71410_x().field_71439_g.field_71070_bA;
        if (container instanceof ContainerCraftingStation) {
            ((ContainerCraftingStation)container).updateLastRecipeFromServer(this.recipe);
        }
        return null;
    }
    
    public IMessage handleServer(final NetHandlerPlayServer netHandler) {
        throw new UnsupportedOperationException("Clientside only");
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.recipe = (IRecipe)CraftingManager.field_193380_a.func_148754_a(buf.readInt());
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(CraftingManager.field_193380_a.func_148757_b((Object)this.recipe));
    }
}
